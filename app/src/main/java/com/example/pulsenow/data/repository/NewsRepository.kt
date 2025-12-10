package com.example.pulsenow.data.repository

import android.util.Log
import com.example.pulsenow.data.model.Article
import com.example.pulsenow.data.model.NewsOrigin
import com.example.pulsenow.data.model.WorldNewsArticle
import com.example.pulsenow.data.network.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

class NewsRepository(
    private val apiService: ApiService
    ) {

    suspend fun fetchChileNews(): List<Article> = safeFetch {
        val data = apiService.getChileNews().articles.orEmpty()
        Log.d("NewsRepository", "Chile news fetched: ${data.size}")
        data.map { it.toArticle(NewsOrigin.CHILE) }
    }

    suspend fun fetchInternationalNews(): List<Article> = safeFetch {
        val data = apiService.getInternationalNews().articles.orEmpty()
        Log.d("NewsRepository", "Intl raw fetched: ${data.size}")
        data
            .filter { it.sourceCountry?.lowercase() != "cl" }
            .map { it.toArticle(NewsOrigin.INTERNATIONAL) }
    }

    suspend fun getAllNews(): List<Article> = withContext(Dispatchers.IO) {
        val chile = fetchChileNews()
        val international = fetchInternationalNews()
        val combined = (chile + international).sortedByDescending { parseDate(it.publishedAt) }
        if (combined.isEmpty()) {
            Log.w("NewsRepository", "No news returned from API")
        } else {
            Log.d("NewsRepository", "Combined news: ${combined.size}")
        }
        combined
    }

    private fun WorldNewsArticle.toArticle(origin: NewsOrigin): Article = Article(
        source = null,
        author = authors?.firstOrNull(),
        title = title,
        description = summary ?: text,
        url = url,
        urlToImage = image,
        publishedAt = publishDate,
        content = text,
        origin = origin
    )

    private fun parseDate(dateString: String?): Long {
        if (dateString.isNullOrBlank()) return 0L
        return try {
            val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }
            sdf.parse(dateString)?.time ?: 0L
        } catch (e: Exception) {
            0L
        }
    }

    private suspend fun <T> safeFetch(block: suspend () -> T): T = withContext(Dispatchers.IO) {
        try {
            block()
        } catch (e: Exception) {
            Log.e("NewsRepository", "Error fetching news", e)
            throw e
        }
    }
}


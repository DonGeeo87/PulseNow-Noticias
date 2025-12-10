package com.example.pulsenow.data.model

import com.google.gson.annotations.SerializedName

data class WorldNewsResponse(
    val offset: Int? = 0,
    val number: Int? = 0,
    val available: Int? = 0,
    @SerializedName("news")
    val articles: List<WorldNewsArticle>? = emptyList()
)

data class WorldNewsArticle(
    val id: Long? = null,
    val title: String? = null,
    val text: String? = null,
    val summary: String? = null,
    val url: String? = null,
    val image: String? = null,
    val video: String? = null,
    @SerializedName("publish_date")
    val publishDate: String? = null,
    val authors: List<String>? = null,
    val category: String? = null,
    val language: String? = null,
    @SerializedName("source_country")
    val sourceCountry: String? = null,
    val sentiment: Double? = null
)


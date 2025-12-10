package com.example.pulsenow.ui.news

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.pulsenow.data.network.RetrofitClient
import com.example.pulsenow.data.repository.NewsRepository
import com.example.pulsenow.ui.news.compose.NewsScreen
import com.example.pulsenow.ui.news.compose.PulseNowTheme
import com.example.pulsenow.utils.NetworkUtils
import com.example.pulsenow.ui.news.NewsDetailActivity
import com.example.pulsenow.ui.news.launchCustomTab
import com.example.pulsenow.ui.news.shareArticle

class NewsActivity : ComponentActivity() {

    private val viewModel: NewsViewModel by viewModels {
        NewsViewModelFactory(NewsRepository(RetrofitClient.apiService))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val hasNetwork = NetworkUtils.isNetworkAvailable(this)
        if (!hasNetwork) {
            Toast.makeText(this, "Sin conexión. Revisa tu red.", Toast.LENGTH_LONG).show()
        }

        setContent {
            PulseNowTheme {
                NewsScreen(
                    viewModel = viewModel,
                    onRefresh = { viewModel.loadNews() },
                    onOpenInSource = { article ->
                        launchCustomTab(this, article.url)
                    },
                    onShare = { article ->
                        shareArticle(this, article)
                    },
                    onOpenDetail = { article ->
                        startActivity(NewsDetailActivity.createIntent(this, article))
                    }
                )
            }
        }
    }
}


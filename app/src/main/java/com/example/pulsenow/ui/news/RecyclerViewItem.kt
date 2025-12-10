package com.example.pulsenow.ui.news

import com.example.pulsenow.data.model.Article

sealed class RecyclerViewItem {
    data class WelcomeHeader(
        val featuredHeadlines: List<Article>
    ) : RecyclerViewItem()

    data class NewsItem(
        val article: Article
    ) : RecyclerViewItem()
}


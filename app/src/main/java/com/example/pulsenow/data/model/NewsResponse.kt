package com.example.pulsenow.data.model

data class NewsResponse(
    val status: String? = null,
    val totalResults: Int? = null,
    val articles: List<Article>? = emptyList()
)


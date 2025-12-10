package com.example.pulsenow.data.network

import com.example.pulsenow.data.model.WorldNewsResponse
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface ApiService {

    @Headers("x-api-key: ${RetrofitClient.API_KEY}")
    @GET("search-news")
    suspend fun getChileNews(
        @Query("language") language: String = "es",
        @Query("source-country") sourceCountry: String = "cl",
        @Query("number") number: Int = 20,
        @Query("sort") sort: String = "publish-time"
    ): WorldNewsResponse

    @Headers("x-api-key: ${RetrofitClient.API_KEY}")
    @GET("search-news")
    suspend fun getInternationalNews(
        @Query("language") language: String = "es",
        @Query("number") number: Int = 20,
        @Query("sort") sort: String = "publish-time"
    ): WorldNewsResponse
}


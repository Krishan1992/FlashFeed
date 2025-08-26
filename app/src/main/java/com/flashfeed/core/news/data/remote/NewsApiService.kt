package com.flashfeed.core.news.data.remote

import com.flashfeed.core.news.data.model.NewsApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("v2/everything")
    suspend fun getNews(
        @Query("q") query: String,
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = 20,
        @Query("sortBy") sortBy: String = "publishedAt",
        @Query("apiKey") apiKey: String = "f216bf3a9e9749bcad9edd8f7fd3eda7"
    ): NewsApiResponse
}

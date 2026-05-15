package com.example.usnews.data.remote

import com.example.usnews.data.remote.dto.DailyLiveTechNews
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {
    @GET("search-news")
    suspend fun getNews(
        @Query("earliest-publish-date") publishDate: String,
        @Query(value="api-key") apiKey:String,
        @Query(value="number") num:Int=50,
        @Query("sort-direction") sortDir: String="ASC",
        @Query("source-country") sourceCountry:String="us",
        @Query("categories") categories: String="technology",
        @Query("language") language: String="en"
    ): DailyLiveTechNews
}
package com.example.usnews.data.remote.dto

data class DailyLiveTechNews(
    val available: Int,
    val news: List<NewsDto>,
    val number: Int,
    val offset: Int
)
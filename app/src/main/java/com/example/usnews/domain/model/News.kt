package com.example.usnews.domain.model

data class News(
    val authors: List<String>,
    val id: Int,
    val image: String,
    val publish_time: String,
    val summary: String,
    val text: String,
    val title: String,
    val url: String,
)

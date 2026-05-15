package com.example.usnews.data.remote.dto

import com.example.usnews.domain.model.News

data class NewsDto(
    val author: String?,
    val authors: List<String>?,
    val category: String?,
    val id: Int,
    val image: String?,
    val language: String?,
    val publish_date: String?,
    val sentiment: Double?,
    val source_country: String?,
    val summary: String?,
    val text: String?,
    val title: String?,
    val url: String?,
    val video: Any?
)

fun NewsDto.toNews() : News {
    return News(
        authors = authors ?: emptyList(),
        id = id,
        image = image ?: "",
        summary = summary ?: "",
        text = text ?: "",
        title = title ?: "",
        url = url ?: "",
        publish_time = publish_date?.substringAfter(" ") ?: ""
    )
}

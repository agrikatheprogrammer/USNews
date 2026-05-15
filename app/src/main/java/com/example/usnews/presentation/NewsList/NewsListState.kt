package com.example.usnews.presentation.NewsList

import com.example.usnews.domain.model.News

data class NewsListState(
    val isLoading: Boolean =false,
    val data: List<News> =emptyList(),
    val error: String =""
)

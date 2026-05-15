package com.example.usnews.domain.repository

import com.example.usnews.common.Resource
import com.example.usnews.domain.model.News

interface NewsRepository
{
    suspend fun getNews(currentDate: String) : Resource<List<News>>
}
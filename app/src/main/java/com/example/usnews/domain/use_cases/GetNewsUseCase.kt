package com.example.usnews.domain.use_cases

import com.example.usnews.common.Resource
import com.example.usnews.domain.model.News
import com.example.usnews.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetNewsUseCase(private val repository: NewsRepository) {
    operator fun invoke(currentDate: String) : Flow<Resource<List<News>>>
    = flow {
        emit(Resource.Loading())
        emit(repository.getNews(currentDate))
    }
}
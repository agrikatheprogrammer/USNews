package com.example.usnews.data.repository

import com.example.usnews.common.Resource
import com.example.usnews.data.remote.NewsApi
import com.example.usnews.data.remote.dto.toNews
import com.example.usnews.domain.model.News
import com.example.usnews.domain.repository.NewsRepository
import retrofit2.HttpException
import java.io.IOException
import com.example.usnews.BuildConfig

class NewsRepositoryImpl(private val api: NewsApi): NewsRepository{
    override suspend fun getNews(currentDate: String): Resource<List<News>> {
        val listToReturn = mutableListOf<News>()
        val apiKey = BuildConfig.NEWS_API_KEY
        try {
            val newsDTOReturn = api.getNews(currentDate, apiKey = apiKey)
            newsDTOReturn.news.forEach {
                listToReturn.add(it.toNews())
            }
        } catch (e: HttpException) {
            return Resource.Error(message = e.localizedMessage?:"An unexpected HTTP error occurred")
        } catch (e: IOException) {
            return Resource.Error(message = e.localizedMessage?:"Couldn't reach server; check your Internet connection")
        }
        return Resource.Success(listToReturn)
        }
}
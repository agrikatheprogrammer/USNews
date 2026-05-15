package com.example.usnews.presentation.NewsList

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.usnews.domain.use_cases.GetNewsUseCase
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.example.usnews.common.Resource
import com.example.usnews.domain.model.News
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import java.lang.reflect.Array.set
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
class NewsListViewModel(private val getNewsUseCase: GetNewsUseCase): ViewModel(){
    private val _state= mutableStateOf(NewsListState())
    val state: State<NewsListState> =_state

    var selectedNews by mutableStateOf<News?>(null)
        private set

    fun selectNews(news: News) {
        selectedNews=news
    }

    var isRefreshing by mutableStateOf(false)
        private set

    init {
        getNews()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    internal fun getNews() {
        isRefreshing=true
        val formattedDate = LocalDate.now()
            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))
        getNewsUseCase(formattedDate).onEach {
            result ->
            when (result) {
                is Resource.Error -> _state.value= NewsListState(error=result.message?:"Unexpected error occurred")
                is Resource.Loading-> _state.value= NewsListState(isLoading = true)
                is Resource.Success -> _state.value = NewsListState(data = result.data?: emptyList())
            }
        }.launchIn(viewModelScope)
        isRefreshing=false
    }
}
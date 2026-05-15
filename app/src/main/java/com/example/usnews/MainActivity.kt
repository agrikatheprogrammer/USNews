package com.example.usnews

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.usnews.data.remote.RetrofitInstance
import com.example.usnews.data.repository.NewsRepositoryImpl
import com.example.usnews.domain.model.News
import com.example.usnews.domain.use_cases.GetNewsUseCase
import com.example.usnews.presentation.NewsList.NewsListViewModel
import com.example.usnews.presentation.NewsList.components.NewsDetail
import com.example.usnews.presentation.NewsList.components.NewsListScreen
import com.example.usnews.presentation.components.Screen
import com.example.usnews.ui.theme.USNewsTheme

class MainActivity : ComponentActivity() {
    val newsListViewModel by viewModels<NewsListViewModel> {
        object : ViewModelProvider.Factory {
            @RequiresApi(Build.VERSION_CODES.O)
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val api = RetrofitInstance.api
                val repo = NewsRepositoryImpl(api)
                @Suppress("UNCHECKED_CAST")
                return NewsListViewModel(GetNewsUseCase(repo)) as T
            }
        }
    }
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController=rememberNavController()
            USNewsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(navController,startDestination=Screen.NewsList.route,
                        modifier = Modifier.padding(innerPadding)) {
                        composable(Screen.NewsList.route) {
                            NewsListScreen(newsListViewModel=newsListViewModel,
                                onItemClick = {
                                    newsListViewModel.selectNews(it)
                                    navController.navigate(Screen.NewsDetail.route)
                                })
                        }
                        composable(Screen.NewsDetail.route) {
                            val news= newsListViewModel.selectedNews?:return@composable
                            NewsDetail(
                                news = news
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    USNewsTheme {
        Greeting("Android")
    }
}
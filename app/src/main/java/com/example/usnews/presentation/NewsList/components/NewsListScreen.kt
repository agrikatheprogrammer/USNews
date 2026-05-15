package com.example.usnews.presentation.NewsList.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.usnews.domain.model.News
import com.example.usnews.presentation.NewsList.NewsListViewModel
import org.tensorflow.lite.schema.Padding

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NewsListScreen(modifier: Modifier = Modifier,newsListViewModel: NewsListViewModel, onItemClick: (News)-> Unit) {
    val state=newsListViewModel.state.value
    val refreshval=newsListViewModel.isRefreshing
    PullToRefreshBox(
        isRefreshing = refreshval,
        onRefresh = {
            newsListViewModel.getNews()
        }
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            LazyColumn(
                modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(3.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(state.data) { it ->
                    NewsListItem(it, onItemClick = onItemClick)
                }
            }
            if (state.error.isNotBlank()) {
                Text(
                    text = state.error,
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
                        .align(Alignment.Center)
                )
            }
            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
        }
    }
}
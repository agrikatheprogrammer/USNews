package com.example.usnews.presentation.NewsList.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.usnews.R
import com.example.usnews.domain.model.News
import com.example.usnews.presentation.NewsList.NewsListViewModel

//data class News
//    val authors: List<String>,
//    val id: Int,
//    val image: String,
//    val publish_time: String,
//    val summary: String,
//    val text: String,
//    val title: String,
//    val url: String

@Composable
fun NewsListItem(news: News,onItemClick: (News)-> Unit) {
    val imageUrl=news.image
    val title=news.title
    val summary=news.summary
    Box(modifier = Modifier.border(width = 1.dp, color = Color.Black, shape = RoundedCornerShape(10.dp))
        .clickable { onItemClick(news)}
        .height(150.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()
            .padding(15.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Box() {
                if (imageUrl.isBlank()) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_foreground),
                        contentDescription = "Preview image",
                        modifier = Modifier
                            .height(100.dp)
                            .aspectRatio(16f / 15f)  // standard widescreen ratio
                    )
                } else {
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = null,
                        modifier = Modifier
                            .height(100.dp)
                            .aspectRatio(16f / 15f)
                    )
                }
            }
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 2
                )
                Text(
                    text = summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

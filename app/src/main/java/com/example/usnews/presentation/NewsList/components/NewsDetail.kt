package com.example.usnews.presentation.NewsList.components

import android.graphics.Paint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.usnews.R
import com.example.usnews.domain.model.News
import com.example.usnews.presentation.NewsList.NewsListViewModel

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NewsDetail(news: News) {
    NewsDetailPreview(
        url = news.url, time = news.publish_time, authors = news.authors,
        imageUrl = news.image, title = news.title, text = news.text
    )
}

@Composable
fun NewsDetailPreview(url: String,time:String,authors: List<String>,
                      imageUrl: String,title:String,text:String) {
    val uriHandler=LocalUriHandler.current
    LazyColumn(modifier = Modifier.fillMaxSize(),
        horizontalAlignment= Alignment.CenterHorizontally,
        contentPadding = PaddingValues(10.dp)) {
        item {
            Column(modifier = Modifier.clickable{uriHandler.openUri(url)}) {
                if (imageUrl.isBlank()) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_foreground),
                        contentDescription = "Preview image",
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                    )
                } else {
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                    )
                }
                Text(text="${title}", modifier = Modifier.padding(10.dp, 5.dp),
                    style= MaterialTheme.typography.headlineMedium, color= MaterialTheme.colorScheme.primary
                    ,textAlign = TextAlign.Center)
            }
        }
        item {
            Spacer(modifier = Modifier.height(5.dp))
            HorizontalDivider(thickness=2.dp,color=Color.Gray)
            Spacer(modifier = Modifier.height(15.dp))
            Text(
                text = "${text}", modifier = Modifier.padding(10.dp, 5.dp),
                lineHeight = 20.sp, style = MaterialTheme.typography.bodyMedium,
                color= MaterialTheme.colorScheme.secondary,
            )
            Spacer(modifier = Modifier.height(15.dp))
            HorizontalDivider(thickness=2.dp,color=Color.Gray)
            Spacer(modifier = Modifier.height(5.dp))
            Text("Authors",color= MaterialTheme.colorScheme.primary, textAlign = TextAlign.Center,
                style= MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(10.dp))
            FlowRow(modifier=Modifier.fillMaxWidth().padding(10.dp, 5.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                authors.forEach { AuthorTag(it) }
            }
            Text("Published at: "+"${time}", modifier = Modifier.padding(20.dp),
                style= MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
fun AuthorTag(name: String) {
    Box(modifier=Modifier.border(width = 1.dp,color=Color.Black,shape= RoundedCornerShape(100.dp))
        ) {
        Text(text="${name}", color= MaterialTheme.colorScheme.primary, textAlign = TextAlign.Center,
            style= MaterialTheme.typography.bodySmall, modifier = Modifier.padding(8.dp))
    }
}
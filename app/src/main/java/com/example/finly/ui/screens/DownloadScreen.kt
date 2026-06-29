package com.example.finly.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finly.R
import com.example.finly.data.MockData

@Composable
fun DownloadScreen(onBack: () -> Unit) {
    val selectedTab = remember { mutableStateOf("视频") }
    val downloadedVideos = remember { MockData.getDownloadedVideos() }
    
    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF0A1628),
                            Color(0xFF1A2A4A),
                            Color(0xFF0D1B2A)
                        ),
                        start = androidx.compose.ui.geometry.Offset(0f, 0f),
                        end = androidx.compose.ui.geometry.Offset(1000f, 1000f)
                    )
                )
        ) {
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .background(Color(0xFF4A6FA5).copy(alpha = 0.25f), RoundedCornerShape(90.dp))
                    .align(Alignment.TopStart)
            )
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .background(Color(0xFF5B7BB2).copy(alpha = 0.2f), RoundedCornerShape(70.dp))
                    .align(Alignment.TopEnd)
            )
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .background(Color(0xFF4A6FA5).copy(alpha = 0.2f), RoundedCornerShape(80.dp))
                    .align(Alignment.BottomStart)
            )
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .background(Color(0xFF5B7BB2).copy(alpha = 0.15f), RoundedCornerShape(75.dp))
                    .align(Alignment.BottomEnd)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            DownloadTopBar(onBack = onBack)
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                TabItem(
                    label = "视频",
                    isSelected = selectedTab.value == "视频",
                    onClick = { selectedTab.value = "视频" }
                )
                TabItem(
                    label = "小说",
                    isSelected = selectedTab.value == "小说",
                    onClick = { selectedTab.value = "小说" }
                )
                TabItem(
                    label = "应用",
                    isSelected = selectedTab.value == "应用",
                onClick = { selectedTab.value = "应用" }
            )
        }
        
        LocalVideoItem()
        
        if (downloadedVideos.isNotEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "已下载",
                    style = TextStyle(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    ),
                    modifier = Modifier.padding(vertical = 12.dp)
                )
                
                downloadedVideos.forEach { video ->
                    DownloadedVideoItem(video = video)
                }
            }
        }
        
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "更多精彩内容",
                style = TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                ),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
            )
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MockData.videoData["电视剧"]?.take(6)?.forEach { video ->
                    DownloadRecommendItem(
                        title = video.title,
                        badge = video.badge
                    )
                }
            }
        }
        
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "已缓存${downloadedVideos.size}个视频，剩余126.4G可用",
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            )
        }
        }
    }
}

@Composable
fun DownloadedVideoItem(video: com.example.finly.data.VideoItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            .clickable { }
    ) {
        Box(
            modifier = Modifier
                .width(100.dp)
                .height(60.dp)
                .clip(RoundedCornerShape(8.dp))
        ) {
            Image(
                painter = painterResource(id = if (video.imageRes != 0) video.imageRes else R.drawable.a),
                contentDescription = video.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = video.title,
                style = TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White
                ),
                maxLines = 1
            )
            Text(
                text = video.episode ?: "",
                style = TextStyle(
                    fontSize = 10.sp,
                    color = Color.Gray
                ),
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun DownloadTopBar(onBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_back),
            contentDescription = "返回",
            modifier = Modifier
                .size(24.dp)
                .clickable { onBack() },
            tint = Color.White
        )
        Text(
            text = "我的下载",
            style = TextStyle(
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            ),
            modifier = Modifier.padding(start = 16.dp)
        )
    }
}

@Composable
fun LocalVideoItem() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(color = Color(0xFF333333), shape = RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_movie),
                contentDescription = "本地视频",
                modifier = Modifier.size(32.dp),
                tint = Color.Gray
            )
        }
        Column(
            modifier = Modifier.padding(start = 12.dp)
        ) {
            Text(
                text = "本地视频",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White
                )
            )
            Text(
                text = "0个视频",
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.Gray
                ),
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun DownloadRecommendItem(title: String, badge: String?) {
    Column(
        modifier = Modifier.width(120.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(color = Color(0xFF333333), shape = RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            badge?.let {
                Box(
                    modifier = Modifier
                        .padding(6.dp)
                        .background(
                            color = if (it == "VIP") Color(0xFFFF9800) else Color(0xFF6200EE),
                            shape = RoundedCornerShape(4.dp)
                        )
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                        .align(Alignment.TopStart),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = it,
                        style = TextStyle(
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                }
            }
            Text(
                text = title,
                style = TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )
        }
    }
}

package com.example.finly.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finly.R
import com.example.finly.data.MockData

@Composable
fun ReserveScreen(onBack: () -> Unit) {
    val selectedTab = remember { mutableStateOf("我的加追") }
    val selectedCategory = remember { mutableStateOf("全部") }
    val reservedVideos = remember { MockData.getReservedVideos() }
    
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
            ReserveTopBar(
                title = if (selectedTab.value == "我的加追") "我的加追" else "我的预约",
                onBack = onBack
            )
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                TabItem(
                    label = "我的加追",
                    isSelected = selectedTab.value == "我的加追",
                    onClick = { selectedTab.value = "我的加追" }
                )
                TabItem(
                label = "我的预约",
                isSelected = selectedTab.value == "我的预约",
                onClick = { selectedTab.value = "我的预约" }
            )
        }
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CategoryChip(
                label = "全部",
                isSelected = selectedCategory.value == "全部",
                onClick = { selectedCategory.value = "全部" }
            )
            CategoryChip(
                label = "剧集",
                isSelected = selectedCategory.value == "剧集",
                onClick = { selectedCategory.value = "剧集" }
            )
            CategoryChip(
                label = "个人专辑",
                isSelected = selectedCategory.value == "个人专辑",
                onClick = { selectedCategory.value = "个人专辑" }
            )
        }
        
        if (reservedVideos.isEmpty()) {
            EmptyState(
                message = "暂无相关内容",
                bottomText = "兵无常势，水无常形。"
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
            ) {
                reservedVideos.forEach { video ->
                    ReserveVideoItem(video = video)
                }
            }
        }
        }
    }
}

@Composable
fun ReserveVideoItem(video: com.example.finly.data.VideoItem) {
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
            Row(
                modifier = Modifier.padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                video.badge?.let {
                    Text(
                        text = it,
                        style = TextStyle(
                            fontSize = 10.sp,
                            color = Color(0xFFFF5722)
                        )
                    )
                }
                Text(
                    text = video.episode ?: "",
                    style = TextStyle(
                        fontSize = 10.sp,
                        color = Color.Gray
                    )
                )
            }
        }
    }
}

@Composable
fun ReserveTopBar(title: String, onBack: () -> Unit) {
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
            text = title,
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
fun TabItem(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Text(
        text = label,
        style = TextStyle(
            fontSize = 16.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = if (isSelected) Color.White else Color.Gray
        ),
        modifier = Modifier.clickable { onClick() }
    )
}

@Composable
fun CategoryChip(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .background(
                color = if (isSelected) Color(0xFF6200EE) else Color(0xFF333333),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onClick() }
    ) {
        Text(
            text = label,
            style = TextStyle(
                fontSize = 12.sp,
                color = if (isSelected) Color.White else Color.Gray
            )
        )
    }
}

@Composable
fun EmptyState(message: String, bottomText: String = "") {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = message,
            style = TextStyle(
                fontSize = 16.sp,
                color = Color.Gray
            ),
            modifier = Modifier.padding(top = 120.dp)
        )
        
        Box(
            modifier = Modifier
                .padding(top = 80.dp)
                .size(200.dp, 180.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_person),
                contentDescription = null,
                modifier = Modifier.size(120.dp),
                tint = Color.Gray.copy(alpha = 0.3f)
            )
        }
        
        if (bottomText.isNotEmpty()) {
            Text(
                text = bottomText,
                style = TextStyle(
                    fontSize = 14.sp,
                    color = Color.Gray
                ),
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

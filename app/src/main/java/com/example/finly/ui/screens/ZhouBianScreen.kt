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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finly.R
import com.example.finly.data.MockData

@Composable
fun ZhouBianScreen(onBack: () -> Unit) {
    val selectedTab = remember { mutableStateOf("IP") }
    val zhouBianVideos = remember { MockData.getZhouBianVideos() }
    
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
            ZhouBianTopBar(
                selectedTab = selectedTab.value,
                onTabSelect = { selectedTab.value = it },
                onBack = onBack
            )
            
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                MyOrderItem()
                
                if (zhouBianVideos.isNotEmpty()) {
                    Text(
                        text = "我的周边",
                        style = TextStyle(
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        ),
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    )
                    
                    zhouBianVideos.forEach { video ->
                        ZhouBianVideoItem(video = video)
                    }
                } else {
                    Text(
                        text = "暂时没有解锁的周边",
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = Color.Gray
                        ),
                        modifier = Modifier
                            .padding(top = 60.dp)
                            .fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun ZhouBianVideoItem(video: com.example.finly.data.VideoItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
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
fun ZhouBianTopBar(selectedTab: String, onTabSelect: (String) -> Unit, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color.Black)
    ) {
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
        }
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            TabItem(
                label = "IP",
                isSelected = selectedTab == "IP",
                onClick = { onTabSelect("IP") }
            )
            TabItem(
                label = "分类",
                isSelected = selectedTab == "分类",
                onClick = { onTabSelect("分类") }
            )
        }
    }
}

@Composable
fun MyOrderItem() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "我的订单",
            style = TextStyle(
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White
            )
        )
        Icon(
            painter = painterResource(id = R.drawable.ic_arrow_right),
            contentDescription = "更多",
            modifier = Modifier.size(20.dp),
            tint = Color.Gray
        )
    }
}

@Composable
fun IPUnlockSection(
    ipName: String,
    progressText: String,
    progressSubText: String,
    items: List<Pair<String, String>>
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .background(color = Color(0xFF1A1A1A), shape = RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = ipName,
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = progressText,
                    style = TextStyle(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFF9800)
                    )
                )
                Text(
                    text = progressSubText,
                    style = TextStyle(
                        fontSize = 12.sp,
                        color = Color(0xFFFF9800)
                    )
                )
            }
        }
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items.forEach { (name, count) ->
                UnlockItem(name = name, count = count)
            }
        }
    }
}

@Composable
fun UnlockItem(name: String, count: String) {
    Column(
        modifier = Modifier.width(100.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(color = Color(0xFF333333), shape = RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = name,
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            )
        }
        Text(
            text = "$name $count",
            style = TextStyle(
                fontSize = 11.sp,
                color = Color.Gray
            ),
            modifier = Modifier.padding(top = 6.dp)
        )
    }
}

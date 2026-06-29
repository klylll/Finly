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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import coil.compose.SubcomposeAsyncImage
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.finly.R
import com.example.finly.data.MockData
import com.example.finly.data.VideoItem
import com.example.finly.ui.navigation.Screen

@Composable
fun MoviesScreen(navController: NavController = rememberNavController()) {
    val scrollState = rememberScrollState()
    var selectedCategory by remember { mutableStateOf("历年好剧") }
    var selectedFilterTab by remember { mutableStateOf("题材") }
    var selectedTheme by remember { mutableStateOf("全部") }
    var selectedType by remember { mutableStateOf("全部") }
    var selectedActor by remember { mutableStateOf("全部") }
    var selectedRegion by remember { mutableStateOf("全部") }
    var sortByRating by remember { mutableStateOf(false) }
    var isFreeOnly by remember { mutableStateOf(false) }

    val allVideos = remember {
        MockData.videoData.values.flatten()
    }

    val allActors = remember {
        val actors = mutableSetOf<String>()
        allVideos.forEach { video ->
            video.actors.split("、").forEach { actor ->
                if (actor.isNotBlank()) actors.add(actor.trim())
            }
        }
        listOf("全部") + actors.toList().take(10)
    }

    val filteredVideos = remember(selectedCategory, selectedFilterTab, selectedTheme, selectedType, selectedActor, selectedRegion, isFreeOnly, sortByRating) {
        var result = allVideos

        when (selectedCategory) {
            "历年好剧" -> result = result.filter { it.type == "电视剧" }
            "电影片单" -> result = result.filter { it.type == "电影" }
            "排行榜" -> result = result.sortedByDescending { it.rating }.take(20)
        }

        if (selectedTheme != "全部" && selectedFilterTab == "题材") {
            result = result.filter { it.genre == selectedTheme }
        }

        if (selectedType != "全部" && selectedFilterTab == "品类") {
            result = result.filter { it.type == selectedType }
        }

        if (selectedActor != "全部" && selectedFilterTab == "演员") {
            result = result.filter { it.actors.contains(selectedActor) }
        }

        if (selectedRegion != "全部") {
            result = result.filter { it.region == selectedRegion }
        }

        if (isFreeOnly) {
            result = result.filter { it.badge != "VIP" }
        }

        if (sortByRating) {
            result = result.sortedByDescending { it.rating }
        }

        result.take(20)
    }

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
                .verticalScroll(scrollState)
        ) {
            MoviesTopBar()
            
            BannerSection()
            
            CategoryTabs(
                categories = listOf("历年好剧", "电影片单", "排行榜"),
                selected = selectedCategory,
                onSelect = { selectedCategory = it }
            )
            
            FilterSection(
                selectedFilterTab = selectedFilterTab,
                themes = listOf("全部", "爱情", "喜剧", "古装", "悬疑"),
                types = listOf("全部", "电视剧", "电影", "动漫", "综艺"),
                actors = allActors,
                regions = listOf("全部", "内地", "中国香港", "中国台湾", "美国"),
                selectedTheme = selectedTheme,
                selectedType = selectedType,
                selectedActor = selectedActor,
                selectedRegion = selectedRegion,
                sortByRating = sortByRating,
                isFreeOnly = isFreeOnly,
                onFilterTabSelect = { selectedFilterTab = it },
                onThemeSelect = { selectedTheme = it },
            onTypeSelect = { selectedType = it },
            onActorSelect = { selectedActor = it },
            onRegionSelect = { selectedRegion = it },
            onRatingSortToggle = { sortByRating = !sortByRating },
            onFreeOnlyToggle = { isFreeOnly = !isFreeOnly }
        )
        
        ContentList(
            videos = filteredVideos,
            sortByRating = sortByRating,
            onRatingClick = { sortByRating = !sortByRating },
            onItemClick = { videoId ->
                navController.navigate(Screen.VideoDetail.createRoute(videoId))
            }
        )
        }
    }
}

@Composable
fun MoviesTopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "06-21",
            style = TextStyle(
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        )
        
        Row(
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_search),
                contentDescription = "搜索",
                modifier = Modifier.size(24.dp),
                tint = Color.White
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_filter),
                contentDescription = "筛选",
                modifier = Modifier.size(24.dp),
                tint = Color.White
            )
        }
    }
}

@Composable
fun BannerSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(420.dp)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color(0xFF2D2D2D), shape = RoundedCornerShape(12.dp))
        ) {
            androidx.compose.foundation.Image(
                painter = painterResource(id = R.drawable.a),
                contentDescription = "Banner",
                modifier = Modifier.fillMaxSize(),
                contentScale = androidx.compose.ui.layout.ContentScale.Crop
            )
            
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.3f),
                                Color.Black.copy(alpha = 0.8f)
                            )
                        )
                    )
            )
            
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .align(Alignment.BottomStart)
            ) {
                Text(
                    text = "只要记住你的名字\n不管你在世界的哪个地方\n我一定会去见你",
                    style = TextStyle(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.White
                    ),
                    lineHeight = 22.sp
                )
                
                Text(
                    text = "《你的名字。》9.7分 浪漫爱情",
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.White.copy(alpha = 0.7f)
                    ),
                    modifier = Modifier.padding(top = 12.dp)
                )
                
                Text(
                    text = "远不止唯美纯爱的青春之歌",
                    style = TextStyle(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    ),
                    modifier = Modifier.padding(top = 8.dp)
                )
                
                Text(
                    text = "这部经典动画电影，很多人夸漏了这一点",
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.White.copy(alpha = 0.7f)
                    ),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

@Composable
fun CategoryTabs(categories: List<String>, selected: String, onSelect: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        categories.forEach { category ->
            val isSelected = selected == category
            Box(
                modifier = Modifier
                    .height(44.dp)
                    .background(
                        color = if (isSelected) Color(0xFF3D3D3D) else Color(0xFF2D2D2D),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .clickable { onSelect(category) },
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        painter = when (category) {
                            "历年好剧" -> painterResource(id = R.drawable.ic_history)
                            "电影片单" -> painterResource(id = R.drawable.ic_movie)
                            else -> painterResource(id = R.drawable.ic_rank)
                        },
                        contentDescription = category,
                        modifier = Modifier.size(18.dp),
                        tint = Color.White
                    )
                    Text(
                        text = category,
                        style = TextStyle(
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color.White
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun FilterSection(
    selectedFilterTab: String,
    themes: List<String>,
    types: List<String>,
    actors: List<String>,
    regions: List<String>,
    selectedTheme: String,
    selectedType: String,
    selectedActor: String,
    selectedRegion: String,
    sortByRating: Boolean,
    isFreeOnly: Boolean,
    onFilterTabSelect: (String) -> Unit,
    onThemeSelect: (String) -> Unit,
    onTypeSelect: (String) -> Unit,
    onActorSelect: (String) -> Unit,
    onRegionSelect: (String) -> Unit,
    onRatingSortToggle: (Boolean) -> Unit,
    onFreeOnlyToggle: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .background(color = Color(0xFF1A1A1A))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilterTab(
                    label = "题材",
                    isActive = selectedFilterTab == "题材",
                    onClick = { onFilterTabSelect("题材") }
                )
                FilterTab(
                    label = "品类",
                    isActive = selectedFilterTab == "品类",
                    onClick = { onFilterTabSelect("品类") }
                )
                FilterTab(
                    label = "演员",
                    isActive = selectedFilterTab == "演员",
                    onClick = { onFilterTabSelect("演员") }
                )
            }
            
            Icon(
                painter = painterResource(id = R.drawable.ic_grid),
                contentDescription = "切换视图",
                modifier = Modifier.size(24.dp),
                tint = Color.White
            )
        }
        
        when (selectedFilterTab) {
            "题材" -> {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    themes.forEach { theme ->
                        FilterChip(
                            label = theme,
                            isSelected = selectedTheme == theme,
                            onClick = { onThemeSelect(theme) }
                        )
                    }
                }
            }
            "品类" -> {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    types.forEach { type ->
                        FilterChip(
                            label = type,
                            isSelected = selectedType == type,
                            onClick = { onTypeSelect(type) }
                        )
                    }
                }
            }
            "演员" -> {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    actors.forEach { actor ->
                        FilterChip(
                            label = actor,
                            isSelected = selectedActor == actor,
                            onClick = { onActorSelect(actor) }
                        )
                    }
                }
            }
        }
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "地区",
                style = TextStyle(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.Gray
                )
            )
            regions.forEach { region ->
                FilterChip(
                    label = region,
                    isSelected = selectedRegion == region,
                    onClick = { onRegionSelect(region) },
                    small = true
                )
            }
        }
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ToggleButton(
                    label = "高分优先",
                    isSelected = sortByRating,
                    onClick = { onRatingSortToggle(!sortByRating) }
                )
                ToggleButton(
                    label = "仅看免费",
                    isSelected = isFreeOnly,
                    onClick = { onFreeOnlyToggle(!isFreeOnly) }
                )
            }
            
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "展开",
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.Gray
                    )
                )
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_down),
                    contentDescription = "展开",
                    modifier = Modifier.size(16.dp),
                    tint = Color.Gray
                )
            }
        }
    }
}

@Composable
fun FilterTab(label: String, isActive: Boolean, onClick: () -> Unit = {}) {
    Text(
        text = label,
        style = TextStyle(
            fontSize = 14.sp,
            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
            color = if (isActive) Color.White else Color.Gray
        ),
        modifier = Modifier.clickable { onClick() }
    )
}

@Composable
fun FilterChip(label: String, isSelected: Boolean, onClick: () -> Unit, small: Boolean = false) {
    Box(
        modifier = Modifier
            .height(if (small) 28.dp else 32.dp)
            .background(
                color = if (isSelected) Color(0xFF6200EE) else Color(0xFF2D2D2D),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = TextStyle(
                fontSize = if (small) 12.sp else 14.sp,
                fontWeight = FontWeight.Normal,
                color = if (isSelected) Color.White else Color.Gray
            ),
            modifier = Modifier.padding(horizontal = if (small) 12.dp else 16.dp)
        )
    }
}

@Composable
fun ToggleButton(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(18.dp)
                .background(
                    color = if (isSelected) Color(0xFF6200EE) else Color(0xFF3D3D3D),
                    shape = RoundedCornerShape(4.dp)
                )
                .clickable { onClick() },
            contentAlignment = Alignment.Center
        ) {
            if (isSelected) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_check),
                    contentDescription = "选中",
                    modifier = Modifier.size(14.dp),
                    tint = Color.White
                )
            }
        }
        Text(
            text = label,
            style = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = Color.White
            )
        )
    }
}

@Composable
fun ContentList(
    videos: List<VideoItem>,
    sortByRating: Boolean,
    onRatingClick: () -> Unit,
    onItemClick: (Int) -> Unit = {}
) {
    Column(
        modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 80.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "共 ${videos.size} 部",
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            )
            Row(
                modifier = Modifier.clickable { onRatingClick() },
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "评分",
                    style = TextStyle(
                        fontSize = 12.sp,
                        color = if (sortByRating) Color(0xFF6200EE) else Color.Gray,
                        fontWeight = if (sortByRating) FontWeight.Bold else FontWeight.Normal
                    )
                )
                Icon(
                    painter = painterResource(id = if (sortByRating) R.drawable.ic_arrow_down else R.drawable.ic_arrow_down),
                    contentDescription = "排序",
                    modifier = Modifier.size(12.dp),
                    tint = if (sortByRating) Color(0xFF6200EE) else Color.Gray
                )
            }
        }
        videos.forEach { video ->
            ContentItem(
                video = video,
                onClick = { onItemClick(video.id) }
            )
        }
    }
}

@Composable
fun ContentItem(video: VideoItem, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .width(140.dp)
                .height(100.dp)
                .clip(RoundedCornerShape(8.dp))
        ) {
            Image(
                painter = painterResource(id = if (video.imageRes != 0) video.imageRes else R.drawable.a),
                contentDescription = video.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            video.badge?.let { badge ->
                Text(
                    text = badge,
                    style = TextStyle(
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    ),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(4.dp)
                        .background(
                            color = if (badge == "VIP") Color(0xFFFF9800) else Color(0xFFE91E63),
                            shape = RoundedCornerShape(4.dp)
                        )
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }
        
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = video.title,
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    ),
                    maxLines = 1
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "★ ${video.rating}",
                    style = TextStyle(
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFF9800)
                    )
                )
                Text(
                    text = video.type + " · " + video.region + " · " + video.year,
                    style = TextStyle(
                        fontSize = 11.sp,
                        color = Color.White
                    )
                )
            }
            
            Text(
                text = video.subtitle,
                style = TextStyle(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.White
                ),
                maxLines = 1
            )
            
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                video.episode?.let {
                    Text(
                        text = it,
                        style = TextStyle(
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color(0xFFFF9800)
                        )
                    )
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_play),
                        contentDescription = "播放",
                        modifier = Modifier.size(16.dp),
                        tint = Color.Gray
                    )
                    Text(
                        text = video.playCount,
                        style = TextStyle(
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color.Gray
                        )
                    )
                }
            }
        }
    }
}

package com.example.finly.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.finly.data.MockData
import com.example.finly.ui.components.CarouselBanner
import com.example.finly.ui.components.CategoryNavBar
import com.example.finly.ui.components.FilterBottomSheet
import com.example.finly.ui.components.SearchBar
import com.example.finly.ui.components.VideoGrid
import com.example.finly.ui.navigation.Screen

@Composable
fun HomeScreen(navController: NavController = rememberNavController()) {
    var selectedCategory by remember { mutableStateOf("首页") }
    var showFilter by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()
    
    var filterType by remember { mutableStateOf("全部") }
    var filterRegion by remember { mutableStateOf("全部") }
    var filterYear by remember { mutableStateOf("全部") }
    var filterQuality by remember { mutableStateOf("全部") }
    var filterSort by remember { mutableStateOf("最热") }
    var isFilterApplied by remember { mutableStateOf(false) }

    val displayVideos = if (isFilterApplied) {
        MockData.filterVideos(
            type = filterType,
            region = filterRegion,
            year = filterYear,
            quality = filterQuality,
            sort = filterSort
        )
    } else {
        MockData.videoData[selectedCategory] ?: emptyList()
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
            SearchBar(
                onSearchClick = { navController.navigate(Screen.Search.route) },
                onFilterClick = { showFilter = true }
            )

            CategoryNavBar(
                categories = MockData.categories,
                selectedCategory = selectedCategory,
                onCategorySelected = {
                    selectedCategory = it
                    isFilterApplied = false
                }
            )

            CarouselBanner(
                items = MockData.carouselData,
                onItemClick = { videoId ->
                    navController.navigate(Screen.VideoDetail.createRoute(videoId))
                }
            )

            if (isFilterApplied) {
                FilterResultHeader(
                    count = displayVideos.size,
                    onClearFilter = {
                        isFilterApplied = false
                        filterType = "全部"
                        filterRegion = "全部"
                        filterYear = "全部"
                        filterQuality = "全部"
                        filterSort = "最热"
                    }
                )
            }

            VideoGrid(
                videos = displayVideos,
                onVideoClick = { videoId ->
                    navController.navigate(Screen.VideoDetail.createRoute(videoId))
                }
            )
        }
    }

    FilterBottomSheet(
        show = showFilter,
        initialType = filterType,
        initialRegion = filterRegion,
        initialYear = filterYear,
        initialQuality = filterQuality,
        initialSort = filterSort,
        onDismiss = { showFilter = false },
        onApply = { filters ->
            filterType = filters["type"] ?: "全部"
            filterRegion = filters["region"] ?: "全部"
            filterYear = filters["year"] ?: "全部"
            filterQuality = filters["quality"] ?: "全部"
            filterSort = filters["sort"] ?: "最热"
            isFilterApplied = true
            showFilter = false
        }
    )
}

@Composable
fun FilterResultHeader(count: Int, onClearFilter: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "共找到 $count 个结果",
            style = TextStyle(
                fontSize = 12.sp,
                color = Color.Gray
            )
        )
        Text(
            text = "清除筛选",
            style = TextStyle(
                fontSize = 12.sp,
                color = Color(0xFF6200EE)
            ),
            modifier = Modifier.clickable { onClearFilter() }
        )
    }
}

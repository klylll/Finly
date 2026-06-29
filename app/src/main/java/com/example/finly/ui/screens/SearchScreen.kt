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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.finly.R
import com.example.finly.data.MockData
import com.example.finly.data.SearchHistoryStore
import com.example.finly.ui.components.VideoGrid
import com.example.finly.ui.navigation.Screen

@Composable
fun SearchScreen(navController: NavController = rememberNavController(), onBack: () -> Unit) {
    var searchText by remember { mutableStateOf("") }
    var searchHistory by remember { mutableStateOf(SearchHistoryStore.history) }

    val hotSearchPool = remember {
        listOf(
            "庆余年第二季", "与凤行", "浪姐6", "歌手2024", "繁花",
            "永夜星河", "狐妖小红娘", "奔跑吧", "斗罗大陆", "琅琊榜",
            "你的名字", "流浪地球2", "三体", "狂飙", "漫长的季节",
            "莲花楼", "长相思", "苍兰诀", "开端", "星汉灿烂",
            "大奉打更人", "深海", "封神第一部", "满江红", "独行月球",
            "万里归途", "人生大事", "消失的她", "孤注一掷", "八角笼中",
            "海贼王", "咒术回战", "间谍过家家", "一人之下", "时光代理人"
        )
    }
    var hotSearches by remember { mutableStateOf(hotSearchPool.shuffled().take(8)) }
    var showResults by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
    ) {
        SearchInputBar(
            searchText = searchText,
            onSearchTextChange = { searchText = it },
            onBack = {
                if (showResults) {
                    searchText = ""
                    showResults = false
                } else {
                    onBack()
                }
            },
            onSearch = {
                if (searchText.isNotEmpty()) {
                    SearchHistoryStore.add(searchText)
                    searchHistory = SearchHistoryStore.history
                    showResults = true
                }
            }
        )

        if (showResults && searchText.isNotEmpty()) {
            SearchResultsList(
                query = searchText,
                onVideoClick = { videoId ->
                    navController.navigate(Screen.VideoDetail.createRoute(videoId))
                }
            )
        } else {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {
                SearchHistorySection(
                    history = searchHistory,
                    onItemClick = {
                        searchText = it
                        SearchHistoryStore.add(it)
                        searchHistory = SearchHistoryStore.history
                        showResults = true
                    },
                    onDeleteItem = {
                        SearchHistoryStore.remove(it)
                        searchHistory = SearchHistoryStore.history
                    },
                    onClear = {
                        SearchHistoryStore.clear()
                        searchHistory = SearchHistoryStore.history
                    }
                )

                HotSearchSection(
                    hotSearches = hotSearches,
                    onItemClick = {
                        searchText = it
                        SearchHistoryStore.add(it)
                        searchHistory = SearchHistoryStore.history
                        showResults = true
                    },
                    onRefresh = { hotSearches = hotSearchPool.shuffled().take(8) }
                )
            }
        }
    }
}

@Composable
fun SearchInputBar(
    searchText: String,
    onSearchTextChange: (String) -> Unit,
    onBack: () -> Unit,
    onSearch: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_back),
            contentDescription = "返回",
            modifier = Modifier
                .size(24.dp)
                .clickable { onBack() },
            tint = Color.Black
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .height(50.dp)
                .background(
                    color = Color(0xFFF5F5F5),
                    shape = RoundedCornerShape(25.dp)
                )
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            TextField(
                value = searchText,
                onValueChange = onSearchTextChange,
                placeholder = {
                    Text(
                        text = "搜索你感兴趣的内容",
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    )
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { onSearch() }),
                textStyle = TextStyle(
                    fontSize = 14.sp,
                    color = Color.Black
                ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = Color(0xFF6200EE)
                ),
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_search),
                        contentDescription = "搜索",
                        modifier = Modifier.size(20.dp),
                        tint = Color.Gray
                    )
                },
                trailingIcon = {
                    if (searchText.isNotEmpty()) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_close),
                            contentDescription = "清除",
                            modifier = Modifier
                                .size(20.dp)
                                .clickable { onSearchTextChange("") },
                            tint = Color.Gray
                        )
                    }
                }
            )
        }

        Text(
            text = "搜索",
            style = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF6200EE)
            ),
            modifier = Modifier.clickable { onSearch() }
        )
    }
}

@Composable
fun SearchHistorySection(
    history: List<String>,
    onItemClick: (String) -> Unit,
    onDeleteItem: (String) -> Unit,
    onClear: () -> Unit
) {
    if (history.isEmpty()) return

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "搜索历史",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_trash),
                contentDescription = "清空",
                modifier = Modifier
                    .size(20.dp)
                    .clickable { onClear() },
                tint = Color.Gray
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            history.forEach { item ->
                Row(
                    modifier = Modifier
                        .background(
                            color = Color(0xFFF5F5F5),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .clickable { onItemClick(item) }
                        .padding(start = 12.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = item,
                        style = TextStyle(
                            fontSize = 12.sp,
                            color = Color.Black
                        )
                    )
                    Icon(
                        painter = painterResource(id = R.drawable.ic_close),
                        contentDescription = "删除",
                        modifier = Modifier
                            .size(16.dp)
                            .clickable { onDeleteItem(item) },
                        tint = Color(0xFF999999)
                    )
                }
            }
        }
    }
}

@Composable
fun HotSearchSection(
    hotSearches: List<String>,
    onItemClick: (String) -> Unit,
    onRefresh: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🔥",
                    style = TextStyle(fontSize = 16.sp)
                )
                Text(
                    text = "热门搜索",
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                )
            }
            Text(
                text = "换一批",
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.Gray
                ),
                modifier = Modifier.clickable { onRefresh() }
            )
        }

        Column(
            modifier = Modifier.padding(top = 12.dp)
        ) {
            hotSearches.forEachIndexed { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .clickable { onItemClick(item) },
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${index + 1}",
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = when (index) {
                                0 -> Color.Red
                                1 -> Color(0xFFFF5722)
                                2 -> Color(0xFFFF9800)
                                else -> Color.Gray
                            }
                        ),
                        modifier = Modifier.width(24.dp)
                    )
                    Text(
                        text = item,
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = Color.Black
                        )
                    )
                    if (index == 0) {
                        Box(
                            modifier = Modifier
                                .background(
                                    color = Color.Red,
                                    shape = RoundedCornerShape(4.dp)
                                )
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "热",
                                style = TextStyle(
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                        }
                    }
                    if (index == 2) {
                        Box(
                            modifier = Modifier
                                .background(
                                    color = Color(0xFF4CAF50),
                                    shape = RoundedCornerShape(4.dp)
                                )
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "新",
                                style = TextStyle(
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SearchResultsList(query: String, onVideoClick: (Int) -> Unit = {}) {
    val searchResults = remember(query) { MockData.searchVideos(query) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 80.dp)
    ) {
        if (searchResults.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 60.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "没有找到相关视频",
                    style = TextStyle(
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                )
            }
        } else {
            Text(
                text = "找到 ${searchResults.size} 个相关视频",
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.Gray
                ),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            VideoGrid(videos = searchResults, onVideoClick = onVideoClick)
        }
    }
}

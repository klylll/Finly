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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.finly.R
import com.example.finly.data.MockData
import com.example.finly.data.api.ApiManager
@Composable
fun MovieAnalysisScreen(navController: NavController = rememberNavController()) {
    var searchText by remember { mutableStateOf("") }
    var analysisTrigger by remember { mutableStateOf(0) }
    var currentQuery by remember { mutableStateOf("") }
    var isAnalyzing by remember { mutableStateOf(false) }
    var analysisResult by remember { mutableStateOf<String?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isLocalResult by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()

    LaunchedEffect(analysisTrigger) {
        if (analysisTrigger > 0 && currentQuery.isNotEmpty()) {
            isAnalyzing = true
            analysisResult = null
            errorMessage = null
            isLocalResult = false

            try {
                val aiResponse = ApiManager.qwenService.searchAndFilter(currentQuery)

                if (aiResponse != null && aiResponse.isNotBlank()) {
                    analysisResult = aiResponse
                } else {
                    analysisResult = generateLocalAnalysis(currentQuery)
                    isLocalResult = true
                }
            } catch (e: Exception) {
                analysisResult = generateLocalAnalysis(currentQuery)
                isLocalResult = true
            } finally {
                isAnalyzing = false
            }
        }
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
                .padding(bottom = 80.dp)
        ) {
            HeaderSection()

            SearchInputSection(
                searchText = searchText,
                onSearchTextChange = { searchText = it },
                onAnalyze = {
                    if (searchText.isNotEmpty()) {
                        currentQuery = searchText
                        analysisTrigger++
                    }
                }
            )

            AnalysisResultSection(
                isAnalyzing = isAnalyzing,
                analysisResult = analysisResult,
                errorMessage = errorMessage,
                isLocalResult = isLocalResult,
                navController = navController
            )
        }
    }
}

@Composable
fun HeaderSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(Color(0xFF1A365D), Color(0xFF2C5282)),
                    start = androidx.compose.ui.geometry.Offset(0f, 0f),
                    end = androidx.compose.ui.geometry.Offset(1000f, 1000f)
                )
            )
            .padding(horizontal = 16.dp, vertical = 28.dp)
    ) {
        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_star),
                    contentDescription = "电影分析",
                    modifier = Modifier.size(32.dp),
                    tint = Color(0xFF64B5F6)
                )
                Text(
                    text = "电影分析",
                    style = TextStyle(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )
            }
            Text(
                text = "AI智能分析，为你推荐最适合的影片",
                style = TextStyle(
                    fontSize = 14.sp,
                    color = Color(0xFF90CAF9)
                ),
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
fun SearchInputSection(
    searchText: String,
    onSearchTextChange: (String) -> Unit,
    onAnalyze: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .background(color = Color(0xFF1E3A5F), shape = RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Column {
            Text(
                text = "输入电影名称或关键词",
                style = TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF64B5F6)
                ),
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .background(
                            color = Color(0xFF0D1B2A),
                            shape = RoundedCornerShape(24.dp)
                        )
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    TextField(
                        value = searchText,
                        onValueChange = onSearchTextChange,
                        placeholder = {
                            Text(
                                text = "例如：科幻电影、悬疑片...",
                                style = TextStyle(
                                    fontSize = 14.sp,
                                    color = Color(0xFF5B7BB2)
                                )
                            )
                        },
                        singleLine = true,
                        textStyle = TextStyle(
                            fontSize = 14.sp,
                            color = Color.White
                        ),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            cursorColor = Color(0xFF64B5F6)
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_search),
                                contentDescription = "搜索",
                                modifier = Modifier.size(20.dp),
                                tint = Color(0xFF64B5F6)
                            )
                        }
                    )
                }

                Box(
                    modifier = Modifier
                        .height(48.dp)
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(Color(0xFFFF9800), Color(0xFFFF5722))
                            ),
                            shape = RoundedCornerShape(24.dp)
                        )
                        .clickable { onAnalyze() }
                        .padding(horizontal = 20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "分析",
                        style = TextStyle(
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun AnalysisResultSection(
    isAnalyzing: Boolean,
    analysisResult: String?,
    errorMessage: String?,
    isLocalResult: Boolean = false,
    navController: NavController
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 20.dp)
    ) {
        Text(
            text = "分析结果",
            style = TextStyle(
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        )

        if (isAnalyzing) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
                    .background(color = Color(0xFF1E3A5F), shape = RoundedCornerShape(12.dp))
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "🤖 AI正在分析...",
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF64B5F6)
                        )
                    )
                    Text(
                        text = "正分析，请稍候...",
                        style = TextStyle(
                            fontSize = 12.sp,
                            color = Color(0xFF90CAF9)
                        ),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        } else if (errorMessage != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
                    .background(color = Color(0xFF3E1F1F), shape = RoundedCornerShape(12.dp))
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "❌ 分析出错",
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFFF5252)
                        )
                    )
                    Text(
                        text = errorMessage,
                        style = TextStyle(
                            fontSize = 12.sp,
                            color = Color(0xFFFFCDD2)
                        ),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        } else if (analysisResult == null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
                    .background(color = Color(0xFF1E3A5F), shape = RoundedCornerShape(12.dp))
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_search),
                        contentDescription = "搜索",
                        modifier = Modifier.size(48.dp),
                        tint = Color(0xFF5B7BB2)
                    )
                    Text(
                        text = "输入关键词开始分析",
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = Color(0xFF90CAF9)
                        ),
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .background(color = Color(0xFF1E3A5F), shape = RoundedCornerShape(12.dp))
                    .padding(20.dp)
            ) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_star),
                            contentDescription = "AI",
                            modifier = Modifier.size(24.dp),
                            tint = if (isLocalResult) Color(0xFFFF9800) else Color(0xFF64B5F6)
                        )
                        Text(
                            text = if (isLocalResult) "本地分析报告" else "AI智能分析报告",
                            style = TextStyle(
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isLocalResult) Color(0xFFFF9800) else Color(0xFF64B5F6)
                            )
                        )
                    }

                    if (isLocalResult) {
                        Text(
                            text = "📡 当前网络不可用，已切换至本地数据",
                            style = TextStyle(
                                fontSize = 12.sp,
                                color = Color(0xFFFF9800)
                            ),
                            modifier = Modifier.padding(top = 6.dp)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp)
                            .background(color = Color(0xFF0D1B2A), shape = RoundedCornerShape(8.dp))
                            .padding(16.dp)
                    ) {
                        Text(
                            text = analysisResult
                                .lines()
                                .filter { line ->
                                    !line.trim().contains("海报路径") &&
                                    !line.trim().startsWith("🖼️") &&
                                    !line.trim().startsWith("https://") &&
                                    !line.trim().startsWith("http://")
                                }
                                .joinToString("\n"),
                            style = TextStyle(
                                fontSize = 14.sp,
                                color = Color(0xFFE3F2FD),
                                lineHeight = 24.sp
                            )
                        )
                    }


                }
            }
        }
    }
}

fun generateLocalAnalysis(query: String): String {
    val videos = MockData.searchVideos(query).take(5)

    if (videos.isEmpty()) {
        return "未找到与「$query」相关的影片，请尝试其他关键词。\n\n推荐搜索：\n- 科幻电影\n- 悬疑影片\n- 喜剧电影\n- 爱情电影\n- 动画电影"
    }

    val sb = StringBuilder()
    sb.append("根据您搜索的「$query」关键词，为您精选了以下 ${videos.size} 部相关影片：\n\n")

    videos.forEachIndexed { index, video ->
        val rating = video.rating
        val recommendLevel = when {
            rating >= 9.0 -> "强烈推荐"
            rating >= 8.0 -> "推荐"
            rating >= 7.0 -> "可以一看"
            else -> "谨慎观看"
        }

        val positiveComments = when (video.genre) {
            "古装" -> listOf(
                "服化道精美，画面质感一流",
                "剧情紧凑不拖沓，越看越上头",
                "演员演技在线，角色塑造立体",
                "打戏精彩，动作设计用心"
            )
            "悬疑" -> listOf(
                "剧情烧脑，反转不断",
                "伏笔埋得很好，结局出人意料",
                "节奏把控到位，紧张感十足",
                "逻辑在线，细节值得推敲"
            )
            "喜剧" -> listOf(
                "笑点密集，全程轻松愉快",
                "不尴尬不生硬，自然好笑",
                "有笑有泪，温情治愈",
                "梗多又新，适合放松观看"
            )
            "爱情" -> listOf(
                "感情线细腻动人",
                "CP感十足，甜到心里",
                "情节浪漫，少女心爆棚",
                "爱情观正，不狗血不虐心"
            )
            "动作" -> listOf(
                "打戏精彩，拳拳到肉",
                "场面宏大，视觉震撼",
                "节奏紧凑，全程高能",
                "特效精良，制作用心"
            )
            else -> listOf(
                "制作精良，值得一看",
                "剧情引人入胜",
                "演员表现出色",
                "画面质感上乘"
            )
        }

        val negativeComments = when {
            rating >= 9.0 -> "几乎零差评，口碑爆棚"
            rating >= 8.0 -> "少数观众觉得节奏稍慢，但整体瑕不掩瑜"
            rating >= 7.0 -> "部分剧情略显套路，但整体表现不错"
            else -> "剧情有些地方不够合理，期望值不要太高"
        }

        sb.append("🎬 ${video.title}\n\n")
        sb.append("📝 简介：${video.subtitle}\n")
        sb.append("🎥 导演：${video.director}\n")
        sb.append("🌟 主演：${video.actors}\n")
        sb.append("📅 上映时间：${video.year}年\n")
        sb.append("⭐ 评分：${rating}分\n")
        sb.append("📊 网上评论：")
        sb.append(positiveComments[index % positiveComments.size] + "。")
        sb.append(negativeComments + "。\n")
        sb.append("💡 是否推荐：$recommendLevel")

        val reason = when {
            rating >= 9.0 -> "—— 评分高达${rating}分，口碑炸裂，绝对不容错过的佳作！"
            rating >= 8.0 -> "—— ${rating}分的优质作品，${video.genre}类型爱好者必看"
            rating >= 7.0 -> "—— 整体表现尚可，闲来无事可以看看"
            else -> "—— 评分偏低，建议先看看预告片再决定"
        }
        sb.append(reason)

        if (index < videos.size - 1) {
            sb.append("\n\n")
        }
    }

    sb.append("\n\n💫 以上就是为您推荐的影片，希望能找到您喜欢的那一部！")

    return sb.toString()
}



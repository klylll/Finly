package com.example.finly.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finly.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterBottomSheet(
    show: Boolean,
    initialType: String = "全部",
    initialRegion: String = "全部",
    initialYear: String = "全部",
    initialQuality: String = "全部",
    initialSort: String = "最热",
    onDismiss: () -> Unit,
    onApply: (Map<String, String>) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    
    if (show) {
        ModalBottomSheet(
            onDismissRequest = onDismiss,
            sheetState = sheetState,
            containerColor = Color.White,
            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
        ) {
            FilterContent(
                initialType = initialType,
                initialRegion = initialRegion,
                initialYear = initialYear,
                initialQuality = initialQuality,
                initialSort = initialSort,
                onApply = { filters ->
                    onApply(filters)
                },
                onReset = { }
            )
        }
    }
}

@Composable
fun FilterContent(
    initialType: String = "全部",
    initialRegion: String = "全部",
    initialYear: String = "全部",
    initialQuality: String = "全部",
    initialSort: String = "最热",
    onApply: (Map<String, String>) -> Unit,
    onReset: () -> Unit
) {
    var selectedType by remember { mutableStateOf(initialType) }
    var selectedRegion by remember { mutableStateOf(initialRegion) }
    var selectedYear by remember { mutableStateOf(initialYear) }
    var selectedQuality by remember { mutableStateOf(initialQuality) }
    var selectedSort by remember { mutableStateOf(initialSort) }

    androidx.compose.runtime.LaunchedEffect(initialType, initialRegion, initialYear, initialQuality, initialSort) {
        selectedType = initialType
        selectedRegion = initialRegion
        selectedYear = initialYear
        selectedQuality = initialQuality
        selectedSort = initialSort
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(500.dp)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "筛选",
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            )
            Text(
                text = "重置",
                style = TextStyle(
                    fontSize = 14.sp,
                    color = Color.Gray
                ),
                modifier = Modifier.clickable { onReset() }
            )
        }

        FilterSection(
            title = "类型",
            options = listOf("全部", "电视剧", "电影", "动漫", "综艺", "纪录片"),
            selected = selectedType,
            onSelect = { selectedType = it }
        )

        FilterSection(
            title = "地区",
            options = listOf("全部", "内地", "中国香港", "中国台湾", "美国", "韩国"),
            selected = selectedRegion,
            onSelect = { selectedRegion = it }
        )

        FilterSection(
            title = "年份",
            options = listOf("全部", "2024", "2023", "2022", "2021", "2020"),
            selected = selectedYear,
            onSelect = { selectedYear = it }
        )

        FilterSection(
            title = "画质",
            options = listOf("全部", "4K", "1080P", "720P", "标清"),
            selected = selectedQuality,
            onSelect = { selectedQuality = it }
        )

        FilterSection(
            title = "排序",
            options = listOf("最热", "最新", "评分最高", "播放最多"),
            selected = selectedSort,
            onSelect = { selectedSort = it }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(44.dp)
                    .background(
                        color = Color(0xFFF5F5F5),
                        shape = RoundedCornerShape(22.dp)
                    )
                    .clickable { onReset() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "重置",
                    style = TextStyle(
                        fontSize = 14.sp,
                        color = Color.Black
                    )
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(44.dp)
                    .background(
                        color = Color(0xFF6200EE),
                        shape = RoundedCornerShape(22.dp)
                    )
                    .clickable {
                        onApply(
                            mapOf(
                                "type" to selectedType,
                                "region" to selectedRegion,
                                "year" to selectedYear,
                                "quality" to selectedQuality,
                                "sort" to selectedSort
                            )
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "确定",
                    style = TextStyle(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )
            }
        }
    }
}

@Composable
fun FilterSection(
    title: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 20.dp)
    ) {
        Text(
            text = title,
            style = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            options.forEach { option ->
                val isSelected = selected == option
                FilterChip(
                    label = option,
                    isSelected = isSelected,
                    onClick = { onSelect(option) }
                )
            }
        }
    }
}

@Composable
fun FilterChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .background(
                color = if (isSelected) Color(0xFF6200EE).copy(alpha = 0.1f) else Color(0xFFF5F5F5),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = TextStyle(
                fontSize = 13.sp,
                color = if (isSelected) Color(0xFF6200EE) else Color.Black
            )
        )
    }
}

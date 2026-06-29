package com.example.finly.ui.screens
import androidx.compose.runtime.mutableStateOf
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
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.finly.R
import com.example.finly.data.MockData
import com.example.finly.data.UserManager
import com.example.finly.data.VideoItem
import com.example.finly.ui.navigation.Screen

@Composable
fun ProfileScreen(navController: NavController = rememberNavController()) {
    val scrollState = rememberScrollState()
    val isLoggedIn = remember { mutableStateOf(UserManager.isLoggedIn()) }
    val currentUser = remember { UserManager.getCurrentUser() }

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
            ProfileTopBar()
            
            UserInfoCard(
                isLoggedIn = isLoggedIn.value,
                username = currentUser?.nickname,
                onLoginClick = {
                    navController.navigate("auth")
                },
                onLogoutClick = {
                    UserManager.logout()
                    isLoggedIn.value = false
                }
            )
            
            FunctionButtons(
                navController = navController,
                isLoggedIn = isLoggedIn.value,
                onNeedLogin = {
                    navController.navigate("auth")
                }
            )
            
            WatchHistorySection(navController = navController)
        }
    }
}

@Composable
fun ProfileTopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(Color(0xFF1A365D), Color(0xFF2C5282)),
                    start = androidx.compose.ui.geometry.Offset(0f, 0f),
                    end = androidx.compose.ui.geometry.Offset(1000f, 1000f)
                )
            )
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_menu),
            contentDescription = "菜单",
            modifier = Modifier.size(24.dp),
            tint = Color(0xFF64B5F6)
        )
        
        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_signal),
                contentDescription = "免流量",
                modifier = Modifier.size(24.dp),
                tint = Color(0xFF64B5F6)
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_scan),
                contentDescription = "扫一扫",
                modifier = Modifier.size(24.dp),
                tint = Color(0xFF64B5F6)
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_message),
                contentDescription = "消息",
                modifier = Modifier.size(24.dp),
                tint = Color(0xFF64B5F6)
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_settings),
                contentDescription = "设置",
                modifier = Modifier.size(24.dp),
                tint = Color(0xFF64B5F6)
            )
        }
    }
}

@Composable
fun UserInfoCard(
    isLoggedIn: Boolean,
    username: String?,
    onLoginClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .height(120.dp)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(Color(0xFF1A365D), Color(0xFF2C5282)),
                    start = androidx.compose.ui.geometry.Offset(0f, 0f),
                    end = androidx.compose.ui.geometry.Offset(1000f, 1000f)
                ),
                shape = RoundedCornerShape(12.dp)
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(color = Color.White.copy(alpha = 0.15f), shape = RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_person),
                    contentDescription = "头像",
                    modifier = Modifier.size(48.dp),
                    tint = Color(0xFF64B5F6)
                )
            }
            
            if (isLoggedIn) {
                Column(
                    modifier = Modifier
                        .padding(start = 16.dp)
                        .weight(1f),
                    verticalArrangement = Arrangement.Center
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = username ?: "用户",
                            style = TextStyle(
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                        Box(
                            modifier = Modifier
                                .height(18.dp)
                                .background(color = Color(0xFFFF9800), shape = RoundedCornerShape(4.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "VIP0",
                                style = TextStyle(
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp)
                            )
                        }
                    }
                    
                    Text(
                        text = "积分: 0    钻石: 0",
                        style = TextStyle(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color.White.copy(alpha = 0.8f)
                        ),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                    
                    Text(
                        text = "退出登录",
                        style = TextStyle(
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.7f)
                        ),
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .clickable { onLogoutClick() }
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .padding(start = 16.dp)
                        .weight(1f),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "点击登录",
                        style = TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        ),
                        modifier = Modifier.clickable { onLoginClick() }
                    )
                    
                    Text(
                        text = "登录后享受更多精彩内容",
                        style = TextStyle(
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        ),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun VipCardSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .background(color = Color(0xFF1E3A5F), shape = RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            VipItem(
                title = "视频VIP",
                subtitle = "618特惠",
                hasDiscount = true
            )
            
            VipItem(
                title = "体育VIP",
                subtitle = "立即开通",
                hasDiscount = false
            )
            
            VipItem(
                title = "JUMP卡上新",
                subtitle = "年轻人专属会员",
                hasDiscount = false
            )
        }
        
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
                .height(1.dp)
                .background(color = Color(0xFF42A5F5))
        )
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_gift),
                contentDescription = "免费领",
                modifier = Modifier.size(16.dp),
                tint = Color(0xFF64B5F6)
            )
            Text(
                text = "免费领 VIP卡",
                style = TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color(0xFF64B5F6)
                ),
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

@Composable
fun VipItem(title: String, subtitle: String, hasDiscount: Boolean) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = title,
            style = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF64B5F6)
            )
        )
        Text(
            text = subtitle,
            style = TextStyle(
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                color = if (hasDiscount) Color(0xFFFF9800) else Color(0xFF90CAF9)
            ),
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
fun FunctionButtons(
    navController: NavController,
    isLoggedIn: Boolean,
    onNeedLogin: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .background(color = Color(0xFF1E3A5F), shape = RoundedCornerShape(12.dp))
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        FunctionButton(
            icon = R.drawable.ic_reserve,
            label = "预约/加追",
            tint = Color(0xFF64B5F6),
            textColor = Color(0xFF90CAF9),
            onClick = {
                if (isLoggedIn) {
                    navController.navigate(Screen.Reserve.route)
                } else {
                    onNeedLogin()
                }
            }
        )
        FunctionButton(
            icon = R.drawable.ic_download,
            label = "下载",
            tint = Color(0xFF64B5F6),
            textColor = Color(0xFF90CAF9),
            onClick = {
                if (isLoggedIn) {
                    navController.navigate(Screen.Download.route)
                } else {
                    onNeedLogin()
                }
            }
        )
        FunctionButton(
            icon = R.drawable.ic_favorite,
            label = "收藏",
            tint = Color(0xFF64B5F6),
            textColor = Color(0xFF90CAF9),
            onClick = {
                if (isLoggedIn) {
                    navController.navigate(Screen.Favorite.route)
                } else {
                    onNeedLogin()
                }
            }
        )
        FunctionButton(
            icon = R.drawable.ic_zhoubian,
            label = "我的周边",
            tint = Color(0xFF64B5F6),
            textColor = Color(0xFF90CAF9),
            onClick = {
                if (isLoggedIn) {
                    navController.navigate(Screen.ZhouBian.route)
                } else {
                    onNeedLogin()
                }
            }
        )
    }
}

@Composable
fun FunctionButton(
    icon: Int, 
    label: String, 
    tint: Color = Color.Black,
    textColor: Color = Color.Black,
    onClick: () -> Unit = {}
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = label,
            modifier = Modifier.size(32.dp),
            tint = tint
        )
        Text(
            text = label,
            style = TextStyle(
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                color = textColor
            ),
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
fun WatchHistorySection(navController: NavController) {
    val scrollState = rememberScrollState()
    
    val historyVideoList = remember {
        listOfNotNull<VideoItem>(
            MockData.findVideoById(1),
            MockData.findVideoById(2),
            MockData.findVideoById(3),
            MockData.findVideoById(4),
            MockData.findVideoById(5),
            MockData.findVideoById(6),
            MockData.findVideoById(7),
            MockData.findVideoById(8),
            MockData.findVideoById(9),
            MockData.findVideoById(10)
        )
    }
    
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .background(color = Color(0xFF1E3A5F), shape = RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_history),
                        contentDescription = "观看历史",
                        modifier = Modifier.size(20.dp),
                        tint = Color(0xFF64B5F6)
                    )
                    Text(
                        text = "观看历史",
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF64B5F6)
                        ),
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_right),
                    contentDescription = "更多",
                    modifier = Modifier.size(20.dp),
                    tint = Color.Gray
                )
            }
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .horizontalScroll(scrollState),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                historyVideoList.forEach { video ->
                    HistoryItem(
                        video = video,
                        modifier = Modifier.width(120.dp),
                        onClick = {
                            navController.navigate(Screen.VideoDetail.createRoute(video.id))
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun HistoryItem(
    video: VideoItem,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .clip(RoundedCornerShape(8.dp))
        ) {
            androidx.compose.foundation.Image(
                painter = painterResource(id = if (video.imageRes != 0) video.imageRes else R.drawable.a),
                contentDescription = video.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = androidx.compose.ui.layout.ContentScale.Crop
            )
        }
        Text(
            text = video.episode ?: "",
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                color = Color(0xFFFF9800)
            ),
            modifier = Modifier
                .padding(top = 4.dp)
                .align(Alignment.End)
        )
        Text(
            text = video.title,
            style = TextStyle(
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                color = Color.Black
            ),
            modifier = Modifier.padding(top = 4.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun AdSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .height(80.dp)
            .background(color = Color(0xFFE8F5E9), shape = RoundedCornerShape(8.dp))
            .padding(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .width(60.dp)
                    .height(56.dp)
                    .background(color = Color.White, shape = RoundedCornerShape(4.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.a),
                    contentDescription = "广告",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            
            Column(
                modifier = Modifier.padding(start = 12.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "拥抱AI, 从体验元宝开",
                    style = TextStyle(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                )
                Text(
                    text = "始!",
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.Gray
                    )
                )
            }
            
            Box(
                modifier = Modifier
                    .padding(start = 12.dp)
                    .height(32.dp)
                    .width(60.dp)
                    .background(color = Color(0xFF6200EE), shape = RoundedCornerShape(4.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "下载应用",
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )
            }
            
            Icon(
                painter = painterResource(id = R.drawable.ic_close),
                contentDescription = "关闭",
                modifier = Modifier
                    .padding(start = 8.dp)
                    .size(16.dp),
                tint = Color.Gray
            )
        }
    }
}

@Composable
fun OtherFeatures() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, bottom = 80.dp)
            .background(color = Color.White, shape = RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Column {
            FeatureItem(icon = R.drawable.ic_game, label = "我的游戏")
            FeatureItem(icon = R.drawable.ic_credit, label = "额度")
        }
    }
}

@Composable
fun FeatureItem(icon: Int, label: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .clickable { },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = label,
                modifier = Modifier.size(20.dp),
                tint = Color(0xFFFF9800)
            )
            Text(
                text = label,
                style = TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.Black
                ),
                modifier = Modifier.padding(start = 12.dp)
            )
        }
        Icon(
            painter = painterResource(id = R.drawable.ic_arrow_right),
            contentDescription = "更多",
            modifier = Modifier.size(18.dp),
            tint = Color.Gray
        )
    }
}

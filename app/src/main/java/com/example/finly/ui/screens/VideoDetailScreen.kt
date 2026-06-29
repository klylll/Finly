package com.example.finly.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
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
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.finly.R
import com.example.finly.data.MockData
import com.example.finly.data.UserManager
import com.example.finly.data.VideoItem
import com.example.finly.ui.navigation.Screen

@Composable
fun VideoDetailScreen(
    video: VideoItem?,
    onBack: () -> Unit,
    navController: NavController = rememberNavController()
) {
    var isPlaying by remember { mutableStateOf(false) }
    var currentTab by remember { mutableStateOf("简介") }
    var isReserved by remember { mutableStateOf(MockData.isVideoReserved(video?.id ?: 0)) }
    var isFavorite by remember { mutableStateOf(MockData.isVideoFavorited(video?.id ?: 0)) }
    var isZhouBian by remember { mutableStateOf(MockData.isVideoZhouBian(video?.id ?: 0)) }
    var showLoginPrompt by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
    ) {
        VideoPlayerSection(
            title = video?.title ?: "视频标题",
            imageRes = video?.imageRes ?: 0,
            isPlaying = isPlaying,
            onPlayToggle = { isPlaying = !isPlaying },
            onBack = onBack
        )

        Column(
            modifier = Modifier.verticalScroll(rememberScrollState())
        ) {
            VideoInfoSection(
                video = video,
                isReserved = isReserved,
                isFavorite = isFavorite,
                isZhouBian = isZhouBian,
                onReserveClick = {
                    if (UserManager.isLoggedIn()) {
                        isReserved = !isReserved
                        MockData.toggleReserve(video?.id ?: 0)
                    } else {
                        navController.navigate("auth")
                    }
                },
                onDownloadClick = {
                    if (UserManager.isLoggedIn()) {
                        MockData.addDownload(video)
                    } else {
                        navController.navigate("auth")
                    }
                },
                onFavoriteClick = {
                    if (UserManager.isLoggedIn()) {
                        isFavorite = !isFavorite
                        MockData.toggleFavorite(video?.id ?: 0)
                    } else {
                        navController.navigate("auth")
                    }
                },
                onZhouBianClick = {
                    if (UserManager.isLoggedIn()) {
                        isZhouBian = !isZhouBian
                        MockData.toggleZhouBian(video?.id ?: 0)
                    } else {
                        navController.navigate("auth")
                    }
                }
            )
            
            TabSection(
                tabs = listOf("简介", "评论", "相关推荐"),
                selected = currentTab,
                onSelect = { currentTab = it }
            )

            when (currentTab) {
                "简介" -> DescriptionSection(video = video)
                "评论" -> CommentsSection(video = video)
                "相关推荐" -> RelatedVideosSection(video = video, navController = navController)
            }
        }
    }
}

@Composable
fun VideoPlayerSection(
    title: String,
    imageRes: Int = 0,
    isPlaying: Boolean,
    onPlayToggle: () -> Unit,
    onBack: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
    ) {
        // 视频封面图
        Image(
            painter = painterResource(id = if (imageRes != 0) imageRes else R.drawable.a),
            contentDescription = "视频封面",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // 半透明遮罩层
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.Black.copy(alpha = 0.35f))
        )
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = if (isPlaying) R.drawable.ic_pause else R.drawable.ic_play_large),
                contentDescription = if (isPlaying) "暂停" else "播放",
                modifier = Modifier
                    .size(64.dp)
                    .clickable { onPlayToggle() },
                tint = Color.White.copy(alpha = 0.9f)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .align(Alignment.TopCenter),
            horizontalArrangement = Arrangement.SpaceBetween,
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
                    fontSize = 14.sp,
                    color = Color.White
                ),
                maxLines = 1
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_cast),
                contentDescription = "投屏",
                modifier = Modifier.size(24.dp),
                tint = Color.White
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp)
                .align(Alignment.BottomCenter)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .background(color = Color.Gray.copy(alpha = 0.5f))
            ) {
                Box(
                    modifier = Modifier
                        .width(80.dp)
                        .height(3.dp)
                        .background(color = Color(0xFFFF5722))
                )
            }
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "01:23",
                    style = TextStyle(
                        fontSize = 10.sp,
                        color = Color.White
                    )
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_pip),
                        contentDescription = "小窗",
                        modifier = Modifier.size(18.dp),
                        tint = Color.White
                    )
                    Icon(
                        painter = painterResource(id = R.drawable.ic_fullscreen),
                        contentDescription = "全屏",
                        modifier = Modifier.size(18.dp),
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun VideoInfoSection(
    video: VideoItem?,
    isReserved: Boolean,
    isFavorite: Boolean,
    isZhouBian: Boolean,
    onReserveClick: () -> Unit,
    onDownloadClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    onZhouBianClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = video?.title ?: "视频标题",
            style = TextStyle(
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        )

        Row(
            modifier = Modifier.padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            video?.badge?.let { badge ->
                Box(
                    modifier = Modifier
                        .background(color = Color(0xFFFF5722), shape = RoundedCornerShape(4.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = badge,
                        style = TextStyle(
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                }
            }
            Text(
                text = video?.episode ?: "",
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            )
            Text(
                text = "1234万播放",
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            ActionItem(
                icon = R.drawable.ic_reserve,
                label = if (isReserved) "已加追" else "预约/加追",
                count = "",
                isActive = isReserved,
                onClick = onReserveClick
            )
            ActionItem(
                icon = R.drawable.ic_download,
                label = "下载",
                count = "",
                onClick = onDownloadClick
            )
            ActionItem(
                icon = R.drawable.ic_favorite,
                label = if (isFavorite) "已收藏" else "收藏",
                count = "",
                isActive = isFavorite,
                onClick = onFavoriteClick
            )
            ActionItem(
                icon = R.drawable.ic_zhoubian,
                label = if (isZhouBian) "已添加" else "周边",
                count = "",
                isActive = isZhouBian,
                onClick = onZhouBianClick
            )
        }
    }
}

@Composable
fun ActionItem(
    icon: Int,
    label: String,
    count: String,
    isActive: Boolean = false,
    onClick: () -> Unit = {}
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = label,
            modifier = Modifier.size(24.dp),
            tint = if (isActive) Color(0xFFFF5722) else Color.Gray
        )
        Row(
            modifier = Modifier.padding(top = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = TextStyle(
                    fontSize = 10.sp,
                    color = if (isActive) Color(0xFFFF5722) else Color.Gray
                )
            )
            if (count.isNotEmpty()) {
                Text(
                    text = count,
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
fun TabSection(
    tabs: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color(0xFFF5F5F5))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        tabs.forEach { tab ->
            val isSelected = selected == tab
            Text(
                text = tab,
                style = TextStyle(
                    fontSize = 14.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    color = if (isSelected) Color(0xFF6200EE) else Color.Black
                ),
                modifier = Modifier
                    .clickable { onSelect(tab) }
                    .let {
                        if (isSelected) {
                            it.padding(bottom = 4.dp)
                        } else it
                    }
            )
        }
    }
}

@Composable
fun DescriptionSection(video: VideoItem?) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "剧情简介",
            style = TextStyle(
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        )
        Text(
            text = video?.subtitle ?: "暂无简介",
            style = TextStyle(
                fontSize = 14.sp,
                color = Color.Gray
            ),
            modifier = Modifier.padding(top = 8.dp),
            lineHeight = 20.sp
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            InfoItem(label = "导演", value = video?.director ?: "未知")
            InfoItem(label = "主演", value = video?.actors ?: "未知")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            InfoItem(label = "类型", value = "${video?.type ?: "未知"}/${video?.genre ?: ""}")
            InfoItem(label = "地区", value = video?.region ?: "未知")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            InfoItem(label = "年份", value = video?.year ?: "未知")
            InfoItem(label = "语言", value = if (video?.region == "内地") "国语" else if (video?.region == "英国" || video?.region == "美国") "英语" else "原声")
        }
    }
}

@Composable
fun InfoItem(label: String, value: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = "$label：",
            style = TextStyle(
                fontSize = 12.sp,
                color = Color.Gray
            )
        )
        Text(
            text = value,
            style = TextStyle(
                fontSize = 12.sp,
                color = Color.Black
            )
        )
    }
}

@Composable
fun CommentsSection(video: VideoItem?) {
    val comments = when (video?.type) {
        "电视剧" -> getTVSeriesComments()
        "电影" -> getMovieComments()
        "动漫" -> getAnimeComments()
        "综艺" -> getVarietyComments()
        "纪录片" -> getDocumentaryComments()
        "体育" -> getSportsComments()
        else -> getTVSeriesComments()
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        comments.forEach { comment ->
            CommentItem(
                username = comment.username,
                content = comment.content,
                time = comment.time,
                likes = comment.likes
            )
        }
    }
}

private fun getTVSeriesComments(): List<CommentData> = listOf(
    CommentData("追剧达人", "一口气看了8集停不下来！剧情节奏把控得很好，每一集结尾都留悬念，制作水准在线。", "2小时前", "1258"),
    CommentData("光影捕手", "服化道和场景都很用心，能看出来制作成本不低。支线再多一点会更丰满。", "5小时前", "867"),
    CommentData("深夜不关机", "从第一季追到现在，改编得很成功，既保留了原著精髓，又有电视剧该有的节奏感。", "8小时前", "2341"),
    CommentData("冷静看剧", "整体7分吧，特效有进步，但有些角色塑造还是太单薄，配角戏份可以再丰富一些。", "12小时前", "543"),
    CommentData("吃瓜不信谣", "身边朋友都在看，被安利来的。国产剧能有这个水准很欣慰，就是更新太慢了！", "1天前", "1689"),
    CommentData("剧荒拯救者", "最近唯一一部不快进看的剧。每个演员都在线，特别喜欢里面的配乐。", "1天前", "432"),
    CommentData("夜深了请安静", "豆瓣高分实至名归，导演很会拍，镜头语言很有质感，用心在做作品。", "2天前", "967")
)

private fun getMovieComments(): List<CommentData> = listOf(
    CommentData("银幕旅人", "大银幕看果然不一样，视觉效果拉满！情节紧凑没有尿点，两个多小时一晃就过去了。", "1小时前", "2098"),
    CommentData("爆米花终结者", "剧情中规中矩，但特效和动作场面值得一张电影票。彩蛋很惊喜，片尾别急着走。", "3小时前", "1532"),
    CommentData("失眠电影院", "IMAX场看的，音效震得座椅都在抖。故事稍微老套了点，但演员演技撑起来了。", "6小时前", "987"),
    CommentData("野生影评人", "导演这次尝试很大胆，虽然不是所有人都能接受这种叙事方式，但我个人很喜欢。", "9小时前", "1654"),
    CommentData("剧透不礼貌", "前半段铺垫略长，后半段全程高能。反转设计得很妙，完全没想到。值得二刷！", "14小时前", "756"),
    CommentData("周末看什么", "配乐太加分了！汉斯·季默的配乐永远能让我起鸡皮疙瘩，为配乐打满分。", "1天前", "1123"),
    CommentData("黑猫不熬夜", "看完有点意犹未尽，开放式结局留给观众很多想象空间。已经和朋友讨论了一整晚。", "2天前", "489")
)

private fun getAnimeComments(): List<CommentData> = listOf(
    CommentData("二次元居民", "制作组太懂了！战斗场面帧数爆炸，每一帧都能当壁纸。追番预定！", "1小时前", "3256"),
    CommentData("宅家看番", "OP和ED都很好听，已经单曲循环了。声优阵容豪华，配音演技在线。", "4小时前", "2108"),
    CommentData("漫评君", "这季经费肉眼可见的足，动作流畅度比上一季提升了不止一个档次。剧情也终于进主线了。", "7小时前", "1892"),
    CommentData("手办收集者", "还原度很高，名场面拍得很有感觉。就是更新太慢了，每周都在煎熬等待。", "10小时前", "1567"),
    CommentData("深夜动画宅", "原作粉表示很满意，改编没有魔改，反而加了一些不错的原创细节。", "15小时前", "2341"),
    CommentData("番剧猎人", "画风太戳我了！色彩搭配和光影处理都很棒，视觉享受。推荐给所有喜欢这个类型的。", "1天前", "876"),
    CommentData("不看不是二次元", "年度最佳番剧预定！剧情、画面、音乐、声优全员在线，没有什么明显短板。", "2天前", "4123")
)

private fun getVarietyComments(): List<CommentData> = listOf(
    CommentData("综艺研究员", "这期笑点太密集了，全程笑到肚子疼。嘉宾化学反应太好了！", "30分钟前", "3589"),
    CommentData("下饭首选", "每期必看，边吃饭边看太快乐了。希望节目组继续保持这个水准。", "2小时前", "2876"),
    CommentData("弹幕小王子", "名场面预定！这个游戏环节太搞笑了，反复拉进度条看了三遍。", "4小时前", "1987"),
    CommentData("综艺打卡机", "常驻嘉宾越来越有默契了，每一期都有新梗。这个综艺是真的下饭。", "7小时前", "1543"),
    CommentData("追综不睡觉", "剪辑很用心，节奏把控到位，没有拖沓的感觉。就是时长太短了不够看！", "10小时前", "2234"),
    CommentData("沙发土豆", "嘉宾阵容绝了，每个人都有自己的笑点担当。看综艺就是为了开心，这节目做到了。", "1天前", "1123"),
    CommentData("放松时间到", "上班一天累了，打开这个综艺放松一下，效果比喝咖啡还好。太治愈了！", "1天前", "678")
)

private fun getDocumentaryComments(): List<CommentData> = listOf(
    CommentData("纪录片猎人", "每一帧都是壁纸级别！摄影团队辛苦了，把自然之美拍得如此震撼。", "1小时前", "1567"),
    CommentData("知识就是力量", "解说很专业，信息量很大。看完对这个世界又多了几分了解，推荐给所有人。", "3小时前", "1234"),
    CommentData("地理迷", "BBC的纪录片从不让人失望。这次的主题选得很好，切入点很有深度。", "5小时前", "2089"),
    CommentData("深夜学知识", "画面太美了！从高空俯拍的镜头尤其震撼，大自然的力量令人敬畏。", "8小时前", "967"),
    CommentData("行走的百科", "科普做得深入浅出，不懂这个领域也能轻松看懂。配乐和解说都很到位。", "12小时前", "1543"),
    CommentData("地球守望者", "看完感触很深，环境保护真的很重要。纪录片就该有这样的社会意义。", "1天前", "2341"),
    CommentData("纪录片日记", "制作周期听说很长，成片效果完全值得等待。这种匠心之作越来越少了。", "2天前", "876")
)

private fun getSportsComments(): List<CommentData> = listOf(
    CommentData("球场老炮", "这场太精彩了！最后几分钟心脏都快跳出来了，逆转太燃！", "10分钟前", "4521"),
    CommentData("运动狂热", "看回放都觉得紧张，现场观众太幸福了。这个赛季越来越有意思了。", "1小时前", "3892"),
    CommentData("周末打球吗", "技战术分析做得很到位，学到了不少东西。准备下场球试试这些套路。", "3小时前", "2345"),
    CommentData("数据控", "从数据上看确实占优，控球率和射门转化率都碾压对手。赢得很合理。", "5小时前", "1876"),
    CommentData("体育生日常", "解说很专业，分析得很透彻。希望能多请这样的解说嘉宾。", "8小时前", "1234"),
    CommentData("深夜看球不睡", "熬夜看这场比赛值了！精彩程度堪比决赛，双方都发挥出了最高水平。", "12小时前", "2987"),
    CommentData("体育资讯台", "最佳球员实至名归，全场表现无可挑剔。期待下一场比赛！", "1天前", "1654")
)

private data class CommentData(
    val username: String,
    val content: String,
    val time: String,
    val likes: String
)

@Composable
fun CommentItem(username: String, content: String, time: String, likes: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(color = Color(0xFFE0E0E0), shape = RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = username.take(1),
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray
                )
            )
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = username,
                style = TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                )
            )
            Text(
                text = content,
                style = TextStyle(
                    fontSize = 14.sp,
                    color = Color.Black
                ),
                modifier = Modifier.padding(top = 4.dp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = time,
                    style = TextStyle(
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_like),
                        contentDescription = "点赞",
                        modifier = Modifier.size(16.dp),
                        tint = Color.Gray
                    )
                    Text(
                        text = likes,
                        style = TextStyle(
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun RelatedVideosSection(video: VideoItem?, navController: NavController) {
    // 根据当前视频类型和类别筛选相关视频（排除当前视频本身）
    val relatedVideos = if (video != null) {
        MockData.allVideos
            .filter { it.type == video.type || it.genre == video.genre }
            .filter { it.id != video.id }
            .shuffled()
            .take(6)
    } else {
        MockData.allVideos.shuffled().take(6)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "相关推荐",
            style = TextStyle(
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        )

        Column(
            modifier = Modifier.padding(top = 12.dp)
        ) {
            relatedVideos.forEach { relatedVideo ->
                RelatedVideoItem(
                    video = relatedVideo,
                    navController = navController
                )
            }
        }
    }
}

@Composable
fun RelatedVideoItem(video: VideoItem, navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable {
                navController.navigate(Screen.VideoDetail.createRoute(video.id))
            },
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .width(140.dp)
                .height(80.dp)
                .clip(RoundedCornerShape(8.dp))
        ) {
            Image(
                painter = painterResource(id = if (video.imageRes != 0) video.imageRes else R.drawable.a),
                contentDescription = video.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            // 右上角评分标签
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .background(color = Color(0xCCFF6600), shape = RoundedCornerShape(bottomStart = 6.dp))
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text(
                    text = video.rating.toString(),
                    style = TextStyle(
                        fontSize = 10.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
            // 底部集数/标签
            Text(
                text = video.episode ?: video.badge ?: "正片",
                style = TextStyle(
                    fontSize = 10.sp,
                    color = Color.White
                ),
                modifier = Modifier
                    .background(color = Color.Black.copy(alpha = 0.6f))
                    .padding(horizontal = 4.dp, vertical = 2.dp)
                    .align(Alignment.BottomEnd)
            )
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = video.title,
                style = TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                ),
                maxLines = 2
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = video.subtitle,
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.Gray
                ),
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "12.3万播放",
                style = TextStyle(
                    fontSize = 10.sp,
                    color = Color.Gray
                )
            )
        }
    }
}

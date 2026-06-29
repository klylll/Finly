package com.example.finly.data

data class VideoItem(
    val id: Int,
    val title: String,
    val subtitle: String,
    val badge: String? = null,
    val episode: String? = null,
    val type: String = "电视剧",
    val genre: String = "爱情",
    val region: String = "内地",
    val year: String = "2024",
    val quality: String = "HD",
    val rating: Float = 8.0f,
    val playCount: String = "100万",
    val director: String = "张三",
    val actors: String = "李四、王五",
    val posterUrl: String = "",
    val imageRes: Int = 0
)

data class CarouselItem(
    val id: Int,
    val title: String,
    val subtitle: String? = null,
    val imageRes: Int = 0
)

object MockData {
    private var isLoggedIn = false
    private var currentUser: User? = null
    
    data class User(
        val username: String,
        val nickname: String,
        val avatar: String = ""
    )
    
    fun isUserLoggedIn(): Boolean = isLoggedIn
    
    fun getCurrentUser(): User? = currentUser
    
    fun login(username: String, password: String): Boolean {
        if (username.isNotEmpty() && password.isNotEmpty()) {
            isLoggedIn = true
            currentUser = User(username = username, nickname = username)
            return true
        }
        return false
    }
    
    fun register(username: String, password: String, confirmPassword: String): Boolean {
        if (username.isNotEmpty() && password.isNotEmpty() && password == confirmPassword) {
            isLoggedIn = true
            currentUser = User(username = username, nickname = username)
            return true
        }
        return false
    }
    
    fun logout() {
        isLoggedIn = false
        currentUser = null
    }
    
    val categories = listOf(
        "首页",
        "电视剧",
        "电影",
        "动漫",
        "综艺",
        "纪录片",
        "体育"
    )

    val filterTypes = listOf("全部", "电视剧", "电影", "动漫", "综艺", "纪录片", "体育", "少儿")
    val filterGenres = listOf("全部", "爱情", "喜剧", "古装", "悬疑", "犯罪", "动作")
    val filterRegions = listOf("全部", "内地", "中国香港", "中国台湾", "美国", "韩国", "日本", "英国")
    val filterYears = listOf("全部", "2024", "2023", "2022", "2021", "2020", "2000-2009")
    val filterQualities = listOf("全部", "4K", "1080P", "720P", "标清")
    val filterSorts = listOf("最热", "最新", "评分最高", "播放最多")

    val carouselData = listOf(
        CarouselItem(1, "霸总VS年下！人气女王身陷爱情追逐", "全网独播", com.example.finly.R.drawable.fanhua),
        CarouselItem(2, "年度爆款仙侠巨制来袭", "火热上映", com.example.finly.R.drawable.qingyuniandisanji),
        CarouselItem(3, "热血青春，燃爆这个夏天", "限时免费", com.example.finly.R.drawable.kuangbiao),
        CarouselItem(4, "全新季强势回归", "会员抢先看", com.example.finly.R.drawable.langyabang),
        CarouselItem(5, "年度必看纪录片", "独家首播", com.example.finly.R.drawable.fanhua),
        CarouselItem(6, "体育赛事全程直播", "高清观看", com.example.finly.R.drawable.nbachangguisai)
    )

    fun searchVideos(query: String): List<VideoItem> {
        if (query.isBlank()) return emptyList()
        val allVideos = videoData.values.flatten()
        return allVideos.filter {
            it.title.contains(query, ignoreCase = true) ||
            it.subtitle.contains(query, ignoreCase = true)
        }.take(20)
    }

    fun filterVideos(
        category: String = "全部",
        type: String = "全部",
        genre: String = "全部",
        region: String = "全部",
        year: String = "全部",
        quality: String = "全部",
        sort: String = "最热"
    ): List<VideoItem> {
        var result = videoData.values.flatten()

        if (category != "全部") {
            result = result.filter { it.type == category }
        }

        if (type != "全部") {
            result = result.filter { it.type == type }
        }

        if (genre != "全部") {
            result = result.filter { it.genre == genre }
        }

        if (region != "全部") {
            result = result.filter { it.region == region }
        }

        if (year != "全部") {
            if (year.contains("-")) {
                val range = year.split("-").map { it.toIntOrNull() ?: 0 }
                result = result.filter {
                    val y = it.year.toIntOrNull() ?: 0
                    y in range[0]..range[1]
                }
            } else {
                result = result.filter { it.year == year }
            }
        }

        if (quality != "全部") {
            result = result.filter { it.quality == quality }
        }

        result = when (sort) {
            "评分最高" -> result.sortedByDescending { it.rating }
            else -> result
        }

        return result.take(40)
    }
    
    val allVideos: List<VideoItem>
        get() = videoData.values.flatten()

    val videoData = mapOf(
        "首页" to listOf(
            VideoItem(1, "莫离", "开虐预警？王妃雨中追夫", "限免中", "更新至29集", "电视剧", "古装", "内地", "2024", "1080P", 8.5f, "1234万", "林玉芬", "白鹿、王星越", imageRes = com.example.finly.R.drawable.a),
            VideoItem(2, "剑来 第二季", "挥剑论道，少年起而行之！", "限免中", "全27集", "动漫", "动作", "内地", "2024", "1080P", 9.2f, "5678万", "王昕", "陈张太康、苏尚卿", imageRes = com.example.finly.R.drawable.kaiduan),
            VideoItem(3, "主角", "怂包软蛋！花姨替秦娥撑腰", "限免中", "全46集", "电视剧", "爱情", "内地", "2023", "1080P", 8.0f, "3456万", "张艺谋", "刘浩存、王阳", imageRes = com.example.finly.R.drawable.zhenhuanchuan),
            VideoItem(4, "半熟恋人5", "刺激！情敌同看夺爱名场面", null, "更新至06-22期", "综艺", "爱情", "内地", "2024", "1080P", 7.5f, "2345万", "李维嘉", "谢楠、杜海涛", imageRes = com.example.finly.R.drawable.a),
            VideoItem(5, "斗破苍穹 年番", "萧炎重返加玛帝国", "限免中", "更新至108集", "动漫", "动作", "内地", "2023", "1080P", 8.8f, "7890万", "赵丙乐", "不一、叶知秋", imageRes = com.example.finly.R.drawable.a),
            VideoItem(6, "庆余年 第三季", "权谋纷争再起", "VIP", "更新至15集", "电视剧", "古装", "内地", "2024", "4K", 9.3f, "9876万", "孙皓", "张若昀、李沁、陈道明", imageRes = com.example.finly.R.drawable.qingyuniandisanji),
            VideoItem(7, "繁花", "时代浪潮中的人生沉浮", null, "全30集", "电视剧", "爱情", "内地", "2023", "1080P", 9.0f, "6789万", "王家卫", "胡歌、马伊琍、唐嫣", imageRes = com.example.finly.R.drawable.fanhua),
            VideoItem(8, "三体", "宇宙级文明碰撞", "VIP", "全30集", "电视剧", "悬疑", "内地", "2023", "4K", 8.7f, "5678万", "杨磊", "张鲁一、于和伟、陈瑾", imageRes = com.example.finly.R.drawable.santi),
            VideoItem(9, "狂飙", "正义与邪恶的终极对决", null, "全39集", "电视剧", "犯罪", "内地", "2023", "1080P", 8.5f, "8901万", "徐纪周", "张译、张颂文、李一桐", imageRes = com.example.finly.R.drawable.kuangbiao),
            VideoItem(10, "漫长的季节", "悬疑烧脑神作", null, "全12集", "电视剧", "悬疑", "内地", "2023", "1080P", 9.4f, "4567万", "辛爽", "范伟、秦昊、陈明昊", imageRes = com.example.finly.R.drawable.qingyuniandisanji),
            VideoItem(11, "隐秘的角落", "爬山名场面来袭", null, "全12集", "电视剧", "悬疑", "内地", "2020", "1080P", 8.8f, "3456万", "辛爽", "秦昊、王景春、张颂文", imageRes = com.example.finly.R.drawable.yinmidejiaoluo),
            VideoItem(12, "沉默的真相", "十年追凶路", null, "全12集", "电视剧", "犯罪", "内地", "2020", "1080P", 9.2f, "5678万", "陈奕甫", "廖凡、白宇、谭卓", imageRes = com.example.finly.R.drawable.chenmodezhenxiang),
            VideoItem(13, "白夜追凶", "双胞胎兄弟联手破案", null, "全32集", "电视剧", "犯罪", "内地", "2017", "720P", 9.0f, "6789万", "王伟", "潘粤明、王泷正、吕晓霖", imageRes = com.example.finly.R.drawable.baiyezhuixiong),
            VideoItem(14, "无证之罪", "雪人连环杀人案", null, "全12集", "电视剧", "犯罪", "内地", "2017", "720P", 8.2f, "3456万", "吕行", "秦昊、邓家佳、姚橹", imageRes = com.example.finly.R.drawable.wuzhengzhizui),
            VideoItem(15, "开端", "时间循环拯救计划", null, "全15集", "电视剧", "悬疑", "内地", "2022", "1080P", 7.9f, "7890万", "孙墨龙", "白敬亭、赵今麦、刘奕君", imageRes = com.example.finly.R.drawable.kaiduan),
            VideoItem(16, "人世间", "五十年中国百姓生活史", null, "全58集", "电视剧", "爱情", "内地", "2022", "1080P", 8.4f, "5678万", "李路", "雷佳音、殷桃、辛柏青", imageRes = com.example.finly.R.drawable.renshijian),
            VideoItem(17, "父母爱情", "平凡夫妻的浪漫", null, "全44集", "电视剧", "爱情", "内地", "2012", "标清", 9.3f, "4567万", "孔笙", "郭涛、梅婷、刘琳", imageRes = com.example.finly.R.drawable.zhenhuanchuan),
            VideoItem(18, "琅琊榜", "麒麟才子智计无双", null, "全54集", "电视剧", "古装", "内地", "2015", "720P", 9.4f, "8901万", "孔笙、李雪", "胡歌、刘涛、王凯", imageRes = com.example.finly.R.drawable.langyabang),
            VideoItem(19, "甄嬛传", "后宫权谋巅峰", null, "全76集", "电视剧", "古装", "内地", "2011", "标清", 9.3f, "12345万", "郑晓龙", "孙俪、陈建斌、蔡少芬", imageRes = com.example.finly.R.drawable.zhenhuanchuan),
            VideoItem(20, "步步惊心", "穿越清朝宫廷", null, "全35集", "电视剧", "古装", "内地", "2011", "标清", 8.4f, "5678万", "李国立", "刘诗诗、吴奇隆、林更新", imageRes = com.example.finly.R.drawable.a)
        ),
        "电视剧" to listOf(
            VideoItem(101, "庆余年 第三季", "权谋纷争再起", "VIP", "更新至15集", "电视剧", "古装", "内地", "2024", "4K", 9.3f, "9876万", "孙皓", "张若昀、李沁、陈道明", imageRes = com.example.finly.R.drawable.qingyuniandisanji),
            VideoItem(102, "繁花", "时代浪潮中的人生沉浮", null, "全30集", "电视剧", "爱情", "内地", "2023", "1080P", 9.0f, "6789万", "王家卫", "胡歌、马伊琍、唐嫣", imageRes = com.example.finly.R.drawable.fanhua),
            VideoItem(103, "三体", "宇宙级文明碰撞", "VIP", "全30集", "电视剧", "悬疑", "内地", "2023", "4K", 8.7f, "5678万", "杨磊", "张鲁一、于和伟、陈瑾", imageRes = com.example.finly.R.drawable.santi),
            VideoItem(104, "狂飙", "正义与邪恶的终极对决", null, "全39集", "电视剧", "犯罪", "内地", "2023", "1080P", 8.5f, "8901万", "徐纪周", "张译、张颂文、李一桐", imageRes = com.example.finly.R.drawable.kuangbiao),
            VideoItem(105, "漫长的季节", "悬疑烧脑神作", null, "全12集", "电视剧", "悬疑", "内地", "2023", "1080P", 9.4f, "4567万", "辛爽", "范伟、秦昊、陈明昊", imageRes = com.example.finly.R.drawable.kaiduan),
            VideoItem(106, "隐秘的角落", "爬山名场面来袭", null, "全12集", "电视剧", "悬疑", "内地", "2020", "1080P", 8.8f, "3456万", "辛爽", "秦昊、王景春、张颂文", imageRes = com.example.finly.R.drawable.yinmidejiaoluo),
            VideoItem(107, "沉默的真相", "十年追凶路", null, "全12集", "电视剧", "犯罪", "内地", "2020", "1080P", 9.2f, "5678万", "陈奕甫", "廖凡、白宇、谭卓", imageRes = com.example.finly.R.drawable.chenmodezhenxiang),
            VideoItem(108, "白夜追凶", "双胞胎兄弟联手破案", null, "全32集", "电视剧", "犯罪", "内地", "2017", "720P", 9.0f, "6789万", "王伟", "潘粤明、王泷正、吕晓霖", imageRes = com.example.finly.R.drawable.baiyezhuixiong),
            VideoItem(109, "无证之罪", "雪人连环杀人案", null, "全12集", "电视剧", "犯罪", "内地", "2017", "720P", 8.2f, "3456万", "吕行", "秦昊、邓家佳、姚橹", imageRes = com.example.finly.R.drawable.wuzhengzhizui),
            VideoItem(110, "开端", "时间循环拯救计划", null, "全15集", "电视剧", "悬疑", "内地", "2022", "1080P", 7.9f, "7890万", "孙墨龙", "白敬亭、赵今麦、刘奕君", imageRes = com.example.finly.R.drawable.kaiduan),
            VideoItem(111, "人世间", "五十年中国百姓生活史", null, "全58集", "电视剧", "爱情", "内地", "2022", "1080P", 8.4f, "5678万", "李路", "雷佳音、殷桃、辛柏青", imageRes = com.example.finly.R.drawable.renshijian),
            VideoItem(112, "父母爱情", "平凡夫妻的浪漫", null, "全44集", "电视剧", "爱情", "内地", "2012", "标清", 9.3f, "4567万", "孔笙", "郭涛、梅婷、刘琳", imageRes = com.example.finly.R.drawable.a),
            VideoItem(113, "琅琊榜", "麒麟才子智计无双", null, "全54集", "电视剧", "古装", "内地", "2015", "720P", 9.4f, "8901万", "孔笙、李雪", "胡歌、刘涛、王凯", imageRes = com.example.finly.R.drawable.langyabang),
            VideoItem(114, "甄嬛传", "后宫权谋巅峰", null, "全76集", "电视剧", "古装", "内地", "2011", "标清", 9.3f, "12345万", "郑晓龙", "孙俪、陈建斌、蔡少芬", imageRes = com.example.finly.R.drawable.zhenhuanchuan),
            VideoItem(115, "步步惊心", "穿越清朝宫廷", null, "全35集", "电视剧", "古装", "内地", "2011", "标清", 8.4f, "5678万", "李国立", "刘诗诗、吴奇隆、林更新", imageRes = com.example.finly.R.drawable.a),
            VideoItem(116, "延禧攻略", "宫女逆袭传奇", null, "全70集", "电视剧", "古装", "内地", "2018", "1080P", 7.8f, "6789万", "惠楷栋", "吴谨言、聂远、秦岚", imageRes = com.example.finly.R.drawable.a),
            VideoItem(117, "如懿传", "深宫女子的悲歌", null, "全87集", "电视剧", "古装", "内地", "2018", "1080P", 7.5f, "5678万", "汪俊", "周迅、霍建华、张钧甯", imageRes = com.example.finly.R.drawable.ruyichuan),
            VideoItem(118, "锦衣之下", "锦衣卫与女捕快", null, "全55集", "电视剧", "古装", "内地", "2019", "1080P", 7.6f, "4567万", "尹涛", "任嘉伦、谭松韵、韩栋", imageRes = com.example.finly.R.drawable.jinyizhixia),
            VideoItem(119, "琉璃", "十生十世虐恋", null, "全59集", "电视剧", "古装", "内地", "2020", "1080P", 7.4f, "3456万", "尹涛", "成毅、袁冰妍、刘学义", imageRes = com.example.finly.R.drawable.a),
            VideoItem(120, "沉香如屑", "仙侠爱情故事", null, "全59集", "电视剧", "古装", "内地", "2022", "1080P", 7.2f, "5678万", "郭虎", "杨紫、成毅、张睿", imageRes = com.example.finly.R.drawable.chenxiangruxie)
        ),
        "电影" to listOf(
            VideoItem(201, "流浪地球2", "太阳危机前夕", "VIP", "HD", "电影", "动作", "内地", "2023", "1080P", 8.3f, "5678万", "郭帆", "吴京、刘德华、李雪健", imageRes = com.example.finly.R.drawable.liulangdiqiu2),
            VideoItem(202, "满江红", "南宋悬疑大案", null, "HD", "电影", "悬疑", "内地", "2023", "1080P", 7.0f, "4567万", "张艺谋", "沈腾、易烊千玺、张译", imageRes = com.example.finly.R.drawable.manjianghong),
            VideoItem(203, "长津湖", "抗美援朝史诗", null, "HD", "电影", "动作", "内地", "2021", "1080P", 7.4f, "8901万", "陈凯歌、徐克、林超贤", "吴京、易烊千玺、段奕宏", imageRes = com.example.finly.R.drawable.zhangjinhu),
            VideoItem(204, "战狼2", "热血爱国巨制", null, "HD", "电影", "动作", "内地", "2017", "1080P", 7.1f, "12345万", "吴京", "吴京、卢靖姗、吴刚", imageRes = com.example.finly.R.drawable.zhanlang2),
            VideoItem(205, "红海行动", "特种兵反恐救援", null, "HD", "电影", "动作", "内地", "2018", "1080P", 8.2f, "6789万", "林超贤", "张译、黄景瑜、海清", imageRes = com.example.finly.R.drawable.a),
            VideoItem(206, "哪吒之魔童降世", "国漫崛起之作", null, "HD", "电影", "喜剧", "内地", "2019", "1080P", 8.4f, "8901万", "饺子", "吕艳婷、囧森瑟夫、陈浩", imageRes = com.example.finly.R.drawable.nezhazhimotongjiangshi),
            VideoItem(207, "姜子牙", "封神宇宙新篇章", null, "HD", "电影", "古装", "内地", "2020", "1080P", 6.6f, "4567万", "程腾、李炜", "郑希、杨凝、图特哈蒙", imageRes = com.example.finly.R.drawable.jiangziya),
            VideoItem(208, "白蛇缘起", "千年之恋", null, "HD", "电影", "爱情", "内地", "2019", "1080P", 7.8f, "3456万", "黄家康、赵霁", "张喆、杨天翔、唐小喜", imageRes = com.example.finly.R.drawable.baisheyuanqi),
            VideoItem(209, "大圣归来", "英雄归来", null, "HD", "电影", "动作", "内地", "2015", "1080P", 8.3f, "5678万", "田晓鹏", "张磊、林子杰、吴文伦", imageRes = com.example.finly.R.drawable.dashengguilai),
            VideoItem(210, "熊出没·伴我熊芯", "亲子动画", null, "HD", "电影", "喜剧", "内地", "2023", "1080P", 7.5f, "3456万", "林永长、邵和麒", "张伟、张秉君、谭笑", imageRes = com.example.finly.R.drawable.a),
            VideoItem(211, "独行月球", "沈腾科幻喜剧", null, "HD", "电影", "喜剧", "内地", "2022", "1080P", 6.7f, "4567万", "张吃鱼", "沈腾、马丽、常远", imageRes = com.example.finly.R.drawable.duxingyueqiu),
            VideoItem(212, "你好，李焕英", "母女情深", null, "HD", "电影", "喜剧", "内地", "2021", "1080P", 7.7f, "8901万", "贾玲", "贾玲、张小斐、沈腾", imageRes = com.example.finly.R.drawable.a),
            VideoItem(213, "唐人街探案3", "东京探案", null, "HD", "电影", "悬疑", "内地", "2021", "1080P", 5.3f, "6789万", "陈思诚", "王宝强、刘昊然、妻夫木聪", imageRes = com.example.finly.R.drawable.tangrenjietanan3),
            VideoItem(214, "飞驰人生2", "赛车梦想", null, "HD", "电影", "喜剧", "内地", "2024", "1080P", 7.8f, "5678万", "韩寒", "沈腾、范丞丞、尹正", imageRes = com.example.finly.R.drawable.a),
            VideoItem(215, "消失的她", "悬疑反转", "VIP", "HD", "电影", "悬疑", "内地", "2023", "1080P", 6.4f, "7890万", "崔睿、刘翔", "朱一龙、倪妮、文咏珊", imageRes = com.example.finly.R.drawable.xiaoshideta),
            VideoItem(216, "孤注一掷", "反诈警示", null, "HD", "电影", "犯罪", "内地", "2023", "1080P", 6.9f, "6789万", "申奥", "张艺兴、金晨、王传君", imageRes = com.example.finly.R.drawable.guzhuyizhi),
            VideoItem(217, "八角笼中", "底层逆袭", null, "HD", "电影", "动作", "内地", "2023", "1080P", 7.5f, "5678万", "王宝强", "王宝强、陈永胜、史彭元", imageRes = com.example.finly.R.drawable.bajiaolongzhong),
            VideoItem(218, "封神第一部", "神话史诗", null, "HD", "电影", "古装", "内地", "2023", "1080P", 7.8f, "6789万", "乌尔善", "费翔、李雪健、黄渤", imageRes = com.example.finly.R.drawable.fengshendiyibu),
            VideoItem(219, "三大队", "警察追凶", null, "HD", "电影", "犯罪", "内地", "2023", "1080P", 7.8f, "4567万", "戴墨", "张译、李晨、魏晨", imageRes = com.example.finly.R.drawable.sandadui),
            VideoItem(220, "热辣滚烫", "贾玲转型", null, "HD", "电影", "喜剧", "内地", "2024", "1080P", 7.6f, "5678万", "贾玲", "贾玲、雷佳音、张小斐", imageRes = com.example.finly.R.drawable.relaguntang)
        ),
        "动漫" to listOf(
            VideoItem(301, "斗破苍穹 年番", "萧炎重返加玛帝国", "限免中", "更新至108集", "动漫", "动作", "内地", "2023", "1080P", 8.8f, "7890万", "赵丙乐", "不一、叶知秋、瀚墨", imageRes = com.example.finly.R.drawable.a),
            VideoItem(302, "剑来 第二季", "挥剑论道", "限免中", "全27集", "动漫", "动作", "内地", "2024", "1080P", 9.2f, "5678万", "王昕", "陈张太康、苏尚卿、季冠霖", imageRes = com.example.finly.R.drawable.a),
            VideoItem(303, "完美世界", "石昊征战", null, "更新至132集", "动漫", "动作", "内地", "2023", "1080P", 8.5f, "4567万", "汪成果", "锦鲤、贺文潇", imageRes = com.example.finly.R.drawable.wanmeishijie),
            VideoItem(304, "遮天", "叶凡崛起", null, "更新至52集", "动漫", "动作", "内地", "2023", "1080P", 8.2f, "3456万", "赵侠", "徐翔、马程", imageRes = com.example.finly.R.drawable.zhetian),
            VideoItem(305, "凡人修仙传", "韩立修仙路", null, "更新至86集", "动漫", "古装", "内地", "2023", "1080P", 9.0f, "6789万", "王裕仁", "钱文青、杨天翔、乔诗语", imageRes = com.example.finly.R.drawable.a),
            VideoItem(306, "魔道祖师", "魏无羡归来", null, "全35集", "动漫", "古装", "内地", "2021", "1080P", 8.9f, "5678万", "熊可", "张杰、边江、郭浩然", imageRes = com.example.finly.R.drawable.a),
            VideoItem(307, "天官赐福", "花城谢怜", null, "全12集", "动漫", "古装", "内地", "2020", "1080P", 8.7f, "4567万", "李豪凌", "姜广涛、马正阳、赵路", imageRes = com.example.finly.R.drawable.tianguancifu),
            VideoItem(308, "时光代理人", "穿越时空", null, "全11集", "动漫", "悬疑", "内地", "2021", "1080P", 8.8f, "3456万", "李豪凌", "苏尚卿、杨天翔、李兰陵", imageRes = com.example.finly.R.drawable.shiguangdailiren),
            VideoItem(309, "雾山五行", "国风巅峰", null, "全3集", "动漫", "动作", "内地", "2020", "1080P", 8.9f, "2345万", "林魂", "郭盛、郝祥海、叶知秋", imageRes = com.example.finly.R.drawable.wushanwuxing),
            VideoItem(310, "中国奇谭", "传统美学", null, "全8集", "动漫", "古装", "内地", "2023", "1080P", 9.1f, "4567万", "陈廖宇", "多位配音演员", imageRes = com.example.finly.R.drawable.zhongguoqitan),
            VideoItem(311, "一人之下", "异人世界", null, "全4季", "动漫", "动作", "内地", "2022", "1080P", 8.6f, "5678万", "王昕", "曹云图、小连杀、宝木中阳", imageRes = com.example.finly.R.drawable.yirenzhixia),
            VideoItem(312, "狐妖小红娘", "转世续缘", null, "更新至146集", "动漫", "爱情", "内地", "2023", "1080P", 8.4f, "6789万", "王昕", "杨天翔、刘校妤、张杰", imageRes = com.example.finly.R.drawable.a),
            VideoItem(313, "画江湖之不良人", "唐末乱世", null, "全6季", "动漫", "动作", "内地", "2023", "1080P", 8.7f, "4567万", "刘阔", "边江、阎萌萌、赵毅", imageRes = com.example.finly.R.drawable.a),
            VideoItem(314, "秦时明月", "先秦武侠", null, "全7季", "动漫", "古装", "内地", "2020", "720P", 8.5f, "5678万", "沈乐平", "冯骏骅、沈磊、吴磊", imageRes = com.example.finly.R.drawable.a),
            VideoItem(315, "天行九歌", "战国权谋", null, "全90集", "动漫", "古装", "内地", "2019", "1080P", 8.3f, "3456万", "金蕾", "赵路、吴磊、黄莺", imageRes = com.example.finly.R.drawable.tianxingjiuge),
            VideoItem(316, "武庚纪", "反抗神权", null, "更新至4季", "动漫", "动作", "内地", "2023", "1080P", 8.1f, "2345万", "沈乐平", "梁达伟、陶典、黄莺", imageRes = com.example.finly.R.drawable.wugengji),
            VideoItem(317, "吞噬星空", "罗峰成长", null, "更新至3季", "动漫", "动作", "内地", "2023", "1080P", 8.0f, "3456万", "沈乐平", "赵乾景、张若瑜、苏尚卿", imageRes = com.example.finly.R.drawable.tunshixingkong),
            VideoItem(318, "星辰变", "秦羽修仙", null, "更新至5季", "动漫", "古装", "内地", "2023", "1080P", 8.2f, "4567万", "汪成果", "杨鸥、沈达威、夏磊", imageRes = com.example.finly.R.drawable.xingchenbian),
            VideoItem(319, "雪鹰领主", "东伯雪鹰", null, "更新至3季", "动漫", "动作", "内地", "2022", "1080P", 7.9f, "2345万", "刘校妤", "郝祥海、杨凝、藤新", imageRes = com.example.finly.R.drawable.xueyinglingzhu),
            VideoItem(320, "元龙", "特种兵穿越", null, "全3季", "动漫", "动作", "内地", "2022", "1080P", 7.8f, "3456万", "郭勇", "凌飞、唐小喜、宝木中阳", imageRes = com.example.finly.R.drawable.yuanlong)
        ),
        "综艺" to listOf(
            VideoItem(401, "半熟恋人5", "刺激！情敌同看夺爱", null, "更新至06-22期", "综艺", "爱情", "内地", "2024", "1080P", 7.5f, "2345万", "李维嘉", "谢楠、杜海涛、陈小纭", imageRes = com.example.finly.R.drawable.a),
            VideoItem(402, "奔跑吧 第9季", "兄弟团欢乐回归", null, "更新至第12期", "综艺", "喜剧", "内地", "2024", "1080P", 7.2f, "3456万", "姚译添", "李晨、杨颖、郑恺", imageRes = com.example.finly.R.drawable.a),
            VideoItem(403, "极限挑战 第9季", "极限任务挑战", null, "更新至第10期", "综艺", "喜剧", "内地", "2023", "1080P", 7.0f, "2345万", "施嘉宁", "黄晓明、黄景瑜、贾乃亮", imageRes = com.example.finly.R.drawable.a),
            VideoItem(404, "向往的生活 第8季", "田园慢生活", null, "更新至第8期", "综艺", "喜剧", "内地", "2024", "1080P", 7.8f, "3456万", "王征宇", "何炅、黄磊、张艺兴", imageRes = com.example.finly.R.drawable.a),
            VideoItem(405, "乘风破浪 第5季", "姐姐们的舞台", null, "全12期", "综艺", "爱情", "内地", "2024", "1080P", 7.6f, "4567万", "吴梦知", "那英、宁静、王心凌", imageRes = com.example.finly.R.drawable.a),
            VideoItem(406, "披荆斩棘 第4季", "哥哥们的挑战", null, "全12期", "综艺", "动作", "内地", "2023", "1080P", 7.4f, "3456万", "吴梦知", "林志颖、胡彦斌、陆毅", imageRes = com.example.finly.R.drawable.a),
            VideoItem(407, "创造营2024", "选秀新势力", null, "全10期", "综艺", "爱情", "内地", "2024", "1080P", 6.8f, "2345万", "孙莉", "黄子韬、鹿晗、宋茜", imageRes = com.example.finly.R.drawable.a),
            VideoItem(408, "中国好声音2024", "音乐梦想", null, "更新至第6期", "综艺", "爱情", "内地", "2024", "1080P", 6.5f, "2345万", "金磊", "周杰伦、李健、谢霆锋", imageRes = com.example.finly.R.drawable.zhongguohaoshengyin2024),
            VideoItem(409, "王牌对王牌 第9季", "欢乐游戏", null, "全12期", "综艺", "喜剧", "内地", "2024", "1080P", 7.3f, "3456万", "吴彤", "沈腾、贾玲、华晨宇", imageRes = com.example.finly.R.drawable.a),
            VideoItem(410, "快乐大本营", "经典综艺", null, "更新中", "综艺", "喜剧", "内地", "2022", "1080P", 7.1f, "4567万", "刘伟", "何炅、谢娜、李维嘉", imageRes = com.example.finly.R.drawable.kuailedabenying),
            VideoItem(411, "天天向上", "文化科普", null, "更新中", "综艺", "喜剧", "内地", "2023", "1080P", 7.0f, "2345万", "谭曼", "汪涵、大张伟、王一博", imageRes = com.example.finly.R.drawable.tiantianxiangshang),
            VideoItem(412, "爸爸去哪儿", "萌娃萌爸", null, "全6季", "综艺", "喜剧", "内地", "2019", "720P", 7.8f, "5678万", "谢涤葵", "林志颖、王岳伦、田亮", imageRes = com.example.finly.R.drawable.a),
            VideoItem(413, "妈妈是超人", "育儿日常", null, "全4季", "综艺", "喜剧", "内地", "2018", "720P", 7.2f, "2345万", "刘蕾", "霍思燕、黄圣依、贾静雯", imageRes = com.example.finly.R.drawable.mamashichaoren),
            VideoItem(414, "放开我北鼻", "萌娃综艺", null, "全3季", "综艺", "喜剧", "内地", "2018", "720P", 7.0f, "2345万", "李文妤", "易烊千玺、林更新、于小彤", imageRes = com.example.finly.R.drawable.fangkaiwobeibi),
            VideoItem(415, "亲爱的客栈", "经营体验", null, "全4季", "综艺", "爱情", "内地", "2019", "1080P", 6.9f, "2345万", "陈歆宇", "刘涛、王珂、张翰", imageRes = com.example.finly.R.drawable.qinaidekezhan),
            VideoItem(416, "中餐厅", "美食经营", null, "全7季", "综艺", "喜剧", "内地", "2023", "1080P", 7.1f, "3456万", "王恬", "黄晓明、赵丽颖、杨紫", imageRes = com.example.finly.R.drawable.zhongcanting),
            VideoItem(417, "青春环游记", "青春旅行", null, "全5季", "综艺", "喜剧", "内地", "2023", "1080P", 7.0f, "2345万", "李佳临", "贾玲、范丞丞、杨迪", imageRes = com.example.finly.R.drawable.qingchunhuanyouji),
            VideoItem(418, "花儿与少年", "姐弟旅行", null, "全6季", "综艺", "爱情", "内地", "2023", "1080P", 7.3f, "3456万", "吴梦知", "秦海璐、秦岚、赵昭仪", imageRes = com.example.finly.R.drawable.a),
            VideoItem(419, "旅途的花样", "明星旅行", null, "全3季", "综艺", "爱情", "内地", "2017", "720P", 6.8f, "2345万", "李文妤", "林志玲、华晨宇、沈腾", imageRes = com.example.finly.R.drawable.lvtudehuayang),
            VideoItem(420, "花样姐姐", "姐姐旅行", null, "全2季", "综艺", "爱情", "内地", "2016", "标清", 6.9f, "2345万", "李文妤", "王琳、林志玲、宋丹丹", imageRes = com.example.finly.R.drawable.a)
        ),
        "纪录片" to listOf(
            VideoItem(501, "地球脉动 第3季", "自然奇观", "VIP", "全6集", "纪录片", "动作", "英国", "2023", "4K", 9.5f, "3456万", "BBC自然历史部", "大卫·爱登堡（旁白）", imageRes = com.example.finly.R.drawable.a),
            VideoItem(502, "蓝色星球 第2季", "海洋世界", "VIP", "全7集", "纪录片", "动作", "英国", "2017", "1080P", 9.4f, "4567万", "詹姆斯·霍尼伯内", "大卫·爱登堡（旁白）", imageRes = com.example.finly.R.drawable.a),
            VideoItem(503, "人类星球", "人类生存", null, "全8集", "纪录片", "动作", "英国", "2011", "720P", 9.3f, "2345万", "汤姆·休-琼斯", "约翰·赫特（旁白）", imageRes = com.example.finly.R.drawable.renleixingqiu),
            VideoItem(504, "生命", "生命奇迹", null, "全10集", "纪录片", "动作", "英国", "2009", "720P", 9.2f, "3456万", "玛莎·霍尔姆斯", "大卫·爱登堡（旁白）", imageRes = com.example.finly.R.drawable.shengming),
            VideoItem(505, "行星", "宇宙探索", null, "全5集", "纪录片", "悬疑", "英国", "2019", "1080P", 9.0f, "2345万", "斯蒂芬·库特", "布莱恩·考克斯（讲解）", imageRes = com.example.finly.R.drawable.xingxing),
            VideoItem(506, "我们的星球", "自然之美", "VIP", "全8集", "纪录片", "动作", "美国", "2019", "4K", 9.2f, "3456万", "阿拉斯泰尔·福瑟吉尔", "大卫·爱登堡（旁白）", imageRes = com.example.finly.R.drawable.womendexingqiu),
            VideoItem(507, "王朝", "动物家族", null, "全4集", "纪录片", "动作", "英国", "2018", "1080P", 9.1f, "2345万", "斯蒂芬·莫斯", "大卫·爱登堡（旁白）", imageRes = com.example.finly.R.drawable.wangchao),
            VideoItem(508, "冰冻星球", "极地世界", null, "全7集", "纪录片", "动作", "英国", "2011", "720P", 9.0f, "2345万", "阿拉斯泰尔·福瑟吉尔", "大卫·爱登堡（旁白）", imageRes = com.example.finly.R.drawable.bingdongxingqiu),
            VideoItem(509, "微观世界", "小生命大冒险", null, "全6集", "纪录片", "动作", "法国", "2018", "1080P", 8.8f, "1234万", "克劳德·纽利迪萨尼", "自然解说", imageRes = com.example.finly.R.drawable.weiguanshijie),
            VideoItem(510, "地球的夜晚", "夜间世界", null, "全6集", "纪录片", "悬疑", "英国", "2020", "1080P", 8.7f, "2345万", "BBC自然历史部", "自然解说", imageRes = com.example.finly.R.drawable.diqiudeyewan),
            VideoItem(511, "野性中国", "中国自然", null, "全6集", "纪录片", "动作", "内地", "2021", "1080P", 8.8f, "3456万", "CCTV纪录频道", "自然解说", imageRes = com.example.finly.R.drawable.yexingzhongguo),
            VideoItem(512, "美丽中国", "锦绣山河", null, "全6集", "纪录片", "动作", "内地", "2011", "标清", 8.9f, "2345万", "BBC/CCTV合拍", "自然解说", imageRes = com.example.finly.R.drawable.meilizhongguo),
            VideoItem(513, "舌尖上的中国", "中华美食", null, "全3季", "纪录片", "喜剧", "内地", "2012", "标清", 9.0f, "5678万", "陈晓卿", "李立宏（旁白）", imageRes = com.example.finly.R.drawable.shejianshangdezhongguo),
            VideoItem(514, "风味人间", "全球美食", null, "全4季", "纪录片", "喜剧", "内地", "2023", "1080P", 9.1f, "4567万", "陈晓卿", "李立宏（旁白）", imageRes = com.example.finly.R.drawable.fengweirenjian),
            VideoItem(515, "早餐中国", "各地早餐", null, "全5季", "纪录片", "喜剧", "内地", "2023", "1080P", 8.5f, "2345万", "王圣志", "沈涛（旁白）", imageRes = com.example.finly.R.drawable.zaocanzhongguo),
            VideoItem(516, "宵夜江湖", "夜市美食", null, "全2季", "纪录片", "喜剧", "内地", "2022", "1080P", 8.3f, "1234万", "杜兴", "苏扬（旁白）", imageRes = com.example.finly.R.drawable.xiaoyejianghu),
            VideoItem(517, "人生果实", "田园生活", null, "全1集", "纪录片", "爱情", "日本", "2017", "1080P", 9.5f, "2345万", "伏原健之", "树木希林（旁白）", imageRes = com.example.finly.R.drawable.renshengguoshi),
            VideoItem(518, "四个春天", "家庭温情", null, "全1集", "纪录片", "爱情", "内地", "2019", "1080P", 8.8f, "1234万", "陆庆屹", "陆庆屹及其家人", imageRes = com.example.finly.R.drawable.sigechuntian),
            VideoItem(519, "人间世", "医疗纪实", null, "全2季", "纪录片", "犯罪", "内地", "2016", "720P", 9.6f, "3456万", "周全", "真实医患纪录", imageRes = com.example.finly.R.drawable.renjianshi),
            VideoItem(520, "急诊室故事", "急诊实录", null, "全2季", "纪录片", "犯罪", "内地", "2014", "标清", 9.3f, "2345万", "郭娜", "真实医患纪录", imageRes = com.example.finly.R.drawable.jizhenshigushi)
        ),
        "体育" to listOf(
            VideoItem(601, "NBA常规赛", "精彩赛事", "VIP", "直播中", "体育", "动作", "美国", "2024", "1080P", 8.5f, "3456万", "NBA官方制作", "勒布朗·詹姆斯、库里、杜兰特", imageRes = com.example.finly.R.drawable.nbachangguisai),
            VideoItem(602, "CBA联赛", "中国篮球", null, "第25轮", "体育", "动作", "内地", "2024", "1080P", 7.5f, "2345万", "CBA官方制作", "易建联、郭艾伦、周琦", imageRes = com.example.finly.R.drawable.cbaliansai),
            VideoItem(603, "英超联赛", "足球盛宴", "VIP", "第28轮", "体育", "动作", "英国", "2024", "1080P", 8.8f, "4567万", "英超官方制作", "哈兰德、萨拉赫、德布劳内", imageRes = com.example.finly.R.drawable.a),
            VideoItem(604, "欧冠联赛", "欧洲之巅", "VIP", "淘汰赛", "体育", "动作", "欧洲", "2024", "1080P", 9.0f, "5678万", "欧足联官方制作", "姆巴佩、贝林厄姆、哈兰德", imageRes = com.example.finly.R.drawable.a),
            VideoItem(605, "西甲联赛", "西班牙足球", "VIP", "第26轮", "体育", "动作", "西班牙", "2024", "1080P", 8.5f, "3456万", "西甲官方制作", "贝林厄姆、莱万多夫斯基、格列兹曼", imageRes = com.example.finly.R.drawable.a),
            VideoItem(606, "德甲联赛", "德国足球", "VIP", "第25轮", "体育", "动作", "德国", "2024", "1080P", 8.2f, "2345万", "德甲官方制作", "凯恩、维尔茨、穆西亚拉", imageRes = com.example.finly.R.drawable.a),
            VideoItem(607, "意甲联赛", "意大利足球", "VIP", "第27轮", "体育", "动作", "意大利", "2024", "1080P", 8.0f, "2345万", "意甲官方制作", "劳塔罗、奥斯梅恩、莱奥", imageRes = com.example.finly.R.drawable.a),
            VideoItem(608, "法甲联赛", "法国足球", "VIP", "第26轮", "体育", "动作", "法国", "2024", "1080P", 7.8f, "2345万", "法甲官方制作", "姆巴佩、登贝莱、拉卡泽特", imageRes = com.example.finly.R.drawable.a),
            VideoItem(609, "中超联赛", "中国足球", null, "第10轮", "体育", "动作", "内地", "2024", "1080P", 6.5f, "1234万", "中超官方制作", "武磊、奥斯卡、费莱尼", imageRes = com.example.finly.R.drawable.a),
            VideoItem(610, "网球大满贯", "四大满贯", "VIP", "直播", "体育", "动作", "国际", "2024", "1080P", 8.3f, "2345万", "ATP/WTA官方", "德约科维奇、辛纳、斯瓦泰克", imageRes = com.example.finly.R.drawable.a),
            VideoItem(611, "羽毛球世锦赛", "羽球巅峰", null, "决赛", "体育", "动作", "国际", "2023", "1080P", 8.0f, "1234万", "BWF世界羽联", "安赛龙、陈雨菲、雅思组合", imageRes = com.example.finly.R.drawable.a),
            VideoItem(612, "乒乓球世锦赛", "国球荣耀", null, "直播", "体育", "动作", "国际", "2023", "1080P", 8.5f, "2345万", "ITTF国际乒联", "樊振东、孙颖莎、马龙", imageRes = com.example.finly.R.drawable.a),
            VideoItem(613, "游泳世锦赛", "水中竞速", null, "第5日", "体育", "动作", "国际", "2023", "1080P", 7.8f, "1234万", "FINA国际泳联", "覃海洋、张雨霏、潘展乐", imageRes = com.example.finly.R.drawable.a),
            VideoItem(614, "田径世锦赛", "速度与激情", null, "第3日", "体育", "动作", "国际", "2023", "1080P", 7.9f, "1234万", "世界田联官方", "莱尔斯、杜普兰蒂斯、冯彬", imageRes = com.example.finly.R.drawable.a),
            VideoItem(615, "体操世锦赛", "优雅力量", null, "第4日", "体育", "动作", "国际", "2023", "1080P", 7.7f, "1234万", "FIG国际体联", "桥本大辉、拜尔斯、邹敬园", imageRes = com.example.finly.R.drawable.a),
            VideoItem(616, "排球世锦赛", "攻防大战", null, "小组赛", "体育", "动作", "国际", "2022", "1080P", 7.8f, "1234万", "FIVB国际排联", "朱婷、埃格努、博斯科维奇", imageRes = com.example.finly.R.drawable.a),
            VideoItem(617, "篮球世界杯", "全球盛宴", null, "淘汰赛", "体育", "动作", "国际", "2023", "1080P", 8.2f, "2345万", "FIBA国际篮联", "施罗德、东契奇、亚历山大", imageRes = com.example.finly.R.drawable.a),
            VideoItem(618, "足球世界杯", "四年一度", null, "回顾", "体育", "动作", "国际", "2022", "1080P", 9.2f, "8901万", "FIFA国际足联", "梅西、姆巴佩、C罗", imageRes = com.example.finly.R.drawable.a),
            VideoItem(619, "奥运会", "全球盛会", null, "回顾", "体育", "动作", "国际", "2021", "1080P", 8.8f, "6789万", "IOC国际奥委会", "全球顶尖运动员", imageRes = com.example.finly.R.drawable.a),
            VideoItem(620, "亚运会", "亚洲荣耀", null, "杭州2023", "体育", "动作", "内地", "2023", "1080P", 8.0f, "3456万", "亚奥理事会", "中国代表团领衔", imageRes = com.example.finly.R.drawable.a)
        )
    )

    fun findVideoById(id: Int): VideoItem? {
        videoData.values.forEach { videos ->
            val video = videos.find { it.id == id }
            if (video != null) return video
        }
        return null
    }

    private val favoritedVideoIds = mutableSetOf<Int>()
    private val reservedVideoIds = mutableSetOf<Int>()
    private val downloadedVideos = mutableListOf<VideoItem>()
    private val zhouBianVideoIds = mutableSetOf<Int>()

    fun isVideoFavorited(id: Int): Boolean {
        return favoritedVideoIds.contains(id)
    }

    fun toggleFavorite(id: Int) {
        if (favoritedVideoIds.contains(id)) {
            favoritedVideoIds.remove(id)
        } else {
            favoritedVideoIds.add(id)
        }
    }

    fun getFavoritedVideos(): List<VideoItem> {
        return videoData.values.flatten().filter { favoritedVideoIds.contains(it.id) }
    }

    fun isVideoReserved(id: Int): Boolean {
        return reservedVideoIds.contains(id)
    }

    fun toggleReserve(id: Int) {
        if (reservedVideoIds.contains(id)) {
            reservedVideoIds.remove(id)
        } else {
            reservedVideoIds.add(id)
        }
    }

    fun getReservedVideos(): List<VideoItem> {
        return videoData.values.flatten().filter { reservedVideoIds.contains(it.id) }
    }

    fun isVideoZhouBian(id: Int): Boolean {
        return zhouBianVideoIds.contains(id)
    }

    fun toggleZhouBian(id: Int) {
        if (zhouBianVideoIds.contains(id)) {
            zhouBianVideoIds.remove(id)
        } else {
            zhouBianVideoIds.add(id)
        }
    }

    fun getZhouBianVideos(): List<VideoItem> {
        return videoData.values.flatten().filter { zhouBianVideoIds.contains(it.id) }
    }

    fun addDownload(video: VideoItem?) {
        video?.let {
            if (!downloadedVideos.any { v -> v.id == video.id }) {
                downloadedVideos.add(video)
            }
        }
    }

    fun getDownloadedVideos(): List<VideoItem> {
        return downloadedVideos.toList()
    }
}

# Finly - 影视娱乐应用

一款基于 Jetpack Compose 构建的现代化影视娱乐应用，提供视频浏览、AI 智能分析、搜索、收藏等功能。

## ✨ 功能特性

- **📺 视频浏览**：首页轮播图、分类导航、双列网格展示
- **🤖 AI 电影分析**：基于阿里云通义千问大模型，智能分析影片并生成专业报告
- **🔍 搜索功能**：关键词搜索、搜索历史、热门搜索推荐
- **🎬 视频详情**：播放区域、视频信息、评论区、相关推荐
- **👤 用户系统**：登录注册、个人中心、收藏、预约/加追、下载、周边
- **🎯 多维度筛选**：类型、题材、地区、年份、画质、排序组合筛选
- **📱 统一设计**：深蓝色渐变背景 + Material 3 组件，视觉风格统一

## 🛠️ 技术栈

- **UI 框架**: Jetpack Compose + Material 3
- **网络请求**: OkHttp + Gson
- **图片加载**: Coil (coil-compose)
- **导航管理**: Navigation Compose
- **异步处理**: Kotlin Coroutines
- **本地存储**: SharedPreferences + Gson
- **AI 服务**: 阿里云通义千问 API

## 📁 项目结构

```
app/src/main/java/com/example/finly/
├── MainActivity.kt                    # 应用入口
├── data/                              # 数据层
│   ├── MockData.kt                    # Mock 视频数据
│   ├── UserManager.kt                 # 用户管理（持久化）
│   ├── SearchHistoryStore.kt          # 搜索历史管理
│   └── api/                           # 网络层
│       ├── ApiManager.kt              # API 管理器
│       └── QwenApiService.kt          # 通义千问 API 封装
└── ui/                                # 界面层
    ├── components/                     # 可复用组件
    │   ├── BottomNavigationBar.kt     # 底部导航栏
    │   ├── CarouselBanner.kt          # 轮播图
    │   ├── CategoryNavBar.kt          # 分类导航
    │   ├── FilterBottomSheet.kt       # 筛选弹窗
    │   ├── SearchBar.kt               # 搜索栏
    │   └── VideoGrid.kt               # 视频网格
    ├── navigation/                     # 导航配置
    │   ├── Screen.kt                  # 页面路由定义
    │   └── BottomNavGraph.kt          # 导航图
    ├── screens/                        # 页面
    │   ├── HomeScreen.kt              # 首页
    │   ├── MovieAnalysisScreen.kt     # AI 电影分析页
    │   ├── MoviesScreen.kt            # 好片页
    │   ├── SearchScreen.kt            # 搜索页
    │   ├── VideoDetailScreen.kt       # 视频详情页
    │   ├── ProfileScreen.kt           # 个人中心
    │   ├── AuthScreen.kt              # 登录注册页
    │   ├── FavoriteScreen.kt          # 收藏页
    │   ├── ReserveScreen.kt           # 预约/加追页
    │   ├── DownloadScreen.kt          # 下载页
    │   └── ZhouBianScreen.kt          # 周边页
    └── theme/                         # 主题配置
        ├── Color.kt                   # 颜色定义
        ├── Theme.kt                   # 主题入口
        └── Type.kt                    # 字体样式
```

## 🚀 快速开始

### 环境要求

- Android Studio Hedgehog (2023.1.1) 或更高版本
- Gradle 9.3.1
- Android SDK API 24+ (最低支持) / API 36 (编译版本)

### 运行步骤

1. **克隆项目**（如果使用 Git）：
   ```bash
   git clone <repository-url>
   cd Finly
   ```

2. **配置 API Key**（重要）：
   - 打开 [ApiManager.kt](file:///e:/anstdio/Finly/app/src/main/java/com/example/finly/data/api/ApiManager.kt)
   - 将 `API_KEY` 替换为你的阿里云通义千问 API Key
   - 申请地址：[阿里云 DashScope](https://dashscope.console.aliyun.com/)

3. **打开项目**：
   - 使用 Android Studio 打开项目目录
   - 等待 Gradle 同步完成

4. **运行应用**：
   - 连接 Android 模拟器或真机
   - 点击 Run 按钮（Shift + F10）

### 测试账号

- 用户名：`user1` / `user2`
- 密码：`123456`

也可以点击注册按钮创建新账号。

## 📱 页面展示

### 首页
![首页](screenshots/home.png)
- 搜索栏、分类导航、轮播图、视频双列网格

### AI 电影分析
![电影分析](screenshots/movie-analysis.png)
- 输入关键词，AI 生成专业影片分析报告

### 搜索页
![搜索页](screenshots/search.png)
- 搜索历史、热门搜索、搜索结果

### 视频详情
![视频详情](screenshots/video-detail.png)
- 播放区域、视频信息、评论、相关推荐

### 个人中心
![个人中心](screenshots/profile.png)
- 用户信息、功能入口、观看历史

> 截图请运行应用后自行截取，保存到 `screenshots/` 目录

## 🔑 核心功能说明

### AI 电影分析
应用集成阿里云通义千问大模型，用户输入电影名称或关键词后，AI 会生成包含以下内容的专业分析报告：
- 影片简介
- 导演和主演信息
- 上映时间
- 评分（注明评分来源）
- 网友评论（正面+负面）
- 推荐等级和理由

网络不可用时自动降级到本地数据分析，保证用户体验。

### 多维度筛选
支持按以下维度组合筛选视频：
- 类型：电视剧、电影、动漫、综艺、纪录片、体育
- 题材：爱情、喜剧、古装、悬疑、犯罪、动作
- 地区：内地、中国香港、中国台湾、美国、韩国、日本、英国
- 年份：2024、2023、2022、2021、2020、2000-2009
- 画质：4K、1080P、720P、标清
- 排序：最热、最新、评分最高、播放最多

## 📝 License

MIT License

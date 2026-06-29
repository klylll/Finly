package com.example.finly.ui.navigation

import androidx.annotation.DrawableRes
import com.example.finly.R

sealed class Screen(
    val route: String,
    val title: String,
    @DrawableRes val icon: Int
) {
    object Home : Screen("home", "首页", R.drawable.ic_home)
    object MovieAnalysis : Screen("movieAnalysis", "电影分析", R.drawable.ic_star)
    object Movies : Screen("movies", "好片", R.drawable.ic_movie)
    object Profile : Screen("profile", "个人中心", R.drawable.ic_person)
    object Search : Screen("search", "搜索", R.drawable.ic_search)
    object VideoDetail : Screen("videoDetail/{videoId}", "视频详情", R.drawable.ic_play) {
        fun createRoute(videoId: Int) = "videoDetail/$videoId"
    }
    object Reserve : Screen("reserve", "我的预约/加追", R.drawable.ic_reserve)
    object Download : Screen("download", "我的下载", R.drawable.ic_download)
    object Favorite : Screen("favorite", "我的收藏", R.drawable.ic_favorite)
    object ZhouBian : Screen("zhoubian", "我的周边", R.drawable.ic_zhoubian)
    object Login : Screen("login", "登录", R.drawable.ic_person)
}

val bottomNavItems = listOf(
    Screen.Home,
    Screen.MovieAnalysis,
    Screen.Movies,
    Screen.Profile
)

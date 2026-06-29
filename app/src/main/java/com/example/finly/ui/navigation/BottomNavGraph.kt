package com.example.finly.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.finly.data.MockData
import com.example.finly.ui.screens.AuthScreen
import com.example.finly.ui.screens.DownloadScreen
import com.example.finly.ui.screens.FavoriteScreen
import com.example.finly.ui.screens.HomeScreen
import com.example.finly.ui.screens.MoviesScreen
import com.example.finly.ui.screens.ProfileScreen
import com.example.finly.ui.screens.ReserveScreen
import com.example.finly.ui.screens.SearchScreen
import com.example.finly.ui.screens.VideoDetailScreen
import com.example.finly.ui.screens.MovieAnalysisScreen
import com.example.finly.ui.screens.ZhouBianScreen

@Composable
fun BottomNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(route = Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(route = Screen.MovieAnalysis.route) {
            MovieAnalysisScreen(navController = navController)
        }
        composable(route = Screen.Movies.route) {
            MoviesScreen(navController = navController)
        }
        composable(route = Screen.Profile.route) {
            ProfileScreen(navController = navController)
        }
        composable(route = Screen.Search.route) {
            SearchScreen(navController = navController, onBack = { navController.popBackStack() })
        }
        composable(route = Screen.VideoDetail.route) { backStackEntry ->
            val videoId = backStackEntry.arguments?.getString("videoId")?.toIntOrNull() ?: 0
            val video = MockData.findVideoById(videoId)
            VideoDetailScreen(
                video = video,
                onBack = { navController.popBackStack() },
                navController = navController
            )
        }
        composable(route = Screen.Reserve.route) {
            ReserveScreen(onBack = { navController.popBackStack() })
        }
        composable(route = Screen.Download.route) {
            DownloadScreen(onBack = { navController.popBackStack() })
        }
        composable(route = Screen.Favorite.route) {
            FavoriteScreen(onBack = { navController.popBackStack() })
        }
        composable(route = Screen.ZhouBian.route) {
            ZhouBianScreen(onBack = { navController.popBackStack() })
        }
        composable(route = "auth") {
            AuthScreen(
                navController = navController,
                onSuccess = { navController.popBackStack() }
            )
        }
    }
}

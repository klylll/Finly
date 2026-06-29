package com.example.finly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.finly.data.UserManager
import com.example.finly.ui.screens.MainScreen
import com.example.finly.ui.theme.FinlyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        UserManager.init(this)
        setContent {
            FinlyTheme {
                MainScreen()
            }
        }
    }
}
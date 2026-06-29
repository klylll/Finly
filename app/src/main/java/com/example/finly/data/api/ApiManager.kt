package com.example.finly.data.api

object ApiManager {
    private const val API_KEY = "sk-a881e391b15240e8b48db6a933e7a130"
    
    val qwenService: QwenApiService by lazy {
        QwenApiService(API_KEY)
    }
}

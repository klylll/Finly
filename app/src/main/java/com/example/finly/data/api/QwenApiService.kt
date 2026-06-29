package com.example.finly.data.api

import com.google.gson.Gson
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.logging.HttpLoggingInterceptor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.concurrent.TimeUnit

data class MovieInfo(
    val title: String,
    val description: String,
    val director: String,
    val actors: String,
    val releaseDate: String,
    val rating: Float,
    val ratingSource: String,
    val comments: String,
    val recommend: String,
    val recommendReason: String,
    val posterUrl: String
)

class QwenApiService(private val apiKey: String) {
    
    private val client: OkHttpClient
    private val gson = Gson()
    
    companion object {
        private const val BASE_URL = "https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation"
        private const val TMDB_POSTER_BASE_URL = "https://image.tmdb.org/t/p/w342"
    }
    
    init {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        
        client = OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(120, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .addInterceptor(loggingInterceptor)
            .build()
    }
    
    suspend fun chat(message: String, model: String = "qwen-turbo"): String? {
        return withContext(Dispatchers.IO) {
            try {
                val requestBody = mapOf(
                    "model" to model,
                    "input" to mapOf(
                        "messages" to listOf(
                            mapOf(
                                "role" to "user",
                                "content" to message
                            )
                        )
                    ),
                    "parameters" to mapOf(
                        "result_format" to "message"
                    )
                )
                
                val json = gson.toJson(requestBody)
                val mediaType = "application/json; charset=utf-8".toMediaType()
                val body = json.toRequestBody(mediaType)
                
                val request = Request.Builder()
                    .url(BASE_URL)
                    .addHeader("Authorization", "Bearer $apiKey")
                    .addHeader("Content-Type", "application/json")
                    .post(body)
                    .build()
                
                val response = client.newCall(request).execute()
                val responseBody = response.body?.string()
                
                if (response.isSuccessful && responseBody != null) {
                    val jsonObject = gson.fromJson(responseBody, JsonObject::class.java)
                    
                    val output = jsonObject.getAsJsonObject("output")
                    if (output != null) {
                        val choices = output.getAsJsonArray("choices")
                        if (choices != null && choices.size() > 0) {
                            val firstChoice = choices.get(0).asJsonObject
                            val messageObj = firstChoice.getAsJsonObject("message")
                            val content = messageObj.get("content")?.asString
                            if (content != null && content.isNotBlank()) {
                                return@withContext content
                            }
                        }
                        
                        val text = output.get("text")?.asString
                        if (text != null && text.isNotBlank()) {
                            return@withContext text
                        }
                    }
                    
                    val result = jsonObject.get("result")?.asString
                    if (result != null && result.isNotBlank()) {
                        return@withContext result
                    }
                } else {
                    println("API Error: ${response.code} - $responseBody")
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            null
        }
    }
    
    suspend fun searchAndFilter(query: String): String? {
        val prompt = """
            请帮我搜索并分析与"$query"相关的电影或电视剧。
            
            要求：
            1. 搜索真实存在的电影/电视剧作品
            2. 分析3-5部最相关的作品
            3. 每部作品请按照以下格式输出详细分析，包含真实的TMDB海报路径：
            
            🎬 [片名]
            
            📝 简介：[详细介绍影片内容和剧情梗概]
            🎥 导演：[导演名字]
            🌟 主演：[主要演员名单]
            📅 上映时间：[具体上映日期或年份]
            ⭐ 评分：[豆瓣/IMDb等评分，注明评分来源]
            📊 网上评论：[真实的网友评价，包括正面和负面评价]
            💡 是否推荐：[强烈推荐/推荐/可以一看/不推荐] + [详细的推荐理由]
            🖼️ 海报路径：[TMDB海报文件路径，如 /abc123.jpg，只需路径部分]
            
            4. 请确保信息准确，评分和评论要反映真实的网络口碑
            5. 海报路径请从TMDB获取，只需返回路径部分（包含斜杠开头）
            6. 用中文回答，语言生动有趣，分析要专业且易懂
        """.trimIndent()
        
        return chat(prompt)
    }
}

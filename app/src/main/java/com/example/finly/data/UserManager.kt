package com.example.finly.data

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

data class User(
    val id: Int,
    val username: String,
    val nickname: String,
    val avatar: String = "",
    val vipLevel: Int = 0,
    val points: Int = 0,
    val diamonds: Int = 0,
    val password: String = ""
)

object UserManager {
    private var currentUser: User? = null
    private lateinit var registeredUsers: MutableList<User>
    private lateinit var sharedPreferences: SharedPreferences
    private val GSON = Gson()
    private const val PREF_NAME = "FinlyUserPrefs"
    private const val KEY_USERS = "registered_users"
    private const val KEY_CURRENT_USER_ID = "current_user_id"

    private val defaultUsers = listOf(
        User(id = 1, username = "user1", nickname = "用户1", vipLevel = 1, points = 1000, diamonds = 50, password = "123456"),
        User(id = 2, username = "user2", nickname = "用户2", vipLevel = 0, points = 500, diamonds = 20, password = "123456")
    )

    fun init(context: Context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        loadUsers()
        loadCurrentUser()
    }

    private fun loadUsers() {
        val json = sharedPreferences.getString(KEY_USERS, null)
        if (json != null && json.isNotEmpty()) {
            val type = object : TypeToken<MutableList<User>>() {}.type
            registeredUsers = GSON.fromJson(json, type)
        } else {
            registeredUsers = defaultUsers.toMutableList()
            saveUsers()
        }
    }

    private fun loadCurrentUser() {
        val userId = sharedPreferences.getInt(KEY_CURRENT_USER_ID, -1)
        if (userId != -1) {
            currentUser = registeredUsers.find { it.id == userId }
        }
    }

    private fun saveUsers() {
        val json = GSON.toJson(registeredUsers)
        sharedPreferences.edit().putString(KEY_USERS, json).apply()
    }

    private fun saveCurrentUser(userId: Int) {
        sharedPreferences.edit().putInt(KEY_CURRENT_USER_ID, userId).apply()
    }

    fun isLoggedIn(): Boolean {
        return currentUser != null
    }

    fun getCurrentUser(): User? {
        return currentUser
    }

    fun login(username: String, password: String): Boolean {
        val user = registeredUsers.find { it.username == username && it.password == password }
        if (user != null) {
            currentUser = user
            saveCurrentUser(user.id)
            return true
        }
        return false
    }

    fun register(username: String, password: String, nickname: String): Boolean {
        if (registeredUsers.any { it.username == username }) {
            return false
        }
        val newUser = User(
            id = registeredUsers.size + 1,
            username = username,
            nickname = nickname,
            password = password
        )
        registeredUsers.add(newUser)
        currentUser = newUser
        saveUsers()
        saveCurrentUser(newUser.id)
        return true
    }

    fun logout() {
        currentUser = null
        sharedPreferences.edit().putInt(KEY_CURRENT_USER_ID, -1).apply()
    }
}
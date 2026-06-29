package com.example.finly.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.finly.R
import com.example.finly.data.UserManager

@Composable
fun AuthScreen(navController: NavController, onSuccess: () -> Unit) {
    val isLoginMode = remember { mutableStateOf(true) }
    val username = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }
    val nickname = remember { mutableStateOf("") }
    val errorMessage = remember { mutableStateOf("") }
    val isPasswordVisible = remember { mutableStateOf(false) }
    val rememberPassword = remember { mutableStateOf(false) }
    val showRegisterSuccess = remember { mutableStateOf(false) }

    Box(
            modifier = Modifier.fillMaxSize()
        ) {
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
                .padding(top = 60.dp, bottom = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1E3A5F).copy(alpha = 0.9f)
                ),
                elevation = CardDefaults.cardElevation(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFFFF9800),
                                    Color(0xFFFF6B35),
                                    Color(0xFFFF9800)
                                )
                            ),
                            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                        )
                )

                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (isLoginMode.value) "登录系统" else "创建账号",
                        style = TextStyle(
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        ),
                        modifier = Modifier.padding(bottom = 24.dp)
                    )

                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(bottom = 8.dp)
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_person),
                                contentDescription = "User",
                                modifier = Modifier.size(18.dp),
                                tint = Color(0xFFFF9800)
                            )
                            Text(
                                text = "用户名",
                                style = TextStyle(
                                    fontSize = 14.sp,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                            )
                        }

                        TextField(
                            value = username.value,
                            onValueChange = { username.value = it },
                            placeholder = { Text(text = "请输入用户名", color = Color.Gray, fontSize = 14.sp) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                cursorColor = Color(0xFF1E3A5F)
                            ),
                            shape = RectangleShape,
                            textStyle = TextStyle(fontSize = 14.sp, color = Color.Black)
                        )
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth()
                            .padding(top = 16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(bottom = 8.dp)
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_lock),
                                contentDescription = "Lock",
                                modifier = Modifier.size(18.dp),
                                tint = Color(0xFFFF9800)
                            )
                            Text(
                                text = "密码",
                                style = TextStyle(
                                    fontSize = 14.sp,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                            )
                        }

                        TextField(
                            value = password.value,
                            onValueChange = { password.value = it },
                            placeholder = { Text(text = "请输入密码", color = Color.Gray, fontSize = 14.sp) },
                            visualTransformation = if (isPasswordVisible.value) {
                                androidx.compose.ui.text.input.VisualTransformation.None
                            } else {
                                PasswordVisualTransformation()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            trailingIcon = {
                                Icon(
                                    painter = painterResource(
                                        id = if (isPasswordVisible.value) R.drawable.ic_eye else R.drawable.ic_eye_off
                                    ),
                                    contentDescription = if (isPasswordVisible.value) "Hide password" else "Show password",
                                    modifier = Modifier
                                        .size(18.dp)
                                        .clickable { isPasswordVisible.value = !isPasswordVisible.value },
                                    tint = Color.Gray
                                )
                            },
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                cursorColor = Color(0xFF1E3A5F)
                            ),
                            shape = RectangleShape,
                            textStyle = TextStyle(fontSize = 14.sp, color = Color.Black)
                        )
                    }

                    if (!isLoginMode.value) {
                        Column(
                            modifier = Modifier.fillMaxWidth()
                                .padding(top = 16.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.padding(bottom = 8.dp)
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_user),
                                    contentDescription = "Nickname",
                                    modifier = Modifier.size(18.dp),
                                    tint = Color(0xFFFF9800)
                                )
                                Text(
                                    text = "昵称",
                                    style = TextStyle(
                                        fontSize = 14.sp,
                                        color = Color.White.copy(alpha = 0.8f)
                                    )
                                )
                            }

                            TextField(
                                value = nickname.value,
                                onValueChange = { nickname.value = it },
                                placeholder = { Text(text = "请输入昵称", color = Color.Gray, fontSize = 14.sp) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp),
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color.White,
                                    unfocusedContainerColor = Color.White,
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent,
                                    cursorColor = Color(0xFF1E3A5F)
                                ),
                                shape = RectangleShape,
                                textStyle = TextStyle(fontSize = 14.sp, color = Color.Black)
                            )
                        }
                    }

                    if (isLoginMode.value) {
                        Row(
                            modifier = Modifier.fillMaxWidth()
                                .padding(top = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Checkbox(
                                    checked = rememberPassword.value,
                                    onCheckedChange = { rememberPassword.value = it },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = Color(0xFFFF9800),
                                        uncheckedColor = Color.Gray,
                                        checkmarkColor = Color.White
                                    )
                                )
                                Text(
                                    text = "记住密码",
                                    style = TextStyle(
                                        fontSize = 13.sp,
                                        color = Color.White.copy(alpha = 0.8f)
                                    )
                                )
                            }

                            Text(
                                text = "忘记密码?",
                                style = TextStyle(
                                    fontSize = 13.sp,
                                    color = Color(0xFFFF9800)
                                ),
                                modifier = Modifier.clickable { }
                            )
                        }
                    }

                    if (errorMessage.value.isNotEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 16.dp)
                                .background(
                                    color = Color(0xFFFFEBEE),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_error),
                                    contentDescription = "Error",
                                    modifier = Modifier.size(16.dp),
                                    tint = Color(0xFFE53935)
                                )
                                Text(
                                    text = errorMessage.value,
                                    style = TextStyle(
                                        fontSize = 13.sp,
                                        color = Color(0xFFE53935)
                                    )
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = if (errorMessage.value.isEmpty()) 24.dp else 16.dp)
                    ) {
                        Button(
                            onClick = {
                                errorMessage.value = ""
                                if (isLoginMode.value) {
                                    if (username.value.isEmpty()) {
                                        errorMessage.value = "请输入用户名"
                                    } else if (password.value.isEmpty()) {
                                        errorMessage.value = "请输入密码"
                                    } else {
                                        val success = UserManager.login(username.value, password.value)
                                        if (success) {
                                            onSuccess()
                                            navController.popBackStack()
                                        } else {
                                            errorMessage.value = "用户名或密码错误（默认账号：user1/user2，密码：123456）"
                                        }
                                    }
                                } else {
                                    if (username.value.isEmpty()) {
                                        errorMessage.value = "请输入用户名"
                                    } else if (password.value.isEmpty()) {
                                        errorMessage.value = "请输入密码"
                                    } else if (nickname.value.isEmpty()) {
                                        errorMessage.value = "请输入昵称"
                                    } else {
                                        val success = UserManager.register(username.value, password.value, nickname.value)
                                        if (success) {
                                            showRegisterSuccess.value = true
                                        } else {
                                            errorMessage.value = "用户名已存在，请选择其他用户名"
                                        }
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFFF9800),
                                disabledContainerColor = Color(0xFFE0E0E0)
                            ),
                            shape = RoundedCornerShape(8.dp),
                            elevation = ButtonDefaults.buttonElevation(
                                defaultElevation = 4.dp,
                                pressedElevation = 8.dp
                            )
                        ) {
                            Text(
                                text = if (isLoginMode.value) "登录系统" else "注册账号",
                                style = TextStyle(
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 20.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isLoginMode.value) "还没有账号？" else "已有账号？",
                            style = TextStyle(
                                fontSize = 13.sp,
                                color = Color.White.copy(alpha = 0.6f)
                            )
                        )
                        Text(
                            text = if (isLoginMode.value) "立即注册" else "立即登录",
                            style = TextStyle(
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFFFF9800)
                            ),
                            modifier = Modifier
                                .padding(start = 6.dp)
                                .clickable {
                                    isLoginMode.value = !isLoginMode.value
                                    errorMessage.value = ""
                                }
                        )
                    }
                }
            }

            Text(
                text = "登录即表示同意《用户协议》和《隐私政策》",
                style = TextStyle(
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.5f)
                ),
                modifier = Modifier.padding(top = 24.dp)
            )
        }

        if (showRegisterSuccess.value) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 48.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .background(Color(0xFF4CAF50), shape = RoundedCornerShape(32.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_check),
                                contentDescription = "Success",
                                modifier = Modifier.size(32.dp),
                                tint = Color.White
                            )
                        }
                        Text(
                            text = "注册成功",
                            style = TextStyle(
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            ),
                            modifier = Modifier.padding(top = 16.dp)
                        )
                        Text(
                            text = "请使用注册账号登录",
                            style = TextStyle(
                                fontSize = 14.sp,
                                color = Color.Gray
                            ),
                            modifier = Modifier.padding(top = 8.dp)
                        )
                        Button(
                            onClick = {
                                showRegisterSuccess.value = false
                                isLoginMode.value = true
                                username.value = ""
                                password.value = ""
                                nickname.value = ""
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .padding(top = 20.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800)),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "去登录",
                                style = TextStyle(
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}
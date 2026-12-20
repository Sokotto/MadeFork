package ru.kbk.primekurs.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.presentation.auth.components.AuthTextField
import ru.kbk.primekurs.presentation.components.MadeForkLogo
import ru.kbk.primekurs.presentation.components.PrimaryButton
import ru.kbk.primekurs.ui.theme.*

@Composable
fun LoginScreen(
    isLoading: Boolean,
    error: String?,
    onLogin: (String, String) -> Unit,
    onRegisterClick: () -> Unit,
    onForgotClick: () -> Unit
) {
    var userName by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AuthBackground)
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .padding(horizontal = 42.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(70.dp))
        MadeForkLogo(scale = 0.9f)
        Spacer(Modifier.height(44.dp))
        Column(Modifier.fillMaxWidth()) {
            Text("Welcome Back!", color = Color.White, fontFamily = Poppins, fontWeight = FontWeight.Medium, fontSize = 20.sp)
            Text(
                "Login with your account to continue.",
                color = Color.White,
                fontFamily = Poppins,
                fontSize = 11.sp
            )
        }
        Spacer(Modifier.height(18.dp))
        AuthTextField(userName, { userName = it }, "Username")
        Spacer(Modifier.height(16.dp))
        AuthTextField(password, { password = it }, "Password", isPassword = true)
        Spacer(Modifier.height(10.dp))
        Text(
            "Forgot password?",
            color = Color.White,
            fontFamily = Poppins,
            fontSize = 11.sp,
            textAlign = TextAlign.End,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onForgotClick)
        )
        ErrorText(error)
        Spacer(Modifier.height(36.dp))
        PrimaryButton(
            text = if (isLoading) "Please wait…" else "Login",
            onClick = { onLogin(userName.trim(), password) },
            enabled = !isLoading
        )
        Spacer(Modifier.height(22.dp))
        Text("Don't have Account?", color = Color.White, fontFamily = Poppins, fontSize = 12.sp)
        Text(
            "Register Now",
            color = Orange,
            fontFamily = Poppins,
            fontSize = 12.sp,
            modifier = Modifier.clickable(onClick = onRegisterClick)
        )
        Spacer(Modifier.height(24.dp))
    }
}

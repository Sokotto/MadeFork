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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.presentation.auth.components.AuthTextField
import ru.kbk.primekurs.presentation.components.MadeForkLogo
import ru.kbk.primekurs.presentation.components.PrimaryButton
import ru.kbk.primekurs.ui.theme.*

@Composable
fun SignUpScreen(
    isLoading: Boolean,
    error: String?,
    onRegister: (name: String, userName: String, password: String) -> Unit,
    onLoginClick: () -> Unit
) {
    var name by remember { mutableStateOf("") }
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
        Spacer(Modifier.height(60.dp))
        MadeForkLogo(scale = 0.8f)
        Spacer(Modifier.height(24.dp))
        Text(
            "Create Account",
            color = Color.White,
            fontFamily = Poppins,
            fontWeight = FontWeight.Medium,
            fontSize = 20.sp,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(14.dp))
        AuthTextField(name, { name = it }, "Name")
        Spacer(Modifier.height(14.dp))
        AuthTextField(userName, { userName = it }, "Username")
        Spacer(Modifier.height(14.dp))
        AuthTextField(password, { password = it }, "Password", isPassword = true)
        ErrorText(error)
        Spacer(Modifier.height(28.dp))
        PrimaryButton(
            text = if (isLoading) "Please wait…" else "Create Account",
            onClick = { onRegister(name.trim(), userName.trim(), password) },
            enabled = !isLoading
        )
        Spacer(Modifier.height(22.dp))
        Text("Don't have Account?", color = Color.White, fontFamily = Poppins, fontSize = 12.sp)
        Text(
            "Login",
            color = Orange,
            fontFamily = Poppins,
            fontSize = 12.sp,
            modifier = Modifier.clickable(onClick = onLoginClick)
        )
        Spacer(Modifier.height(24.dp))
    }
}

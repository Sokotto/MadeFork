package ru.kbk.primekurs.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.presentation.auth.components.AuthTextField
import ru.kbk.primekurs.presentation.components.PrimaryButton
import ru.kbk.primekurs.ui.theme.*

@Composable
fun ForgotPasswordScreen(onBack: () -> Unit, onSend: (String) -> Unit) {
    var email by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AuthBackground)
            .navigationBarsPadding()
            .imePadding()
    ) {
        AuthBackButtonBar(title = "Forgot Password", onBack = onBack)
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 40.dp)
        ) {
            Spacer(Modifier.height(70.dp))
            Text(
                "Forgot password",
                color = Color.White,
                fontFamily = Poppins,
                fontWeight = FontWeight.Medium,
                fontSize = 20.sp
            )
            Spacer(Modifier.height(10.dp))
            Text(
                "Please enter your email address. You will receive a link to create a new password via email.",
                color = Color.White,
                fontFamily = Poppins,
                fontSize = 14.sp,
                lineHeight = 21.sp
            )
            Spacer(Modifier.height(26.dp))
            AuthTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = "Email",
                leadingIcon = Icons.Filled.Person,
                keyboardType = KeyboardType.Email
            )
            Spacer(Modifier.height(26.dp))
            PrimaryButton(text = "Send", onClick = { onSend(email) })
        }
    }
}

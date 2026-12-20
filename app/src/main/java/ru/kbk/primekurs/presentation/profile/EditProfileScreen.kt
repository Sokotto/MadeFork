package ru.kbk.primekurs.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.presentation.onboarding.AppScreen
import ru.kbk.primekurs.ui.theme.*

@Composable
fun EditProfileScreen(chrome: ChromeActions) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var showSuccess by remember { mutableStateOf(false) }

    AppFrame(selectedTab = AppScreen.HOME, onTab = chrome.onTab, headerHeight = 190.dp) {
        AppTopBar("Profile", chrome.onBack, chrome.cartCount, chrome.onCart, chrome.onAvatar, onOrange = true)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .imePadding()
                .padding(horizontal = 24.dp)
                .padding(bottom = 120.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(contentAlignment = Alignment.BottomEnd) {
                Box(
                    modifier = Modifier.size(100.dp).background(Color(0xFFB4B9C4), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Person, null, tint = Color(0xFF8E94A3), modifier = Modifier.size(72.dp))
                }
                Box(
                    modifier = Modifier.size(30.dp).background(Orange, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Add, null, tint = Color.White, modifier = Modifier.size(20.dp))
                }
            }
            Spacer(Modifier.height(12.dp))
            ProfileField("Full Name", fullName, "e.g. Joe black") { fullName = it }
            ProfileField("E-mail", email, "e.g. joeblack@domain.com") { email = it }
            ProfileField("Mobile Phone", phone, "(63) 923 123 21312") { phone = it }
            ProfileField("Gender", gender, "Male / Female") { gender = it }
            Spacer(Modifier.height(24.dp))
            PrimaryButton("Update Profile", onClick = { showSuccess = true })
        }
    }

    if (showSuccess) {
        SuccessDialog(
            title = "Congratulations!!",
            message = "You successfully update\nyour Profile",
            onDismiss = { showSuccess = false }
        )
    }
}

@Composable
private fun ProfileField(label: String, value: String, hint: String, onChange: (String) -> Unit) {
    Column(Modifier.fillMaxWidth().padding(top = 14.dp)) {
        Text(label, fontFamily = Poppins, fontSize = 13.sp, color = Ink)
        Spacer(Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .background(Color.White, CircleShape)
                .padding(horizontal = 24.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            if (value.isEmpty()) Text(hint, fontFamily = Poppins, fontSize = 14.sp, color = Color(0xFF555555))
            BasicTextField(
                value = value,
                onValueChange = onChange,
                singleLine = true,
                cursorBrush = SolidColor(Ink),
                textStyle = TextStyle(fontFamily = Poppins, fontSize = 14.sp, color = Ink),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

package ru.kbk.primekurs.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.presentation.onboarding.AppScreen
import ru.kbk.primekurs.ui.theme.*

@Composable
fun AboutScreen(chrome: ChromeActions) {
    AppFrame(selectedTab = AppScreen.HOME, onTab = chrome.onTab) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack, null, tint = Ink,
                modifier = Modifier.size(24.dp).clickable(onClick = chrome.onBack)
            )
            Spacer(Modifier.width(12.dp))
            Text("About Us", fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 18.sp, color = Ink, modifier = Modifier.weight(1f))
            AvatarImage(size = 34.dp, corner = 10.dp, onClick = chrome.onAvatar)
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .padding(bottom = 110.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Orange, RoundedCornerShape(16.dp))
                    .padding(vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                MadeForkLogo(scale = 0.5f, markColor = Ink, showTagline = false)
                Spacer(Modifier.height(10.dp))
                Text("Version 1.0.0 - Copyright", fontFamily = Inter, fontSize = 12.sp, color = Ink)
            }
            Spacer(Modifier.height(20.dp))
            Text("About Us", fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 16.sp, color = Ink)
            Spacer(Modifier.height(6.dp))
            Text(
                "Our restaurant app is designed to make it easy for customers to discover and order from their " +
                    "favorite restaurants. With our user-friendly interface, customers can browse menus, place orders, " +
                    "and pick them up at a nearby cafe. Our app also provides restaurant owners with powerful tools to " +
                    "manage their online presence, track sales, and optimize their menus for maximum profitability.",
                fontFamily = Inter, fontSize = 12.sp, lineHeight = 18.sp, color = Color(0xFF444444)
            )
            Spacer(Modifier.height(16.dp))
            listOf("What’s New?", "Terms Of Uses", "Privacy").forEach { title ->
                Row(
                    modifier = Modifier
                        .padding(bottom = 12.dp)
                        .fillMaxWidth()
                        .background(Color.White, RoundedCornerShape(4.dp))
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(title, fontFamily = Inter, fontSize = 13.sp, color = Ink, modifier = Modifier.weight(1f))
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = Ink, modifier = Modifier.size(18.dp))
                }
            }
            Spacer(Modifier.height(28.dp))
            Text(
                "Copyright © MadeFork 2026",
                fontFamily = Inter, fontSize = 11.sp, color = Ink,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

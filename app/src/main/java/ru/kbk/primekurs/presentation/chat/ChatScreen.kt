package ru.kbk.primekurs.presentation.chat

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.presentation.onboarding.AppScreen
import ru.kbk.primekurs.ui.theme.*

@Composable
fun ChatScreen(chrome: ChromeActions) {
    AppFrame(selectedTab = AppScreen.CHAT, onTab = chrome.onTab) {
        Box(Modifier.fillMaxSize().padding(bottom = 110.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Outlined.ChatBubbleOutline, null, tint = Orange, modifier = Modifier.size(64.dp))
                Spacer(Modifier.height(12.dp))
                CenteredHint("No messages yet.\nChat with cafes will appear here.")
            }
        }
    }
}

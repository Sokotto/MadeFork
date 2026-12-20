package ru.kbk.primekurs.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.presentation.onboarding.AppScreen
import ru.kbk.primekurs.ui.theme.*

private data class MenuItem(val icon: ImageVector, val title: String, val target: AppScreen)

private val menu = listOf(
    MenuItem(Icons.Outlined.CalendarMonth, "Order History", AppScreen.HISTORY),
    MenuItem(Icons.Outlined.CreditCard, "Payment Method", AppScreen.PAYMENT),
    MenuItem(Icons.Outlined.LocationOn, "My Address", AppScreen.NEARBY),
    MenuItem(Icons.Outlined.FavoriteBorder, "My Favorite", AppScreen.FAVORITES),
    MenuItem(Icons.Outlined.CardGiftcard, "About Us", AppScreen.ABOUT)
)

@Composable
fun ProfileScreen(
    chrome: ChromeActions,
    name: String,
    onNavigate: (AppScreen) -> Unit,
    onLogout: () -> Unit
) {
    AppFrame(selectedTab = AppScreen.PROFILE, onTab = chrome.onTab, headerHeight = 330.dp) {
        AppTopBar("Profile", chrome.onBack, chrome.cartCount, chrome.onCart, chrome.onAvatar, onOrange = true)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 110.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 22.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AvatarImage(size = 78.dp, corner = 39.dp)
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text(name, fontFamily = Poppins, fontWeight = FontWeight.SemiBold, fontSize = 20.sp, color = Ink)
                    Text("Maple Ave , New York", fontFamily = Poppins, fontSize = 10.sp, color = Ink)
                }
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White, CircleShape)
                        .clickable { onNavigate(AppScreen.EDIT_PROFILE) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Edit, null, tint = Ink, modifier = Modifier.size(18.dp))
                }
            }
            Spacer(Modifier.height(18.dp))
            Row(
                modifier = Modifier
                    .padding(horizontal = 22.dp)
                    .fillMaxWidth()
                    .shadow(8.dp, RoundedCornerShape(20.dp), clip = false)
                    .background(Color.White, RoundedCornerShape(20.dp))
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Stat("14", "Ongoing")
                Stat("25", "Delivery")
                Stat("16", "Complete")
            }
            Spacer(Modifier.height(30.dp))
            Column(Modifier.padding(horizontal = 24.dp)) {
                menu.forEach { item ->
                    MenuRow(item.icon, item.title, Ink) { onNavigate(item.target) }
                    Box(Modifier.fillMaxWidth().padding(start = 40.dp).height(1.dp).background(Color(0xFFD9D9DC)))
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onLogout)
                        .padding(vertical = 18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.AutoMirrored.Outlined.Logout, null, tint = Color(0xFFF03E3E), modifier = Modifier.size(22.dp))
                    Spacer(Modifier.width(16.dp))
                    Text("Sign Out", fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 15.sp, color = Color(0xFFF03E3E))
                }
            }
        }
    }
}

@Composable
private fun Stat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontFamily = Inter, fontWeight = FontWeight.SemiBold, fontSize = 20.sp, color = Ink)
        Text(label, fontFamily = Poppins, fontSize = 11.sp, color = Gray)
    }
}

@Composable
private fun MenuRow(icon: ImageVector, title: String, color: Color, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = color, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(16.dp))
        Text(title, fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 15.sp, color = color, modifier = Modifier.weight(1f))
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = Ink, modifier = Modifier.size(20.dp))
    }
}

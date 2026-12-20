package ru.kbk.primekurs.presentation.merchant

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.domain.model.Merchant
import ru.kbk.primekurs.domain.repository.FoodRepository
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.presentation.onboarding.AppScreen
import ru.kbk.primekurs.ui.theme.*

@Composable
fun NearbyMerchantScreen(chrome: ChromeActions) {
    var tab by remember { mutableIntStateOf(0) }
    val tabs = listOf("All Location", "Breakfast", "Lunch", "Dinner")

    AppFrame(selectedTab = AppScreen.HOME, onTab = chrome.onTab, headerHeight = 190.dp) {
        AppTopBar("Near by Merchant", chrome.onBack, chrome.cartCount, chrome.onCart, chrome.onAvatar, onOrange = true)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 110.dp)
        ) {
            SearchBar(hint = "Find for food or restaurant...")
            Spacer(Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                tabs.forEachIndexed { index, title ->
                    val active = index == tab
                    Column(
                        modifier = Modifier.clickable { tab = index },
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            title,
                            fontFamily = Poppins,
                            fontSize = 12.sp,
                            color = if (active) Orange else Ink
                        )
                        Spacer(Modifier.height(2.dp))
                        Box(
                            Modifier
                                .width(if (active) 70.dp else 0.dp)
                                .height(2.dp)
                                .background(Orange)
                        )
                    }
                }
            }
            Spacer(Modifier.height(18.dp))
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                FoodRepository.merchants.forEach { MerchantCard(it) }
            }
        }
    }
}

@Composable
private fun MerchantCard(merchant: Merchant) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(18.dp))
            .padding(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(Color.White, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .background(Color(merchant.logoColor), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        merchant.logoText,
                        color = Color(merchant.logoTextColor),
                        fontFamily = Poppins,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                MerchantLine(merchant.name, fontSize = 15, textColor = Ink)
                Text(merchant.city, fontFamily = Poppins, fontSize = 10.sp, color = Gray)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.CalendarToday, null, tint = Gray, modifier = Modifier.size(11.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(merchant.date, fontFamily = Poppins, fontSize = 10.sp, color = Gray)
                }
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        merchant.rewards.toString(),
                        fontFamily = Poppins, fontWeight = FontWeight.SemiBold, fontSize = 20.sp, color = Teal
                    )
                    Text(" /20", fontFamily = Poppins, fontSize = 11.sp, color = Gray)
                }
                Text("Rewards", fontFamily = Poppins, fontSize = 9.sp, color = Gray)
            }
            Spacer(Modifier.width(10.dp))
            Icon(Icons.Filled.Verified, null, tint = Orange, modifier = Modifier.size(46.dp))
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            merchant.images.forEach { image ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(88.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFEFEFEF)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(image),
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(6.dp)
                    )
                }
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(88.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF2B2B2B)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Outlined.Image, null, tint = Color.White, modifier = Modifier.size(22.dp))
                    Text("See more", color = Color.White, fontFamily = Poppins, fontSize = 10.sp)
                }
            }
        }
    }
}

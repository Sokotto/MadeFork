package ru.kbk.primekurs.presentation.filter

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.domain.model.Cafe
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.presentation.onboarding.AppScreen
import ru.kbk.primekurs.ui.theme.*

@Composable
fun CafesScreen(
    chrome: ChromeActions,
    cafes: List<Cafe>,
    selected: Cafe?,
    onSelect: (Cafe) -> Unit
) {
    AppFrame(selectedTab = AppScreen.HOME, onTab = chrome.onTab, headerHeight = 150.dp) {
        AppTopBar("Pickup points", chrome.onBack, chrome.cartCount, chrome.onCart, chrome.onAvatar, onOrange = true)
        Text(
            "Found ${cafes.size} cafes for Pickup",
            fontFamily = Poppins,
            fontSize = 13.sp,
            color = Ink,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
        )
        if (cafes.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(bottom = 110.dp), contentAlignment = Alignment.Center) {
                CenteredHint("No cafes match your filters.\nTry changing the price range or options.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 18.dp, bottom = 120.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(cafes, key = { it.id }) { cafe ->
                    CafeCard(cafe, isSelected = cafe.id == selected?.id, onSelect = { onSelect(cafe) })
                }
            }
        }
    }
}

@Composable
private fun CafeCard(cafe: Cafe, isSelected: Boolean, onSelect: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(cafe.name, fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 16.sp, color = Ink)
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.LocationOn, null, tint = Teal, modifier = Modifier.size(15.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(cafe.address, fontFamily = Poppins, fontSize = 12.sp, color = Gray)
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Star, null, tint = Orange, modifier = Modifier.size(14.dp))
                    Spacer(Modifier.width(3.dp))
                    Text("${cafe.rating}", fontFamily = Poppins, fontSize = 12.sp, color = Ink)
                }
                Text("${cafe.distanceKm} km", fontFamily = Poppins, fontSize = 11.sp, color = Gray)
            }
        }
        Spacer(Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.AccessTime, null, tint = Gray, modifier = Modifier.size(14.dp))
            Spacer(Modifier.width(4.dp))
            Text(cafe.hours, fontFamily = Poppins, fontSize = 11.sp, color = Gray)
            Spacer(Modifier.width(14.dp))
            Text("Avg. check ${formatDollar(cafe.avgCheck.toDouble())}", fontFamily = Poppins, fontSize = 11.sp, color = Gray)
        }
        Spacer(Modifier.height(12.dp))
        if (isSelected) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .background(Color(0xFFE6F4EA), RoundedCornerShape(12.dp)),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(Icons.Filled.CheckCircle, null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Selected for pickup", fontFamily = Poppins, fontSize = 13.sp, color = SuccessGreen)
            }
        } else {
            PrimaryButton(
                text = "Pick up here",
                onClick = onSelect,
                height = 40.dp,
                fontSize = 14,
                shape = RoundedCornerShape(12.dp)
            )
        }
    }
}

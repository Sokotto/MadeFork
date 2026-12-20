package ru.kbk.primekurs.presentation.favorite

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.domain.model.FavoriteItem
import ru.kbk.primekurs.domain.repository.FoodRepository
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.presentation.onboarding.AppScreen
import ru.kbk.primekurs.ui.theme.*

@Composable
fun FavoriteScreen(
    chrome: ChromeActions,
    favoriteIds: List<Int>,
    onToggle: (Int) -> Unit
) {
    var tab by remember { mutableIntStateOf(0) }
    val tabs = listOf("All Location", "Breakfast", "Lunch", "Dinner")

    AppFrame(selectedTab = AppScreen.HOME, onTab = chrome.onTab, headerHeight = 190.dp) {
        AppTopBar("Favorite", chrome.onBack, chrome.cartCount, chrome.onCart, chrome.onAvatar, onOrange = true)
        Column(Modifier.padding(horizontal = 20.dp)) {
            SearchBar(hint = "Find for food or restaurant...")
            Spacer(Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                tabs.forEachIndexed { index, title ->
                    val active = index == tab
                    Column(
                        modifier = Modifier.clickable { tab = index },
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(title, fontFamily = Poppins, fontSize = 12.sp, color = if (active) Orange else Ink)
                        Spacer(Modifier.height(2.dp))
                        Box(Modifier.width(if (active) 70.dp else 0.dp).height(2.dp).background(Orange))
                    }
                }
            }
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 18.dp, bottom = 120.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(FoodRepository.favorites, key = { it.id }) { item ->
                FavoriteRow(item, liked = item.id in favoriteIds, onToggle = { onToggle(item.id) })
            }
        }
    }
}

@Composable
private fun FavoriteRow(item: FavoriteItem, liked: Boolean, onToggle: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(14.dp))
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(58.dp).background(Color(0xFFF0F0F0), RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(item.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize().padding(4.dp)
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(item.name, fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 15.sp, color = Ink, maxLines = 1)
            Text(item.date, fontFamily = Inter, fontSize = 9.sp, color = Gray)
            Spacer(Modifier.height(4.dp))
            Text(formatDollar(item.price), fontFamily = Poppins, fontWeight = FontWeight.Medium, fontSize = 15.sp, color = Orange)
        }
        Box(
            modifier = Modifier
                .size(38.dp)
                .background(if (liked) Color(0xFFFFD6D6) else Color.White, CircleShape)
                .clickable(onClick = onToggle),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                if (liked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                null,
                tint = if (liked) Color(0xFFE53935) else GrayLight,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

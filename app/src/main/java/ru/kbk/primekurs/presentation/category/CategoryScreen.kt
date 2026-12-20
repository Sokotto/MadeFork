package ru.kbk.primekurs.presentation.category

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.domain.model.Product
import ru.kbk.primekurs.domain.repository.FoodRepository
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.presentation.onboarding.AppScreen
import ru.kbk.primekurs.ui.theme.*

@Composable
fun CategoryScreen(
    chrome: ChromeActions,
    onProduct: (Product) -> Unit,
    onAdd: (Product) -> Unit
) {
    AppFrame(selectedTab = AppScreen.HOME, onTab = chrome.onTab, headerHeight = 170.dp) {
        AppTopBar("Category", chrome.onBack, chrome.cartCount, chrome.onCart, chrome.onAvatar, onOrange = true)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 110.dp)
        ) {
            Spacer(Modifier.height(4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FoodRepository.categories.take(4).forEach { category ->
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .height(104.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color.White),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Image(painterResource(category.iconRes), category.name, Modifier.size(52.dp))
                        Spacer(Modifier.height(6.dp))
                        Text(category.name, fontFamily = Poppins, fontSize = 11.sp, color = Gray)
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
            SearchBar(hint = "Find for food or restaurant...")
            Spacer(Modifier.height(16.dp))
            ScreenTitle("Recommendation", seeAll = {})
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                FoodRepository.categoryRecommended.forEach { product ->
                    ProductGridCard(
                        product = product,
                        onClick = { onProduct(product) },
                        onAdd = { onAdd(product) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            Spacer(Modifier.height(18.dp))
            ScreenTitle("Popular", seeAll = {})
            Spacer(Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                FoodRepository.popular.forEach { product ->
                    PopularRow(product, onClick = { onProduct(product) })
                }
            }
        }
    }
}

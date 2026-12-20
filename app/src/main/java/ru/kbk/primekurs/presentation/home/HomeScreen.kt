package ru.kbk.primekurs.presentation.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.R
import ru.kbk.primekurs.domain.model.Category
import ru.kbk.primekurs.domain.model.Product
import ru.kbk.primekurs.domain.repository.FoodRepository
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.presentation.onboarding.AppScreen
import ru.kbk.primekurs.ui.theme.*

@Composable
fun HomeScreen(
    chrome: ChromeActions,
    userName: String,
    onFilter: () -> Unit,
    onCategory: () -> Unit,
    onVouchers: () -> Unit,
    onProduct: (Product) -> Unit,
    onAdd: (Product) -> Unit
) {
    var selectedCategory by remember { mutableIntStateOf(0) }

    AppFrame(selectedTab = AppScreen.HOME, onTab = chrome.onTab, headerHeight = 300.dp) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 110.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Explore the taste\nof Asian Food",
                    fontFamily = Poppins,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 20.sp,
                    lineHeight = 26.sp,
                    color = Ink,
                    modifier = Modifier.weight(1f)
                )
                CartIconButton(chrome.cartCount, chrome.onCart, onOrange = true)
                Spacer(Modifier.width(12.dp))
                AvatarImage(onClick = chrome.onAvatar)
            }
            Row(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SearchBar(
                    hint = "Find for food or restaurant...",
                    leadingIcon = true,
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(12.dp))
                SquareIconButton(Icons.Outlined.Tune, onFilter, size = 48.dp, tint = Teal)
            }
            Spacer(Modifier.height(18.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item { GelatoBanner(userName) }
                item { DiscountBanner(onClick = onVouchers) }
            }
            Spacer(Modifier.height(18.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(FoodRepository.categories.size) { index ->
                    CategoryChip(
                        category = FoodRepository.categories[index],
                        selected = index == selectedCategory,
                        onClick = {
                            selectedCategory = index
                            onCategory()
                        }
                    )
                }
            }
            Spacer(Modifier.height(18.dp))
            ScreenTitle("Recommendation", Modifier.padding(horizontal = 20.dp), seeAll = onCategory)
            Spacer(Modifier.height(12.dp))
            Column(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                FoodRepository.recommended.chunked(2).forEach { rowItems ->
                    Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        rowItems.forEach { product ->
                            ProductGridCard(
                                product = product,
                                onClick = { onProduct(product) },
                                onAdd = { onAdd(product) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GelatoBanner(userName: String) {
    Box(
        modifier = Modifier
            .size(width = 312.dp, height = 138.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Brush.linearGradient(listOf(TealLight, TealDark)))
    ) {
        Image(
            painter = painterResource(R.drawable.banner_gelato),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            alignment = Alignment.BottomEnd,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .fillMaxHeight()
                .width(130.dp)
        )
        Column(modifier = Modifier.padding(start = 16.dp, top = 12.dp)) {
            Text(
                text = buildAnnotatedString {
                    append("Hello! ")
                    withStyle(SpanStyle(fontWeight = FontWeight.SemiBold)) { append(userName) }
                },
                color = Color.White,
                fontFamily = Poppins,
                fontSize = 12.sp
            )
            Spacer(Modifier.height(4.dp))
            Text(
                "Eat gelato\nlike there’s\nno tomorrow!",
                color = Color.White,
                fontFamily = Poppins,
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp,
                lineHeight = 24.sp
            )
        }
    }
}

@Composable
private fun DiscountBanner(onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .size(width = 240.dp, height = 138.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Brush.linearGradient(listOf(Color(0xFFE8453C), Color(0xFFF4A340))))
            .clickable(onClick = onClick)
            .padding(start = 16.dp, top = 10.dp)
    ) {
        Text("Discount 50", color = Color.White, fontFamily = Poppins, fontSize = 12.sp)
        Text("50%", color = Color.White, fontFamily = Poppins, fontWeight = FontWeight.Bold, fontSize = 40.sp, lineHeight = 44.sp)
        Text("All Asian Foodie", color = Color.White, fontFamily = Poppins, fontWeight = FontWeight.Medium, fontSize = 16.sp)
    }
}

@Composable
private fun CategoryChip(category: Category, selected: Boolean, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .size(width = 76.dp, height = 100.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(
                if (selected) Brush.verticalGradient(listOf(Orange, OrangeDeep))
                else Brush.verticalGradient(listOf(Color.White, Color.White))
            )
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(category.iconRes),
            contentDescription = category.name,
            modifier = Modifier.size(44.dp)
        )
        Spacer(Modifier.height(8.dp))
        Text(
            category.name,
            fontFamily = Poppins,
            fontSize = 12.sp,
            color = if (selected) Color.White else Gray
        )
    }
}

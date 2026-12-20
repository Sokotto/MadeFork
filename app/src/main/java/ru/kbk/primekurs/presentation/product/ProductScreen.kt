package ru.kbk.primekurs.presentation.product

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.ShoppingBasket
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.R
import ru.kbk.primekurs.domain.model.Product
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.ui.theme.*

private val sizes = listOf("32", "48", "59", "64", "96")

@Composable
fun ProductScreen(
    chrome: ChromeActions,
    product: Product,
    onAddToCart: (Product, Int) -> Unit
) {
    var quantity by remember(product.id) { mutableIntStateOf(1) }
    var selectedSize by remember(product.id) { mutableIntStateOf(0) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFCDEEEA), Color(0xFFE9F6F4))))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            AppTopBar(product.name, chrome.onBack, chrome.cartCount, chrome.onCart, chrome.onAvatar)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp)
                    .height(330.dp)
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(product.imageRes),
                        contentDescription = product.name,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp)
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .width(160.dp)
                            .height(46.dp)
                            .background(Teal, RoundedCornerShape(10.dp)),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Icon(
                            Icons.Filled.Remove, null, tint = Color.White,
                            modifier = Modifier
                                .size(26.dp)
                                .clickable { if (quantity > 1) quantity-- }
                        )
                        Text(
                            quantity.toString().padStart(2, '0'),
                            color = Color.White, fontFamily = Inter, fontSize = 20.sp
                        )
                        Icon(
                            Icons.Filled.Add, null, tint = Color.White,
                            modifier = Modifier
                                .size(26.dp)
                                .clickable { quantity++ }
                        )
                    }
                }
                Column(
                    modifier = Modifier
                        .width(110.dp)
                        .padding(start = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Thumb(R.drawable.drink_red, Modifier.weight(1f))
                    Thumb(R.drawable.drink_purple, Modifier.weight(1f))
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(topStart = 14.dp, bottomStart = 14.dp))
                            .background(Color(0xFF2B2B2B)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Outlined.Image, null, tint = Color.White, modifier = Modifier.size(24.dp))
                            Text("See more", color = Color.White, fontFamily = Poppins, fontSize = 11.sp)
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 22.dp)
            ) {
                Row(verticalAlignment = Alignment.Top) {
                    Column(Modifier.weight(1f)) {
                        Text(product.name, fontFamily = Poppins, fontWeight = FontWeight.Medium, fontSize = 22.sp, color = Ink)
                        MerchantLine(product.merchant, fontSize = 13)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(formatPrice(product.price), fontFamily = Poppins, fontWeight = FontWeight.Medium, fontSize = 22.sp, color = PriceRed)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            repeat(3) { Icon(Icons.Filled.Star, null, tint = Orange, modifier = Modifier.size(12.dp)) }
                            Spacer(Modifier.width(4.dp))
                            Text("${product.rating}", fontFamily = Poppins, fontSize = 11.sp, color = Orange)
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text("Size", fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 16.sp, color = Ink)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    sizes.forEachIndexed { index, size ->
                        val active = index == selectedSize
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .height(66.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .then(
                                    if (active) Modifier.background(Brush.verticalGradient(listOf(Orange, OrangeDeep)))
                                    else Modifier.border(1.dp, Color(0xFFEFEFEF), RoundedCornerShape(14.dp))
                                )
                                .clickable { selectedSize = index },
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                size, fontFamily = Poppins, fontWeight = FontWeight.Medium, fontSize = 20.sp,
                                color = if (active) Color.White else Color(0xFFE0E0E0)
                            )
                            Text(
                                "OZ", fontFamily = Poppins, fontSize = 13.sp,
                                color = if (active) Color.White else Color(0xFFE0E0E0)
                            )
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text("Description", fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 15.sp, color = Ink)
                Spacer(Modifier.height(6.dp))
                Text(
                    product.description,
                    fontFamily = Poppins, fontSize = 13.sp, lineHeight = 20.sp, color = Gray
                )
                Spacer(Modifier.height(20.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Teal)
                        .clickable { onAddToCart(product, quantity) },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Outlined.ShoppingBasket, null, tint = Color.White, modifier = Modifier.size(26.dp))
                    Spacer(Modifier.width(10.dp))
                    Text("Add to cart", color = Color.White, fontFamily = Poppins, fontSize = 20.sp)
                }
            }
        }
    }
}

@Composable
private fun Thumb(imageRes: Int, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 14.dp, bottomStart = 14.dp))
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp)
        )
    }
}

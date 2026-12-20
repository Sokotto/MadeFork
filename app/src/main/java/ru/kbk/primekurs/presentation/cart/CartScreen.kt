package ru.kbk.primekurs.presentation.cart

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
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
import ru.kbk.primekurs.domain.model.CartItem
import ru.kbk.primekurs.domain.model.Cafe
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.ui.theme.*

private val rowTints = listOf(Color(0xFFE2E6F8), Color(0xFFF0DFD0), Color(0xFFFDECE8))

@Composable
fun CartScreen(
    chrome: ChromeActions,
    items: List<CartItem>,
    subtotal: Double,
    pickupCafe: Cafe?,
    onQuantity: (CartItem, Int) -> Unit,
    onRemove: (CartItem) -> Unit,
    onChoosePickup: () -> Unit,
    onCheckout: () -> Unit
) {
    var promoApplied by remember { mutableStateOf(false) }

    AppFrame(selectedTab = null, onTab = chrome.onTab) {
        AppTopBar("My Order", chrome.onBack, chrome.cartCount, chrome.onCart, chrome.onAvatar)
        if (items.isEmpty()) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                CenteredHint("Your cart is empty.\nAdd something tasty from the home screen!")
            }
        } else {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
            ) {
                Spacer(Modifier.height(4.dp))
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items.forEachIndexed { index, item ->
                        key(item.product.id) {
                            SwipeCartRow(
                                item = item,
                                tint = rowTints[index % rowTints.size],
                                onQuantity = { delta -> onQuantity(item, delta) },
                                onRemove = { onRemove(item) }
                            )
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                if (!promoApplied) {
                    Row(
                        modifier = Modifier.clickable { promoApplied = true },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Apply promocode", color = PriceRed, fontFamily = Inter, fontSize = 14.sp)
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = PriceRed, modifier = Modifier.size(18.dp))
                    }
                } else {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(42.dp)
                            .background(Color(0xFFE2E3E6), RoundedCornerShape(10.dp))
                            .padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("CREDE2023", color = Teal, fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 14.sp, modifier = Modifier.weight(1f))
                        Icon(Icons.Filled.Check, null, tint = Teal)
                    }
                }
                Spacer(Modifier.height(14.dp))
                // Точка самовывоза
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White, RoundedCornerShape(12.dp))
                        .clickable(onClick = onChoosePickup)
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("Pickup point", fontFamily = Poppins, fontSize = 11.sp, color = Gray)
                        Text(
                            pickupCafe?.name ?: "Choose a cafe",
                            fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 14.sp, color = Ink
                        )
                        if (pickupCafe != null) {
                            Text(pickupCafe.address, fontFamily = Poppins, fontSize = 11.sp, color = Gray)
                        }
                    }
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = Gray)
                }
                Spacer(Modifier.height(22.dp))
                SummaryRow("Subtotal", formatPrice(subtotal))
                Spacer(Modifier.height(10.dp))
                SummaryRow("Pickup", "Free", valueColor = Color(0xFF0A8F4B))
                Spacer(Modifier.height(10.dp))
                Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFD9D9DC)))
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Total", fontFamily = Inter, fontSize = 22.sp, color = Ink, modifier = Modifier.weight(1f))
                    Text(formatPrice(subtotal), fontFamily = Inter, fontSize = 22.sp, color = Ink)
                }
                Spacer(Modifier.height(16.dp))
            }
            PrimaryButton(
                text = "Checkout",
                onClick = onCheckout,
                container = Teal,
                shape = RoundedCornerShape(18.dp),
                height = 58.dp,
                fontSize = 20,
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .padding(top = 6.dp, bottom = 14.dp)
                    .navigationBarsPadding()
            )
        }
    }
}

@Composable
private fun SummaryRow(label: String, value: String, valueColor: Color = Ink) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, fontFamily = Inter, fontSize = 14.sp, color = Ink, modifier = Modifier.weight(1f))
        Text(value, fontFamily = Inter, fontSize = 14.sp, color = valueColor)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SwipeCartRow(
    item: CartItem,
    tint: Color,
    onQuantity: (Int) -> Unit,
    onRemove: () -> Unit
) {
    val state = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart) {
                onRemove()
                true
            } else {
                false
            }
        }
    )
    SwipeToDismissBox(
        state = state,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF44B4B), RoundedCornerShape(12.dp))
                    .padding(end = 24.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(Icons.Filled.Delete, null, tint = Color.White)
            }
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(82.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.White),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .width(76.dp)
                    .fillMaxHeight()
                    .background(tint),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(item.product.imageRes),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp)
                )
            }
            Column(modifier = Modifier.weight(1f).padding(start = 14.dp)) {
                Text(
                    item.product.name,
                    fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 15.sp, color = Ink, maxLines = 1
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    formatPrice(item.product.price * item.quantity),
                    fontFamily = Poppins, fontWeight = FontWeight.Medium, fontSize = 14.sp, color = PriceRed
                )
            }
            Row(
                modifier = Modifier
                    .padding(end = 12.dp)
                    .background(Color(0xFFEDEDEE), RoundedCornerShape(10.dp))
                    .padding(horizontal = 6.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Filled.Remove, null, tint = Ink,
                    modifier = Modifier.size(20.dp).clickable { onQuantity(-1) }
                )
                Text(
                    item.quantity.toString(),
                    fontFamily = Inter, fontSize = 15.sp, color = Ink,
                    modifier = Modifier.padding(horizontal = 14.dp)
                )
                Icon(
                    Icons.Filled.Add, null, tint = Ink,
                    modifier = Modifier.size(20.dp).clickable { onQuantity(1) }
                )
            }
        }
    }
}

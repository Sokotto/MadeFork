package ru.kbk.primekurs.presentation.payment

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.domain.repository.FoodRepository
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.presentation.onboarding.AppScreen
import ru.kbk.primekurs.ui.theme.*

@Composable
fun PaymentMethodScreen(
    chrome: ChromeActions,
    selectedId: String?,
    cartTotal: Double,
    onSelect: (String) -> Unit,
    onPaid: () -> Unit
) {
    var showSuccess by remember { mutableStateOf(false) }

    AppFrame(selectedTab = AppScreen.HOME, onTab = chrome.onTab, headerHeight = 260.dp) {
        AppTopBar("Payment", chrome.onBack, chrome.cartCount, chrome.onCart, chrome.onAvatar, onOrange = true)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 110.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Credit Cards", fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 20.sp, color = Ink, modifier = Modifier.weight(1f))
                Box(
                    modifier = Modifier.size(36.dp).background(Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Add, null, tint = Ink, modifier = Modifier.size(22.dp))
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                FakeCard(
                    number = "7741  6588  2123  6644",
                    holder = "JORDAN\nWATSON",
                    expiry = "12/25",
                    brush = Brush.linearGradient(listOf(Color(0xFF2A3135), Color(0xFF1C2226)))
                )
                FakeCard(
                    number = "3341  6588  2123  1234",
                    holder = "JORDAN\nBLACK",
                    expiry = "09/27",
                    brush = Brush.linearGradient(listOf(Color(0xFF2F8C86), Color(0xFF1F7570)))
                )
            }
            Spacer(Modifier.height(18.dp))
            Text(
                "Other option",
                fontFamily = Inter, fontSize = 15.sp, color = Ink,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            Spacer(Modifier.height(10.dp))
            Column(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FoodRepository.paymentOptions.forEach { option ->
                    val selected = option.id == selectedId
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.White, RoundedCornerShape(16.dp))
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onSelect(option.id) }
                            .padding(horizontal = 18.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Image(
                                painter = painterResource(option.imageRes),
                                contentDescription = option.id,
                                modifier = Modifier.height(26.dp)
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(option.balance, fontFamily = Poppins, fontSize = 12.sp, color = Color(0xFF8C93A8))
                        }
                        if (selected) {
                            Icon(Icons.Filled.CheckCircle, null, tint = Orange, modifier = Modifier.size(28.dp))
                        } else {
                            Box(Modifier.size(26.dp).border(1.dp, Color(0xFFD9D9DC), CircleShape))
                        }
                    }
                }
            }
            Spacer(Modifier.height(18.dp))
            PrimaryButton(
                text = "Pay ${formatPrice(cartTotal)}",
                onClick = { showSuccess = true },
                container = Teal,
                shape = RoundedCornerShape(16.dp),
                height = 54.dp,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }
    }

    if (showSuccess) {
        SuccessDialog(
            title = "Congratulations!!",
            message = "Your order has been placed.\nThis is a demo — no real payment was made.",
            onDismiss = {
                showSuccess = false
                onPaid()
            }
        )
    }
}

@Composable
private fun FakeCard(number: String, holder: String, expiry: String, brush: Brush) {
    Box(
        modifier = Modifier
            .size(width = 250.dp, height = 156.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(brush)
            .drawBehind {
                drawCircle(Color.White.copy(alpha = 0.07f), radius = size.height * 0.55f, center = Offset(size.width * 0.25f, 0f))
                drawCircle(Color.White.copy(alpha = 0.07f), radius = size.height * 0.5f, center = Offset(size.width * 0.9f, size.height * 0.95f))
            }
            .padding(18.dp)
    ) {
        Text(
            "VISA",
            color = Color.White,
            fontFamily = Poppins,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic,
            fontSize = 22.sp,
            modifier = Modifier.align(Alignment.TopStart)
        )
        Text(
            number,
            color = Color.White,
            fontFamily = Inter,
            fontWeight = FontWeight.Medium,
            fontSize = 15.sp,
            modifier = Modifier.align(Alignment.CenterStart).padding(top = 8.dp)
        )
        Text(
            holder,
            color = Color.White,
            fontFamily = Inter,
            fontSize = 9.sp,
            lineHeight = 12.sp,
            modifier = Modifier.align(Alignment.BottomStart)
        )
        Column(modifier = Modifier.align(Alignment.BottomEnd).padding(end = 30.dp)) {
            Text("EXP. END", color = Color.White, fontFamily = Inter, fontSize = 8.sp)
            Text(expiry, color = Color.White, fontFamily = Inter, fontSize = 10.sp)
        }
    }
}

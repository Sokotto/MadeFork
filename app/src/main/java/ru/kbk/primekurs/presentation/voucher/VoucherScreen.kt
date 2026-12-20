package ru.kbk.primekurs.presentation.voucher

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.R
import ru.kbk.primekurs.domain.model.Voucher
import ru.kbk.primekurs.domain.repository.FoodRepository
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.ui.theme.*

@Composable
fun VoucherScreen(chrome: ChromeActions) {
    AppFrame(selectedTab = null, onTab = chrome.onTab) {
        AppTopBar("All Offer", chrome.onBack, chrome.cartCount, chrome.onCart, chrome.onAvatar)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp)
                .navigationBarsPadding()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(136.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Brush.linearGradient(listOf(TealLight, TealDark)))
            ) {
                Image(
                    painter = painterResource(R.drawable.banner_gelato),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .fillMaxHeight()
                        .width(130.dp)
                )
                Column(Modifier.padding(start = 24.dp, top = 22.dp)) {
                    Text("50% Off", color = Color.White, fontFamily = Poppins, fontSize = 13.sp)
                    Text(
                        "Make Your\nFirst Order\nHere 23",
                        color = Color.White, fontFamily = Poppins, fontWeight = FontWeight.SemiBold,
                        fontSize = 22.sp, lineHeight = 26.sp
                    )
                }
            }
            Spacer(Modifier.height(18.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(142.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Brush.linearGradient(listOf(Color(0xFFE8453C), Color(0xFFF4A340))))
            ) {
                Text(
                    "Free Delivery",
                    color = Color(0xFFE8453C),
                    fontFamily = Poppins,
                    fontWeight = FontWeight.Medium,
                    fontSize = 15.sp,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .background(Color.White, RoundedCornerShape(bottomStart = 16.dp))
                        .padding(horizontal = 18.dp, vertical = 8.dp)
                )
                Column(Modifier.padding(start = 22.dp, top = 22.dp)) {
                    Text("Discount 50", color = Color.White, fontFamily = Poppins, fontSize = 14.sp)
                    Text("50%", color = Color.White, fontFamily = Poppins, fontWeight = FontWeight.Bold, fontSize = 44.sp, lineHeight = 48.sp)
                    Text("All Asian Foodie", color = Color.White, fontFamily = Poppins, fontWeight = FontWeight.Medium, fontSize = 20.sp)
                }
            }
            Spacer(Modifier.height(18.dp))
            Text("Vouchers", fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 16.sp, color = Ink)
            Spacer(Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                FoodRepository.vouchers.chunked(2).forEach { pair ->
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        pair.forEach { VoucherTicket(it, Modifier.weight(1f)) }
                    }
                }
            }
        }
    }
}

@Composable
private fun VoucherTicket(voucher: Voucher, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(Color.White, RoundedCornerShape(12.dp))
            .drawBehind {
                val r = 7.dp.toPx()
                val y = size.height * 0.64f
                drawCircle(ScreenBg, radius = r, center = Offset(0f, y))
                drawCircle(ScreenBg, radius = r, center = Offset(size.width, y))
            }
            .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(voucher.title, fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 13.sp, color = Color(0xFF444444))
                Text(voucher.subtitle, fontFamily = Inter, fontSize = 11.sp, color = Gray)
            }
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(Color(0xFFFFF1E0), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(painterResource(R.drawable.ic_gift), null, Modifier.size(34.dp))
            }
        }
        Spacer(Modifier.height(10.dp))
        Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFEFEFEF)))
        Spacer(Modifier.height(6.dp))
        Text(
            "**Term and Conditions Apply",
            fontFamily = Inter, fontStyle = FontStyle.Italic, fontSize = 8.sp, color = GrayLight
        )
    }
}

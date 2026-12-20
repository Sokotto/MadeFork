package ru.kbk.primekurs.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.domain.model.Product
import ru.kbk.primekurs.ui.theme.*

@Composable
fun ProductGridCard(
    product: Product,
    onClick: () -> Unit,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .shadow(4.dp, RoundedCornerShape(18.dp), clip = false, ambientColor = Color(0x22000000))
            .background(Color.White, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(10.dp))
        Image(
            painter = painterResource(product.imageRes),
            contentDescription = product.name,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .height(104.dp)
                .fillMaxWidth()
                .padding(horizontal = 14.dp)
        )
        Spacer(Modifier.height(6.dp))
        Text(
            product.name,
            fontFamily = Inter,
            fontWeight = FontWeight.Medium,
            fontSize = 15.sp,
            color = Ink,
            textAlign = TextAlign.Center,
            maxLines = 1
        )
        MerchantLine(product.merchant)
        Text(
            formatPrice(product.price),
            fontFamily = Poppins,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            color = PriceRed
        )
        Spacer(Modifier.height(10.dp))
        AddToCartButton(onClick = onAdd)
    }
}

@Composable
fun PopularRow(product: Product, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(14.dp))
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(product.imageRes),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(76.dp)
        )
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(product.name, fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 16.sp, color = Ink, maxLines = 1)
            Spacer(Modifier.height(2.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                repeat(4) { Icon(Icons.Outlined.StarBorder, null, tint = Orange, modifier = Modifier.size(11.dp)) }
                Spacer(Modifier.width(4.dp))
                Text("${product.rating} Rating", fontFamily = Poppins, fontSize = 9.sp, color = Orange)
            }
            Spacer(Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.LocationOn, null, tint = Gray, modifier = Modifier.size(12.dp))
                Spacer(Modifier.width(3.dp))
                Text(product.distance, fontFamily = Poppins, fontSize = 9.sp, color = Gray)
                Spacer(Modifier.weight(1f))
                Text(formatPrice(product.price), fontFamily = Poppins, fontWeight = FontWeight.Medium, fontSize = 14.sp, color = PriceRed)
            }
        }
        Column(modifier = Modifier.height(76.dp), verticalArrangement = Arrangement.Top) {
            Icon(Icons.Outlined.BookmarkBorder, null, tint = GrayLight, modifier = Modifier.size(20.dp))
        }
    }
}

package ru.kbk.primekurs.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.ShoppingBasket
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.R
import ru.kbk.primekurs.presentation.onboarding.AppScreen
import ru.kbk.primekurs.ui.theme.*
import java.util.Locale

fun formatPrice(value: Double): String = "₱" + String.format(Locale.US, "%.2f", value)
fun formatDollar(value: Double): String = "$" + String.format(Locale.US, "%.2f", value)

// логотип
@Composable
fun MadeForkLogo(
    modifier: Modifier = Modifier,
    scale: Float = 1f,
    markColor: Color = Orange,
    taglineColor: Color = TaglineCyan,
    showTagline: Boolean = true
) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            painter = painterResource(R.drawable.ic_logo_mark),
            contentDescription = null,
            tint = markColor,
            modifier = Modifier.size(width = (110 * scale).dp, height = (114 * scale).dp)
        )
        Spacer(Modifier.height((10 * scale).dp))
        Text(
            text = "MadeFork",
            color = markColor,
            fontFamily = ProstoOne,
            fontSize = (32 * scale).sp
        )
        if (showTagline) {
            Text(
                text = "Food Restaurant",
                color = taglineColor,
                fontFamily = Poppins,
                fontSize = (14 * scale).sp
            )
        }
    }
}

// шапка
@Composable
fun SquareIconButton(
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    container: Color = Color.White,
    tint: Color = Ink,
    size: Dp = 40.dp
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(12.dp))
            .background(container)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(20.dp))
    }
}

@Composable
fun AvatarImage(modifier: Modifier = Modifier, size: Dp = 40.dp, corner: Dp = 12.dp, onClick: (() -> Unit)? = null) {
    Image(
        painter = painterResource(R.drawable.avatar),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(corner))
            .let { if (onClick != null) it.clickable(onClick = onClick) else it }
    )
}

@Composable
fun CartIconButton(cartCount: Int, onClick: () -> Unit, onOrange: Boolean = false) {
    Box {
        SquareIconButton(
            icon = Icons.Outlined.ShoppingCart,
            onClick = onClick,
            container = if (onOrange) Color.White.copy(alpha = 0.35f) else Color.White
        )
        if (cartCount > 0) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 4.dp, y = (-4).dp)
                    .size(18.dp)
                    .background(SuccessGreen, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = cartCount.toString(),
                    color = Color.White,
                    fontSize = 9.sp,
                    fontFamily = Poppins,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun AppTopBar(
    title: String,
    onBack: () -> Unit,
    cartCount: Int,
    onCart: () -> Unit,
    onAvatar: () -> Unit,
    modifier: Modifier = Modifier,
    onOrange: Boolean = false
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SquareIconButton(
            icon = Icons.AutoMirrored.Filled.ArrowBack,
            onClick = onBack,
            container = if (onOrange) Color.White.copy(alpha = 0.35f) else Color.White
        )
        Spacer(Modifier.width(14.dp))
        Text(text = title, fontFamily = Poppins, fontWeight = FontWeight.Medium, fontSize = 14.sp, color = Ink)
        Spacer(Modifier.weight(1f))
        CartIconButton(cartCount = cartCount, onClick = onCart, onOrange = onOrange)
        Spacer(Modifier.width(12.dp))
        AvatarImage(onClick = onAvatar)
    }
}

// фон и каркас
@Composable
fun OrangeHeader(height: Dp, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp))
            .background(Orange)
            .drawBehind {
                drawCircle(
                    color = OrangeLight,
                    radius = size.width * 0.7f,
                    center = Offset(size.width * 0.95f, -size.width * 0.15f)
                )
            }
    )
}

@Composable
fun AppFrame(
    selectedTab: AppScreen?,
    onTab: (AppScreen) -> Unit,
    modifier: Modifier = Modifier,
    headerHeight: Dp? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(modifier = modifier.fillMaxSize().background(ScreenBg)) {
        if (headerHeight != null) OrangeHeader(height = headerHeight)
        Column(modifier = Modifier.fillMaxSize(), content = content)
        if (selectedTab != null) {
            BottomNavBar(
                selected = selectedTab,
                onSelect = onTab,
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}

// нижнее меню
private data class NavItem(val screen: AppScreen, val icon: ImageVector, val label: String)

private val navItems = listOf(
    NavItem(AppScreen.HOME, Icons.Outlined.Home, "Home"),
    NavItem(AppScreen.CART, Icons.Outlined.ShoppingBag, "Order"),
    NavItem(AppScreen.CHAT, Icons.Outlined.ChatBubbleOutline, "Chat"),
    NavItem(AppScreen.PROFILE, Icons.Outlined.PersonOutline, "Profile")
)

@Composable
fun BottomNavBar(selected: AppScreen, onSelect: (AppScreen) -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 14.dp)
            .fillMaxWidth()
            .shadow(10.dp, RoundedCornerShape(26.dp), clip = false)
            .background(Color.White, RoundedCornerShape(26.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        navItems.forEach { item ->
            val active = item.screen == selected
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(if (active) Orange else Color.Transparent)
                    .clickable { onSelect(item.screen) }
                    .padding(horizontal = if (active) 16.dp else 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = item.label,
                    tint = if (active) Color.White else Ink,
                    modifier = Modifier.size(26.dp)
                )
                if (active) {
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = item.label,
                        color = Color.White,
                        fontFamily = Poppins,
                        fontWeight = FontWeight.Medium,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}

// кнопки и поля
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    container: Color = Orange,
    contentColor: Color = Color.White,
    shape: Shape = CircleShape,
    height: Dp = 50.dp,
    fontSize: Int = 16,
    enabled: Boolean = true
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(shape)
            .background(if (enabled) container else container.copy(alpha = 0.5f))
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = contentColor,
            fontFamily = Inter,
            fontWeight = FontWeight.Medium,
            fontSize = fontSize.sp
        )
    }
}

private class CartTabShape : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val r = with(density) { 14.dp.toPx() }
        val flare = with(density) { 12.dp.toPx() }
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(0f, h)
            quadraticTo(flare, h, flare, h - flare)
            lineTo(flare, r)
            arcTo(Rect(flare, 0f, flare + 2 * r, 2 * r), 180f, 90f, false)
            lineTo(w - flare - r, 0f)
            arcTo(Rect(w - flare - 2 * r, 0f, w - flare, 2 * r), 270f, 90f, false)
            lineTo(w - flare, h - flare)
            quadraticTo(w - flare, h, w, h)
            close()
        }
        return Outline.Generic(path)
    }
}

@Composable
fun AddToCartButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(44.dp)
            .clip(CartTabShape())
            .background(Teal)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.ShoppingBasket, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text("Add to cart", color = Color.White, fontFamily = Poppins, fontWeight = FontWeight.Medium, fontSize = 13.sp)
        }
    }
}

@Composable
fun SearchBar(
    hint: String,
    modifier: Modifier = Modifier,
    value: String = "",
    onValueChange: (String) -> Unit = {},
    leadingIcon: Boolean = false
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .background(Color.White, RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (leadingIcon) {
            Icon(Icons.Filled.Search, null, tint = Teal, modifier = Modifier.size(22.dp))
            Spacer(Modifier.width(10.dp))
        }
        Box(modifier = Modifier.weight(1f)) {
            if (value.isEmpty()) {
                Text(hint, color = Color(0xFFC7C7CC), fontFamily = Poppins, fontSize = 12.sp)
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = androidx.compose.ui.text.TextStyle(fontFamily = Poppins, fontSize = 13.sp, color = Ink),
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (!leadingIcon) {
            Icon(Icons.Filled.Search, null, tint = Ink, modifier = Modifier.size(22.dp))
        }
    }
}

@Composable
fun MerchantLine(name: String, modifier: Modifier = Modifier, fontSize: Int = 11, textColor: Color = Gray) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Text(name, color = textColor, fontFamily = Poppins, fontSize = fontSize.sp)
        Spacer(Modifier.width(4.dp))
        Icon(Icons.Filled.Verified, null, tint = Teal, modifier = Modifier.size((fontSize + 2).dp))
    }
}

@Composable
fun ScreenTitle(text: String, modifier: Modifier = Modifier, seeAll: (() -> Unit)? = null) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text, fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 18.sp, color = Ink)
        Spacer(Modifier.weight(1f))
        if (seeAll != null) {
            Text(
                "See All",
                color = Gray,
                fontFamily = Poppins,
                fontSize = 12.sp,
                modifier = Modifier.clickable(onClick = seeAll)
            )
        }
    }
}

@Composable
fun CenteredHint(text: String) {
    Text(text, color = Gray, fontFamily = Poppins, fontSize = 14.sp, textAlign = TextAlign.Center)
}

// общие действия экрана
class ChromeActions(
    val cartCount: Int,
    val onBack: () -> Unit,
    val onCart: () -> Unit,
    val onAvatar: () -> Unit,
    val onTab: (AppScreen) -> Unit
)

// диалог успеха
@Composable
fun SuccessDialog(title: String, message: String, onDismiss: () -> Unit) {
    androidx.compose.ui.window.Dialog(onDismissRequest = onDismiss) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(28.dp))
                    .padding(horizontal = 24.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Filled.Verified,
                    contentDescription = null,
                    tint = SuccessGreen,
                    modifier = Modifier.size(120.dp)
                )
                Spacer(Modifier.height(12.dp))
                Text(title, fontFamily = Poppins, fontWeight = FontWeight.Medium, fontSize = 24.sp, color = Ink)
                Spacer(Modifier.height(4.dp))
                Text(
                    message,
                    fontFamily = Poppins,
                    fontSize = 13.sp,
                    color = Gray,
                    textAlign = TextAlign.Center
                )
            }
            Spacer(Modifier.height(18.dp))
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.White, CircleShape)
                    .clickable(onClick = onDismiss),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Close, null, tint = Ink, modifier = Modifier.size(22.dp))
            }
        }
    }
}

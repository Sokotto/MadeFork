package ru.kbk.primekurs.presentation.filter

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.R
import ru.kbk.primekurs.domain.model.FilterState
import ru.kbk.primekurs.domain.model.SortOption
import ru.kbk.primekurs.presentation.components.*
import ru.kbk.primekurs.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterScreen(
    chrome: ChromeActions,
    filter: FilterState,
    resultCount: Int,
    onChange: ((FilterState) -> FilterState) -> Unit,
    onSearch: () -> Unit
) {
    AppFrame(selectedTab = null, onTab = chrome.onTab) {
        Box(modifier = Modifier.fillMaxSize().background(Color.White)) {
            Column(modifier = Modifier.fillMaxSize()) {
                AppTopBar("Filter", chrome.onBack, chrome.cartCount, chrome.onCart, chrome.onAvatar)
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp)
                ) {
                    SectionTitle("Sort By")
                    SortOption.values().forEach { option ->
                        SortRow(option.title, selected = filter.sort == option) {
                            onChange { it.copy(sort = option) }
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                    SectionTitle("Order type")
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(76.dp)
                            .background(Color(0xFFFFF6E8), RoundedCornerShape(12.dp))
                            .border(1.dp, Orange, RoundedCornerShape(12.dp))
                            .padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text("Pickup", fontFamily = Inter, fontSize = 14.sp, color = Ink)
                            Text("Free", fontFamily = Inter, fontSize = 11.sp, color = Gray)
                        }
                        Image(
                            painter = painterResource(R.drawable.ic_pickup_box),
                            contentDescription = null,
                            modifier = Modifier.size(56.dp)
                        )
                    }
                    Spacer(Modifier.height(18.dp))
                    SectionTitle("Price Range")
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(formatDollar(filter.priceMin.toDouble()), fontFamily = Inter, fontSize = 13.sp, color = Ink)
                        Text(formatDollar(filter.priceMax.toDouble()), fontFamily = Inter, fontSize = 13.sp, color = Ink)
                    }
                    RangeSlider(
                        value = filter.priceMin..filter.priceMax,
                        onValueChange = { range ->
                            onChange { it.copy(priceMin = range.start, priceMax = range.endInclusive) }
                        },
                        valueRange = 0f..125f,
                        colors = SliderDefaults.colors(
                            thumbColor = Color.White,
                            activeTrackColor = Orange,
                            inactiveTrackColor = Color(0xFFE6E6E6)
                        )
                    )
                    Spacer(Modifier.height(8.dp))
                    SectionTitle("Options")
                    ToggleRow("Pay by credit card", filter.payByCard) { v -> onChange { it.copy(payByCard = v) } }
                    ToggleRow("Discount Price", filter.discountPrice) { v -> onChange { it.copy(discountPrice = v) } }
                    ToggleRow("Pre Order", filter.preOrder) { v -> onChange { it.copy(preOrder = v) } }
                    Spacer(Modifier.height(16.dp))
                }
                PrimaryButton(
                    text = "Search ($resultCount)",
                    onClick = onSearch,
                    height = 54.dp,
                    modifier = Modifier
                        .padding(horizontal = 22.dp)
                        .padding(top = 8.dp, bottom = 12.dp)
                        .navigationBarsPadding()
                )
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text,
        fontFamily = Inter,
        fontWeight = FontWeight.Medium,
        fontSize = 18.sp,
        color = Ink,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

@Composable
private fun SortRow(title: String, selected: Boolean, onClick: () -> Unit) {
    Column(modifier = Modifier.clickable(onClick = onClick)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(42.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(title, fontFamily = Inter, fontSize = 13.sp, color = Ink, modifier = Modifier.weight(1f))
            Box(
                modifier = Modifier
                    .size(if (selected) 22.dp else 16.dp)
                    .then(
                        if (selected) Modifier.background(Orange.copy(alpha = 0.3f), CircleShape)
                        else Modifier.border(1.dp, Color(0xFFE0E0E0), CircleShape)
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (selected) Box(Modifier.size(14.dp).background(Orange, CircleShape))
            }
        }
        Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFEFEFEF)))
    }
}

@Composable
private fun ToggleRow(title: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(44.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, fontFamily = Inter, fontSize = 13.sp, color = Ink, modifier = Modifier.weight(1f))
        Switch(
            checked = checked,
            onCheckedChange = onChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color(0xFFFF9F0A),
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Color(0xFFD1D1D6),
                uncheckedBorderColor = Color.Transparent,
                checkedBorderColor = Color.Transparent
            )
        )
    }
}

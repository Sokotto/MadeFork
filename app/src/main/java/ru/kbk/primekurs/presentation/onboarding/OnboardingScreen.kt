package ru.kbk.primekurs.presentation.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.kbk.primekurs.domain.model.OnboardingPage
import ru.kbk.primekurs.presentation.components.MadeForkLogo
import ru.kbk.primekurs.presentation.components.PrimaryButton
import ru.kbk.primekurs.ui.theme.*

@Composable
fun OnboardingScreen(
    pages: List<OnboardingPage>,
    currentPage: Int,
    onNextClick: () -> Unit,
    onSkipClick: () -> Unit
) {
    val page = pages[currentPage]
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(TealLight, TealDark)))
            .drawBehind {
                val w = size.width
                val h = size.height
                drawCircle(Orange, radius = w * 0.66f, center = Offset(w * 0.5f, -w * 0.02f))
                drawCircle(OrangeLight, radius = w * 0.56f, center = Offset(w * 0.52f, -w * 0.05f))
                drawCircle(
                    Color(0xFFFFF1DD),
                    radius = w * 0.62f,
                    center = Offset(w * 0.0f, h * 0.0f),
                    style = Stroke(width = 2.dp.toPx())
                )
                if (currentPage == 0) {
                    drawCircle(Orange, radius = w * 0.85f, center = Offset(w * 0.5f, h * 0.62f + w * 0.85f))
                }
            }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(22.dp))
            MadeForkLogo(scale = 0.45f, markColor = Ink, showTagline = false)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                if (currentPage == 0) FirstPageHero(page.images) else DrinksHero(page.images)
            }
            Text(
                text = page.title,
                color = Ink,
                fontFamily = Inter,
                fontWeight = FontWeight.Medium,
                fontSize = 27.sp,
                lineHeight = 32.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 30.dp)
            )
            Spacer(Modifier.height(22.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                pages.indices.forEach { index ->
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(
                                if (index == currentPage) Ink else Color.Black.copy(alpha = 0.12f),
                                CircleShape
                            )
                    )
                }
            }
            Spacer(Modifier.height(22.dp))
            PrimaryButton(
                text = "Getting Start",
                onClick = onNextClick,
                container = Ink,
                modifier = Modifier.padding(horizontal = 40.dp),
                fontSize = 18
            )
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun PromoCard(imageRes: Int, width: Int, height: Int, rotation: Float, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .rotate(rotation)
            .size(width.dp, height.dp)
            .background(Color(0xFFDADADA), RoundedCornerShape(22.dp))
            .padding(8.dp)
    ) {
        Column(Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(16.dp))
                    .padding(6.dp)
            ) {
                Image(
                    painter = painterResource(imageRes),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize()
                )
            }
            Spacer(Modifier.height(8.dp))
            Box(
                Modifier
                    .padding(horizontal = 24.dp)
                    .fillMaxWidth()
                    .height(26.dp)
                    .background(Orange, RoundedCornerShape(12.dp))
            )
        }
    }
}

@Composable
private fun FirstPageHero(images: List<Int>) {
    Box(modifier = Modifier.fillMaxWidth().height(330.dp)) {
        PromoCard(
            images[1], 100, 120, 18f,
            Modifier.align(Alignment.CenterStart).offset(x = (-38).dp, y = 70.dp)
        )
        PromoCard(
            images[2], 110, 130, 8f,
            Modifier.align(Alignment.TopEnd).offset(x = 38.dp, y = (-6).dp)
        )
        PromoCard(
            images[0], 200, 250, -12f,
            Modifier.align(Alignment.Center).offset(x = (-6).dp, y = 20.dp)
        )
    }
}

@Composable
private fun DrinksHero(images: List<Int>) {
    Box(modifier = Modifier.fillMaxWidth().height(340.dp), contentAlignment = Alignment.Center) {
        Image(
            painter = painterResource(images[0]),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .height(300.dp)
                .offset(x = (-70).dp, y = (-6).dp)
                .rotate(-14f)
        )
        Image(
            painter = painterResource(images[1]),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .height(280.dp)
                .offset(x = 70.dp, y = 22.dp)
                .rotate(10f)
        )
    }
}

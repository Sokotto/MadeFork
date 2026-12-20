package ru.kbk.primekurs.presentation.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import ru.kbk.primekurs.presentation.components.MadeForkLogo
import ru.kbk.primekurs.ui.theme.TealDark
import ru.kbk.primekurs.ui.theme.TealLight

@Composable
fun SplashScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(TealLight, TealDark))),
        contentAlignment = Alignment.Center
    ) {
        MadeForkLogo()
    }
}

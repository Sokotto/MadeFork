package ru.kbk.primekurs.domain.model

import ru.kbk.primekurs.R

data class OnboardingPage(
    val title: String,
    val images: List<Int>,
    val isLastPage: Boolean = false
)

val onboardingPages = listOf(
    OnboardingPage(
        title = "After a good dinner one can forgive anybody, even one’s own relatives",
        images = listOf(R.drawable.drink_green, R.drawable.drink_red, R.drawable.drink_black),
        isLastPage = false
    ),
    OnboardingPage(
        title = "A recipe has no soul. You, as the cook, must bring the soul to the recipe",
        images = listOf(R.drawable.drink_teal, R.drawable.drink_purple),
        isLastPage = false
    ),
    OnboardingPage(
        title = "A recipe has no soul. You, as the cook, must bring the soul to the recipe",
        images = listOf(R.drawable.drink_red, R.drawable.drink_green),
        isLastPage = true
    )
)

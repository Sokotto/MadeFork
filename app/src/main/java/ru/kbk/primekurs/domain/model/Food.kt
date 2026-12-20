package ru.kbk.primekurs.domain.model

data class Category(val name: String, val iconRes: Int)

data class Product(
    val id: Int,
    val name: String,
    val merchant: String,
    val price: Double,
    val imageRes: Int,
    val description: String = "",
    val rating: Double = 4.3,
    val distance: String = "7.4km away"
)

data class CartItem(val product: Product, val quantity: Int)

data class HistoryItem(val name: String, val date: String, val price: Double, val imageRes: Int)

data class FavoriteItem(val id: Int, val name: String, val date: String, val price: Double, val imageRes: Int)

data class Voucher(val title: String, val subtitle: String)

data class Merchant(
    val name: String,
    val city: String,
    val date: String,
    val rewards: Int,
    val logoText: String,
    val logoColor: Long,
    val logoTextColor: Long,
    val images: List<Int>
)

data class Cafe(
    val id: Int,
    val name: String,
    val address: String,
    val distanceKm: Double,
    val rating: Double,
    val avgCheck: Int,
    val hours: String,
    val acceptsCards: Boolean,
    val hasDiscount: Boolean,
    val allowsPreOrder: Boolean
)

data class PaymentOption(val id: String, val imageRes: Int, val balance: String)

enum class SortOption(val title: String) {
    TOP_RATED("Top Rated"),
    NEAREST("Nearest Me"),
    HIGH_PRICE("High Price"),
    LOW_PRICE("Low Price")
}

data class FilterState(
    val sort: SortOption = SortOption.TOP_RATED,
    val priceMin: Float = 0f,
    val priceMax: Float = 125f,
    val payByCard: Boolean = true,
    val discountPrice: Boolean = true,
    val preOrder: Boolean = false
)

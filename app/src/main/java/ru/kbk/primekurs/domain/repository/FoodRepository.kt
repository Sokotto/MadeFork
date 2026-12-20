package ru.kbk.primekurs.domain.repository

import ru.kbk.primekurs.R
import ru.kbk.primekurs.domain.model.*

/** Тестовые данные. Позже заменим на чтение из Firestore. */
object FoodRepository {

    val categories = listOf(
        Category("Fruit", R.drawable.cat_fruit),
        Category("Burger", R.drawable.cat_burger),
        Category("Yogurt", R.drawable.cat_yogurt),
        Category("Cream", R.drawable.cat_cream),
        Category("Coffee", R.drawable.cat_drink)
    )

    private const val shakeText =
        "Butter Shake 3 is a sweet and fruity blend of orange, pineapple, and grapefruit juices. " +
            "It comes in a 59 oz bottle, which is enough to serve a family or a small gathering."

    val kiwiShake = Product(1, "Kiwi Shake II", "McZonald's", 98.0, R.drawable.food_kiwi, shakeText)
    val blueberryMaze = Product(2, "Blueberry Maze", "McZonald's", 98.0, R.drawable.food_blueberry, shakeText)
    val patsBurger = Product(3, "Pats Burger", "Zaanald's", 134.0, R.drawable.food_burger, shakeText)
    val berriesYogurt = Product(4, "Berries Yogurt", "McZonald's", 98.0, R.drawable.food_berries, shakeText)
    val butterShake = Product(5, "Butter Shake 3", "StarBackz", 98.0, R.drawable.drink_teal, shakeText, 4.2)
    val peachMango = Product(6, "Peach Mango", "McZonald's", 98.0, R.drawable.drink_purple, shakeText)
    val dessertFlavors = Product(7, "Dessert Flavors", "StarBackz", 158.0, R.drawable.tub_blue, shakeText)
    val naturallyFlavored = Product(8, "Naturally Flavored", "OwlEnergy", 108.0, R.drawable.drink_purple, shakeText)
    val regionalFlavors = Product(9, "Regional Flavors", "NiceeCire", 128.0, R.drawable.tub_orange, shakeText)
    val hudsonville = Product(10, "Hudsonville Creamery", "StarBackz", 248.0, R.drawable.drink_red, shakeText)
    val butterShakeRed = Product(11, "Butter Shake 3", "StarBackz", 98.0, R.drawable.drink_red, shakeText, 4.2)

    /** Главная: рекомендации. */
    val recommended = listOf(kiwiShake, blueberryMaze, patsBurger, berriesYogurt)

    /** Экран Category: горизонтальная подборка и список Popular. */
    val categoryRecommended = listOf(butterShakeRed, peachMango)
    val popular = listOf(dessertFlavors, naturallyFlavored, regionalFlavors, hudsonville)

    /** Корзина по умолчанию (как на макете "My Order"). */
    val initialCart = listOf(
        CartItem(dessertFlavors, 2),
        CartItem(naturallyFlavored, 1),
        CartItem(regionalFlavors, 1)
    )

    val vouchers = listOf(
        Voucher("Buy 1 Get 2", "50% OFF"),
        Voucher("HAPPY 12", "60% OFF"),
        Voucher("Buy 1 Get 1", "30% OFF"),
        Voucher("HOLIDAY 1", "20% OFF"),
        Voucher("\$231", "FREE Voucher"),
        Voucher("Buy 1 Get 2", "70% OFF")
    )

    val merchants = listOf(
        Merchant(
            "StarBackz", "Alaminos, Pang.", "April 04, 2022", 18, "SB", 0xFF1E7B4F, 0xFFFFFFFF,
            listOf(R.drawable.drink_teal, R.drawable.drink_purple)
        ),
        Merchant(
            "OwlEnergy", "Dagupan, Pang.", "July 08, 2022", 12, "OWL", 0xFFFFFFFF, 0xFF111111,
            listOf(R.drawable.drink_green, R.drawable.drink_red)
        ),
        Merchant(
            "NiceeCire", "Dagupan, Pang.", "July 08, 2022", 12, "NiCE", 0xFFF6D400, 0xFF111111,
            listOf(R.drawable.drink_black, R.drawable.drink_green)
        )
    )

    private val drinkImages = listOf(
        R.drawable.drink_purple, R.drawable.drink_red, R.drawable.drink_purple,
        R.drawable.drink_red, R.drawable.drink_purple, R.drawable.drink_red
    )

    val favorites = drinkImages.mapIndexed { i, img ->
        FavoriteItem(i, "Wintermelon Milk Tea", "Feb 03, 2023", 3.5, img)
    }
    val initialFavoriteIds = listOf(1, 2, 3, 4, 5)

    val history = listOf(
        HistoryItem("Classic Milk Tea", "Feb 03, 2023", 3.5, R.drawable.drink_teal),
        HistoryItem("Wintermelon Milk Tea", "Feb 03, 2023", 3.5, R.drawable.drink_purple),
        HistoryItem("Brown Sugar Milk Tea", "Feb 03, 2023", 3.5, R.drawable.drink_red),
        HistoryItem("Matcha Milk Tea", "Feb 03, 2023", 3.5, R.drawable.drink_black),
        HistoryItem("Earl Grey Milk Tea", "Feb 03, 2023", 3.5, R.drawable.drink_teal),
        HistoryItem("Taro Milk Tea", "Feb 03, 2023", 3.5, R.drawable.drink_green),
        HistoryItem("Thai Milk Tea", "Feb 03, 2023", 3.5, R.drawable.drink_red),
        HistoryItem("Thai Milk Tea", "Feb 03, 2023", 3.5, R.drawable.drink_red),
        HistoryItem("Thai Milk Tea", "Feb 03, 2023", 3.5, R.drawable.drink_red)
    )

    val paymentOptions = listOf(
        PaymentOption("apple", R.drawable.pay_applepay, "Balance: \$1,340"),
        PaymentOption("paypal", R.drawable.pay_paypal, "Balance: \$3,340"),
        PaymentOption("gcash", R.drawable.pay_gcash, "Balance: \$3,340")
    )

    /** Условные адреса кафе для экрана результатов поиска (Pickup). */
    val cafes = listOf(
        Cafe(1, "MadeFork Central", "12 Main Street, Downtown", 0.4, 4.9, 18, "08:00 – 22:00", true, true, true),
        Cafe(2, "MadeFork Riverside", "87 River Road, Riverside", 1.1, 4.8, 32, "09:00 – 23:00", true, true, true),
        Cafe(3, "MadeFork Park Plaza", "5 Park Avenue, Green District", 1.6, 4.7, 45, "08:00 – 21:00", true, true, false),
        Cafe(4, "MadeFork Old Town", "23 Baker Street, Old Town", 2.3, 4.6, 60, "10:00 – 22:00", true, true, true),
        Cafe(5, "MadeFork Station", "1 Station Square", 2.9, 4.5, 25, "07:00 – 20:00", true, false, false),
        Cafe(6, "MadeFork Harbor", "140 Harbor Way, Seaside", 3.8, 4.4, 85, "11:00 – 00:00", true, true, true),
        Cafe(7, "MadeFork University", "9 Campus Drive, University Quarter", 4.2, 4.3, 14, "08:00 – 19:00", false, true, false),
        Cafe(8, "MadeFork Skyline Mall", "300 Sunset Boulevard, Level 2", 5.0, 4.2, 110, "10:00 – 22:00", true, true, true)
    )
}

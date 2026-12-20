package ru.kbk.primekurs.presentation.onboarding

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ru.kbk.primekurs.domain.model.*
import ru.kbk.primekurs.domain.repository.AuthFirebaseRepository
import ru.kbk.primekurs.domain.repository.AuthRepository
import ru.kbk.primekurs.domain.repository.FoodRepository
import kotlin.time.Duration.Companion.milliseconds

enum class AppScreen {
    SPLASH, ONBOARDING,
    LOGIN, SIGN_UP, FORGOT_PASSWORD, OTP,
    HOME, CATEGORY, PRODUCT, NEARBY, FILTER, CAFES,
    CART, PAYMENT, VOUCHERS, FAVORITES, HISTORY,
    PROFILE, EDIT_PROFILE, ABOUT, CHAT
}

class MainViewModel : ViewModel() {

    private val authRepository: AuthRepository = AuthFirebaseRepository()

    // навигация
    var currentScreen by mutableStateOf(AppScreen.SPLASH)
        private set

    private val backStack = mutableListOf<AppScreen>()

    val canGoBack: Boolean
        get() = backStack.isNotEmpty() || currentScreen !in rootScreens

    private val rootScreens = setOf(AppScreen.SPLASH, AppScreen.ONBOARDING, AppScreen.LOGIN, AppScreen.HOME)

    fun navigate(screen: AppScreen) {
        if (screen == currentScreen) return
        backStack.add(currentScreen)
        currentScreen = screen
    }

    fun navigateRoot(screen: AppScreen) {
        backStack.clear()
        currentScreen = screen
    }

    fun returnToCart() {
        if (AppScreen.CART in backStack) {
            while (currentScreen != AppScreen.CART && backStack.isNotEmpty()) {
                currentScreen = backStack.removeAt(backStack.lastIndex)
            }
        } else {
            navigate(AppScreen.CART)
        }
    }

    fun back() {
        if (backStack.isNotEmpty()) {
            currentScreen = backStack.removeAt(backStack.lastIndex)
        } else if (currentScreen != AppScreen.HOME && currentScreen !in rootScreens) {
            currentScreen = AppScreen.HOME
        }
    }

    // онбординг
    var currentPageIndex by mutableIntStateOf(0)
        private set

    init {
        viewModelScope.launch {
            delay(3000.milliseconds)
            if (currentScreen == AppScreen.SPLASH) currentScreen = AppScreen.ONBOARDING
        }
    }

    fun nextPage() {
        if (currentPageIndex < onboardingPages.lastIndex) {
            currentPageIndex++
        } else {
            finishOnboarding()
        }
    }

    fun skipOnboarding() = finishOnboarding()

    private fun finishOnboarding() = navigateRoot(AppScreen.LOGIN)

    // авторизация
    var currentUser by mutableStateOf<User?>(null)
        private set
    var authError by mutableStateOf<String?>(null)
        private set
    var isLoading by mutableStateOf(false)
        private set

    fun clearAuthError() {
        authError = null
    }

    fun login(userName: String, password: String) {
        viewModelScope.launch {
            isLoading = true
            authRepository.login(userName, password)
                .onSuccess {
                    currentUser = it
                    authError = null
                    navigateRoot(AppScreen.HOME)
                }
                .onFailure { authError = it.message }
            isLoading = false
        }
    }

    fun register(name: String, userName: String, password: String) {
        viewModelScope.launch {
            isLoading = true
            authRepository.register(
                email = userName, password = password, userName = userName, fullName = name, phone = ""
            )
                .onSuccess {
                    currentUser = it
                    authError = null
                    navigateRoot(AppScreen.HOME)
                }
                .onFailure { authError = it.message }
            isLoading = false
        }
    }

    fun logout() {
        authRepository.logout()
        currentUser = null
        navigateRoot(AppScreen.LOGIN)
    }

    // товары и корзина
    var selectedProduct by mutableStateOf(FoodRepository.butterShake)
        private set

    fun openProduct(product: Product) {
        selectedProduct = product
        navigate(AppScreen.PRODUCT)
    }

    val cart = mutableStateListOf<CartItem>().apply { addAll(FoodRepository.initialCart) }

    val cartCount: Int
        get() = cart.sumOf { it.quantity }

    val subtotal: Double
        get() = cart.sumOf { it.product.price * it.quantity }

    fun addToCart(product: Product, quantity: Int = 1) {
        val index = cart.indexOfFirst { it.product.id == product.id }
        if (index >= 0) {
            cart[index] = cart[index].copy(quantity = cart[index].quantity + quantity)
        } else {
            cart.add(CartItem(product, quantity))
        }
    }

    fun changeQuantity(item: CartItem, delta: Int) {
        val index = cart.indexOfFirst { it.product.id == item.product.id }
        if (index < 0) return
        val newQty = cart[index].quantity + delta
        if (newQty <= 0) cart.removeAt(index) else cart[index] = cart[index].copy(quantity = newQty)
    }

    fun removeFromCart(item: CartItem) {
        cart.removeAll { it.product.id == item.product.id }
    }

    fun clearCart() = cart.clear()

    // избранное
    val favoriteIds = mutableStateListOf<Int>().apply { addAll(FoodRepository.initialFavoriteIds) }

    fun toggleFavorite(id: Int) {
        if (!favoriteIds.remove(id)) favoriteIds.add(id)
    }

    // фильтр и поиск кафе
    var filter by mutableStateOf(FilterState())
        private set

    fun updateFilter(transform: (FilterState) -> FilterState) {
        filter = transform(filter)
    }

    val filteredCafes: List<Cafe>
        get() {
            val f = filter
            val list = FoodRepository.cafes.filter { cafe ->
                cafe.avgCheck >= f.priceMin && cafe.avgCheck <= f.priceMax &&
                    (!f.payByCard || cafe.acceptsCards) &&
                    (!f.discountPrice || cafe.hasDiscount) &&
                    (!f.preOrder || cafe.allowsPreOrder)
            }
            return when (f.sort) {
                SortOption.TOP_RATED -> list.sortedByDescending { it.rating }
                SortOption.NEAREST -> list.sortedBy { it.distanceKm }
                SortOption.HIGH_PRICE -> list.sortedByDescending { it.avgCheck }
                SortOption.LOW_PRICE -> list.sortedBy { it.avgCheck }
            }
        }

    var selectedCafe by mutableStateOf<Cafe?>(null)
        private set

    fun selectCafe(cafe: Cafe) {
        selectedCafe = cafe
    }

    // плата
    var selectedPayment by mutableStateOf<String?>(null)
        private set

    fun selectPayment(id: String) {
        selectedPayment = id
    }
}

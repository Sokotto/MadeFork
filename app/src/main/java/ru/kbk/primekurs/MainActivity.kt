package ru.kbk.primekurs

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import ru.kbk.primekurs.domain.model.onboardingPages
import ru.kbk.primekurs.presentation.auth.ForgotPasswordScreen
import ru.kbk.primekurs.presentation.auth.LoginScreen
import ru.kbk.primekurs.presentation.auth.OtpScreen
import ru.kbk.primekurs.presentation.auth.SignUpScreen
import ru.kbk.primekurs.presentation.cart.CartScreen
import ru.kbk.primekurs.presentation.category.CategoryScreen
import ru.kbk.primekurs.presentation.chat.ChatScreen
import ru.kbk.primekurs.presentation.components.ChromeActions
import ru.kbk.primekurs.presentation.favorite.FavoriteScreen
import ru.kbk.primekurs.presentation.filter.CafesScreen
import ru.kbk.primekurs.presentation.filter.FilterScreen
import ru.kbk.primekurs.presentation.history.OrderHistoryScreen
import ru.kbk.primekurs.presentation.home.HomeScreen
import ru.kbk.primekurs.presentation.merchant.NearbyMerchantScreen
import ru.kbk.primekurs.presentation.onboarding.AppScreen
import ru.kbk.primekurs.presentation.onboarding.MainViewModel
import ru.kbk.primekurs.presentation.onboarding.OnboardingScreen
import ru.kbk.primekurs.presentation.onboarding.SplashScreen
import ru.kbk.primekurs.presentation.payment.PaymentMethodScreen
import ru.kbk.primekurs.presentation.product.ProductScreen
import ru.kbk.primekurs.presentation.profile.AboutScreen
import ru.kbk.primekurs.presentation.profile.EditProfileScreen
import ru.kbk.primekurs.presentation.profile.ProfileScreen
import ru.kbk.primekurs.presentation.voucher.VoucherScreen
import ru.kbk.primekurs.ui.theme.MadeForkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MadeForkTheme {
                AppRoot()
            }
        }
    }
}

@Composable
private fun AppRoot() {
    val viewModel: MainViewModel = viewModel()
    val context = LocalContext.current

    BackHandler(enabled = viewModel.canGoBack) { viewModel.back() }

    val chrome = ChromeActions(
        cartCount = viewModel.cartCount,
        onBack = { viewModel.back() },
        onCart = { viewModel.navigate(AppScreen.CART) },
        onAvatar = { viewModel.navigate(AppScreen.PROFILE) },
        onTab = { viewModel.navigateRoot(it) }
    )
    val userName = viewModel.currentUser?.fullName?.takeIf { it.isNotBlank() } ?: "Ericsn Combs"

    when (viewModel.currentScreen) {
        AppScreen.SPLASH -> SplashScreen()

        AppScreen.ONBOARDING -> OnboardingScreen(
            pages = onboardingPages,
            currentPage = viewModel.currentPageIndex,
            onNextClick = { viewModel.nextPage() },
            onSkipClick = { viewModel.skipOnboarding() }
        )

        AppScreen.LOGIN -> LoginScreen(
            isLoading = viewModel.isLoading,
            error = viewModel.authError,
            onLogin = { user, pass -> viewModel.login(user, pass) },
            onRegisterClick = {
                viewModel.clearAuthError()
                viewModel.navigate(AppScreen.SIGN_UP)
            },
            onForgotClick = { viewModel.navigate(AppScreen.FORGOT_PASSWORD) }
        )

        AppScreen.SIGN_UP -> SignUpScreen(
            isLoading = viewModel.isLoading,
            error = viewModel.authError,
            onRegister = { name, user, pass -> viewModel.register(name, user, pass) },
            onLoginClick = {
                viewModel.clearAuthError()
                viewModel.back()
            }
        )

        AppScreen.FORGOT_PASSWORD -> ForgotPasswordScreen(
            onBack = { viewModel.back() },
            onSend = { viewModel.navigate(AppScreen.OTP) }
        )

        AppScreen.OTP -> OtpScreen(
            onBack = { viewModel.back() },
            onSend = { viewModel.navigateRoot(AppScreen.LOGIN) }
        )

        AppScreen.HOME -> HomeScreen(
            chrome = chrome,
            userName = userName,
            onFilter = { viewModel.navigate(AppScreen.FILTER) },
            onCategory = { viewModel.navigate(AppScreen.CATEGORY) },
            onVouchers = { viewModel.navigate(AppScreen.VOUCHERS) },
            onProduct = { viewModel.openProduct(it) },
            onAdd = {
                viewModel.addToCart(it)
                Toast.makeText(context, "${it.name} added to cart", Toast.LENGTH_SHORT).show()
            }
        )

        AppScreen.CATEGORY -> CategoryScreen(
            chrome = chrome,
            onProduct = { viewModel.openProduct(it) },
            onAdd = {
                viewModel.addToCart(it)
                Toast.makeText(context, "${it.name} added to cart", Toast.LENGTH_SHORT).show()
            }
        )

        AppScreen.PRODUCT -> ProductScreen(
            chrome = chrome,
            product = viewModel.selectedProduct,
            onAddToCart = { product, quantity ->
                viewModel.addToCart(product, quantity)
                viewModel.navigate(AppScreen.CART)
            }
        )

        AppScreen.NEARBY -> NearbyMerchantScreen(chrome)

        AppScreen.FILTER -> FilterScreen(
            chrome = chrome,
            filter = viewModel.filter,
            resultCount = viewModel.filteredCafes.size,
            onChange = { viewModel.updateFilter(it) },
            onSearch = { viewModel.navigate(AppScreen.CAFES) }
        )

        AppScreen.CAFES -> CafesScreen(
            chrome = chrome,
            cafes = viewModel.filteredCafes,
            selected = viewModel.selectedCafe,
            onSelect = {
                viewModel.selectCafe(it)
                viewModel.returnToCart()
            }
        )

        AppScreen.CART -> CartScreen(
            chrome = chrome,
            items = viewModel.cart,
            subtotal = viewModel.subtotal,
            pickupCafe = viewModel.selectedCafe,
            onQuantity = { item, delta -> viewModel.changeQuantity(item, delta) },
            onRemove = { viewModel.removeFromCart(it) },
            onChoosePickup = { viewModel.navigate(AppScreen.FILTER) },
            onCheckout = { viewModel.navigate(AppScreen.PAYMENT) }
        )

        AppScreen.PAYMENT -> PaymentMethodScreen(
            chrome = chrome,
            selectedId = viewModel.selectedPayment,
            cartTotal = viewModel.subtotal,
            onSelect = { viewModel.selectPayment(it) },
            onPaid = {
                viewModel.clearCart()
                viewModel.navigateRoot(AppScreen.HOME)
            }
        )

        AppScreen.VOUCHERS -> VoucherScreen(chrome)

        AppScreen.FAVORITES -> FavoriteScreen(
            chrome = chrome,
            favoriteIds = viewModel.favoriteIds,
            onToggle = { viewModel.toggleFavorite(it) }
        )

        AppScreen.HISTORY -> OrderHistoryScreen(chrome)

        AppScreen.PROFILE -> ProfileScreen(
            chrome = chrome,
            name = userName,
            onNavigate = { viewModel.navigate(it) },
            onLogout = { viewModel.logout() }
        )

        AppScreen.EDIT_PROFILE -> EditProfileScreen(chrome)
        AppScreen.ABOUT -> AboutScreen(chrome)
        AppScreen.CHAT -> ChatScreen(chrome)
    }
}

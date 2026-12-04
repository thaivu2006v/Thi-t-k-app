package com.example.greenfood.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.greenfood.data.model.OrderStatus
import com.example.greenfood.ui.components.AiSupportChatDialog
import com.example.greenfood.ui.components.AppSettingsDialog
import com.example.greenfood.ui.components.CheckoutBottomSheet
import com.example.greenfood.ui.components.DealItemsBottomSheet
import com.example.greenfood.ui.components.DriverChatDialog
import com.example.greenfood.ui.components.FilterBottomSheet
import com.example.greenfood.ui.components.FoodDetailBottomSheet
import com.example.greenfood.ui.components.HelpCenterDialog
import com.example.greenfood.ui.components.InAppCallDialog
import com.example.greenfood.ui.components.NotificationsBottomSheet
import com.example.greenfood.ui.components.OrderDeliveredDialog
import com.example.greenfood.ui.components.OrderDetailDialog
import com.example.greenfood.ui.components.OrderEditCountdownDialog
import com.example.greenfood.ui.components.OrderSuccessDialog
import com.example.greenfood.ui.components.PaymentMethodsDialog
import com.example.greenfood.ui.components.RestaurantDetailBottomSheet
import com.example.greenfood.ui.components.UnlimitedSubscriptionDialog
import com.example.greenfood.ui.components.VoucherPickerBottomSheet
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.viewmodel.GreenFoodViewModel
import java.text.DecimalFormat

data class NavTabItem(
    val label: String,
    val icon: ImageVector,
    val badgeCount: Int = 0
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: GreenFoodViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val formatter = DecimalFormat("#,###đ")

    // Show toast message when changed
    LaunchedEffect(uiState.toastMessage) {
        uiState.toastMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearToast()
        }
    }

    val totalCartCount = uiState.cartItems.sumOf { it.quantity }
    val activeOrderCount = uiState.orders.count { it.status != OrderStatus.COMPLETED && it.status != OrderStatus.CANCELLED }

    if (!uiState.isUserLoggedIn) {
        AuthScreen(
            onLogin = { phone, password ->
                viewModel.login(phone, password)
            },
            onRegister = { name, phone, email, password ->
                viewModel.registerAccount(name, phone, email, password)
            },
            onResetPassword = { phone, email, newPassword ->
                viewModel.resetPassword(phone, email, newPassword)
            },
            onQuickSocialLogin = { name, phone, email ->
                viewModel.loginOrRegister(name, phone, email)
            }
        )
        return
    }

    if (!uiState.isLocationConfirmed) {
        LocationSetupScreen(
            currentAddress = uiState.deliveryAddress,
            onLocationConfirmed = { address ->
                viewModel.confirmLocationAddress(address)
            }
        )
        return
    }

    val favoriteFoods = remember(uiState.allFoodItems, uiState.favoriteFoodIds) {
        uiState.allFoodItems.filter { uiState.favoriteFoodIds.contains(it.id) }
    }

    val navTabs = listOf(
        NavTabItem("Trang chủ", Icons.Default.Home),
        NavTabItem("Tìm kiếm", Icons.Default.Search),
        NavTabItem("Giỏ hàng", Icons.Default.ShoppingBag, badgeCount = totalCartCount),
        NavTabItem("Yêu thích", Icons.Default.Favorite, badgeCount = uiState.favoriteRestaurantIds.size),
        NavTabItem("Đơn hàng", Icons.Default.Receipt, badgeCount = activeOrderCount),
        NavTabItem("Tôi", Icons.Default.Person)
    )

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                navTabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = uiState.activeTab == index,
                        onClick = { viewModel.setActiveTab(index) },
                        icon = {
                            BadgedBox(
                                badge = {
                                    if (tab.badgeCount > 0) {
                                        Badge(
                                            containerColor = GreenPrimary,
                                            contentColor = Color.White
                                        ) {
                                            Text(text = "${tab.badgeCount}")
                                        }
                                    }
                                }
                            ) {
                                Icon(imageVector = tab.icon, contentDescription = tab.label)
                            }
                        },
                        label = {
                            Text(
                                text = tab.label,
                                fontSize = 11.sp,
                                fontWeight = if (uiState.activeTab == index) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = GreenPrimary,
                            selectedTextColor = GreenPrimary,
                            indicatorColor = GreenPrimary.copy(alpha = 0.12f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Screen Content Switcher
            when (uiState.activeTab) {
                0 -> HomeScreen(
                    categories = uiState.categories,
                    selectedCategoryId = uiState.selectedCategoryId,
                    promoBanners = uiState.promoBanners,
                    restaurantAds = uiState.restaurantAds,
                    foodItems = viewModel.filteredFoodItems,
                    orders = uiState.orders,
                    favoriteIds = uiState.favoriteFoodIds,
                    favoriteRestaurantIds = uiState.favoriteRestaurantIds,
                    selectedStoreType = uiState.selectedStoreType,
                    selectedItemType = uiState.selectedItemType,
                    selectedMinRating = uiState.selectedMinRating,
                    selectedSort = uiState.selectedSort,
                    selectedPriceRange = uiState.selectedPriceRange,
                    deliveryAddress = uiState.deliveryAddress,
                    onCategorySelect = { viewModel.onCategorySelect(it) },
                    onFoodClick = { viewModel.openFoodDetail(it) },
                    onFavoriteToggle = { viewModel.toggleFavorite(it) },
                    onRestaurantFavoriteToggle = { viewModel.toggleFavoriteRestaurant(it) },
                    onQuickAdd = { viewModel.addToCart(it) },
                    onSearchClick = { viewModel.setActiveTab(1) },
                    onNotificationClick = { viewModel.openNotifications() },
                    onOpenFilterClick = { viewModel.openFilterSheet() },
                    onApplyPromo = { code ->
                        viewModel.applyVoucher(code)
                        viewModel.setActiveTab(2)
                    },
                    onDealCategoryClick = { tag, title, code ->
                        viewModel.openDealCategory(tag, title, code)
                    },
                    onRestaurantClick = { restaurant ->
                        viewModel.openRestaurantDetail(restaurant)
                    }
                )

                1 -> SearchScreen(
                    searchQuery = uiState.searchQuery,
                    onSearchQueryChange = { viewModel.onSearchQueryChange(it) },
                    categories = uiState.categories,
                    selectedCategoryId = uiState.selectedCategoryId,
                    onCategorySelect = { viewModel.onCategorySelect(it) },
                    filteredFoods = viewModel.filteredFoodItems,
                    favoriteIds = uiState.favoriteFoodIds,
                    onFoodClick = { viewModel.openFoodDetail(it) },
                    onFavoriteToggle = { viewModel.toggleFavorite(it) },
                    onQuickAdd = { viewModel.addToCart(it) }
                )

                2 -> CartScreen(
                    cartItems = uiState.cartItems,
                    subtotal = viewModel.cartSubtotal,
                    deliveryFee = viewModel.deliveryFee,
                    discountAmount = viewModel.stackedDiscountAmount,
                    totalPrice = viewModel.cartTotal,
                    appliedVouchers = uiState.appliedVouchers,
                    isUnlimitedMember = uiState.isUnlimitedMember,
                    onUpdateQuantity = { item, qty -> viewModel.updateCartQuantity(item, qty) },
                    onRemoveItem = { item -> viewModel.removeFromCart(item) },
                    onEditCartItem = { item -> viewModel.openCartItemEdit(item) },
                    onApplyVoucher = { code -> viewModel.applyVoucher(code) },
                    onRemoveVoucher = { code -> viewModel.removeVoucher(code) },
                    onOpenVoucherPicker = { viewModel.openVoucherPicker() },
                    onSubscribeUnlimited = { viewModel.openUnlimitedModal() },
                    onCheckoutClick = { viewModel.openCheckout() },
                    onExploreMenuClick = { viewModel.setActiveTab(0) }
                )

                3 -> {
                    val favoriteRestaurants = remember(uiState.restaurantAds, uiState.favoriteRestaurantIds) {
                        uiState.restaurantAds.filter { uiState.favoriteRestaurantIds.contains(it.id) }
                    }

                    FavoritesScreen(
                        favoriteRestaurants = favoriteRestaurants,
                        favoriteRestaurantIds = uiState.favoriteRestaurantIds,
                        onRestaurantClick = { viewModel.openRestaurantDetail(it) },
                        onRestaurantFavoriteToggle = { viewModel.toggleFavoriteRestaurant(it) }
                    )
                }

                4 -> OrdersScreen(
                    orders = uiState.orders,
                    onReorderClick = { order -> viewModel.reorder(order) },
                    onOpenChat = { driver -> viewModel.openDriverChat(driver) },
                    onOpenDeliveredNotification = { order -> viewModel.openDeliveredNotification(order) },
                    onOpenOrderDetail = { order -> viewModel.openOrderDetail(order) },
                    onAddMoreFoodClick = { viewModel.onAddMoreFoodToActiveOrder() },
                    onStartCall = { name, subtext, avatar -> viewModel.startInAppCall(name, subtext, avatar) },
                    onAdvanceOrderStatus = { id -> viewModel.advanceOrderStatus(id) },
                    onUpdateOrderStatus = { id, status -> viewModel.updateOrderStatus(id, status) }
                )

                5 -> {
                    val completedOrders = uiState.orders.filter { it.status == OrderStatus.COMPLETED }
                    val completedCount = completedOrders.size
                    val points = completedOrders.sumOf { (it.totalPrice / 10000.0 * 10).toInt() }
                    val co2 = completedOrders.size * 0.3

                    ProfileScreen(
                        deliveryAddress = uiState.deliveryAddress,
                        userName = uiState.userName,
                        userPhone = uiState.userPhone,
                        completedOrdersCount = completedCount,
                        greenPoints = points,
                        co2SavedKg = co2,
                        onAddressClick = { viewModel.openCheckout() },
                        onPaymentMethodsClick = { viewModel.openPaymentMethods() },
                        onVoucherBankClick = { viewModel.openVoucherPicker() },
                        onHelpCenterClick = { viewModel.openHelpCenter() },
                        onAppSettingsClick = { viewModel.openAppSettings() },
                        onLogout = { viewModel.logout() }
                    )
                }
            }

            // Quick Floating Cart Bar (Shown when on Home or Search tab and cart is not empty)
            AnimatedVisibility(
                visible = (uiState.activeTab == 0 || uiState.activeTab == 1) && totalCartCount > 0,
                enter = slideInVertically(initialOffsetY = { it }),
                exit = slideOutVertically(targetOffsetY = { it }),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .clickable { viewModel.setActiveTab(2) },
                    shape = RoundedCornerShape(16.dp),
                    color = GreenPrimary,
                    shadowElevation = 8.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                color = Color.White.copy(alpha = 0.25f),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "$totalCartCount món",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = formatter.format(viewModel.cartTotal),
                                color = Color.White,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 16.sp
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Xem giỏ hàng",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    // Food Detail Bottom Sheet Modal
    uiState.selectedFoodForDetail?.let { food ->
        FoodDetailBottomSheet(
            foodItem = food,
            onDismiss = { viewModel.closeFoodDetail() },
            onAddToCart = { qty, size, toppings, note ->
                viewModel.addToCart(food, qty, size, toppings, note)
            }
        )
    }

    // Cart Item Edit Bottom Sheet Modal (Allows checking & editing options for items already in cart)
    uiState.selectedCartItemForEdit?.let { cartItem ->
        FoodDetailBottomSheet(
            foodItem = cartItem.foodItem,
            initialQuantity = cartItem.quantity,
            initialSize = cartItem.selectedSize,
            initialToppings = cartItem.selectedToppings,
            initialNote = cartItem.note,
            isEditMode = true,
            onDismiss = { viewModel.closeCartItemEdit() },
            onAddToCart = { qty, size, toppings, note ->
                viewModel.updateCartItemInPlace(cartItem, qty, size, toppings, note)
            }
        )
    }

    // Checkout Bottom Sheet Modal
    if (uiState.isCheckoutShowing) {
        CheckoutBottomSheet(
            cartItems = uiState.cartItems,
            subtotal = viewModel.cartSubtotal,
            discount = viewModel.stackedDiscountAmount,
            deliveryFee = viewModel.deliveryFee,
            totalPrice = viewModel.cartTotal,
            deliveryAddress = uiState.deliveryAddress,
            deliveryType = uiState.deliveryType,
            orderNote = uiState.orderNote,
            previousUsedAddresses = uiState.previousUsedAddresses,
            paymentMethod = uiState.paymentMethod,
            isUnlimitedMember = uiState.isUnlimitedMember,
            onAddressChange = { viewModel.updateDeliveryAddress(it) },
            onClearAddressToForceNew = { viewModel.clearAddressToForceNew() },
            onDeliveryTypeChange = { viewModel.updateDeliveryType(it) },
            onOrderNoteChange = { viewModel.updateOrderNote(it) },
            onPaymentMethodChange = { viewModel.updatePaymentMethod(it) },
            onSubscribeUnlimited = { viewModel.openUnlimitedModal() },
            onDismiss = { viewModel.closeCheckout() },
            onConfirmOrder = { viewModel.startOrderCheckoutCountdown() }
        )
    }

    // 10-Second Order Edit Countdown Modal
    if (uiState.isOrderCountdownShowing) {
        OrderEditCountdownDialog(
            cartItems = uiState.cartItems,
            totalPrice = viewModel.cartTotal,
            onConfirmNow = { viewModel.confirmOrderNow() },
            onEditOrderClick = { viewModel.cancelOrderCountdown() }
        )
    }

    // Unlimited VIP Subscription Modal Dialog
    if (uiState.isUnlimitedModalShowing) {
        UnlimitedSubscriptionDialog(
            selectedPaymentMethod = uiState.unlimitedPaymentMethod,
            onPaymentMethodChange = { viewModel.updateUnlimitedPaymentMethod(it) },
            onStartTrial = { paymentMethod -> viewModel.startUnlimitedTrial(paymentMethod) },
            onPayNow = { paymentMethod -> viewModel.payUnlimitedNow(paymentMethod) },
            onDismiss = { viewModel.closeUnlimitedModal() }
        )
    }

    // Order Success Dialog Modal
    uiState.orderSuccessNotification?.let { order ->
        OrderSuccessDialog(
            order = order,
            onTrackOrder = {
                viewModel.dismissOrderSuccess()
                viewModel.setActiveTab(4) // Orders tab
            },
            onDismiss = {
                viewModel.dismissOrderSuccess()
                viewModel.setActiveTab(0) // Home tab
            }
        )
    }

    // Payment Methods Dialog Modal
    if (uiState.isPaymentMethodsShowing) {
        PaymentMethodsDialog(
            currentPaymentMethod = uiState.paymentMethod,
            onPaymentMethodSelected = { method -> viewModel.updatePaymentMethod(method) },
            onDismiss = { viewModel.closePaymentMethods() }
        )
    }

    // Help Center CSKH Dialog Modal
    if (uiState.isHelpCenterShowing) {
        HelpCenterDialog(
            onDismiss = { viewModel.closeHelpCenter() },
            onOpenAiSupport = { viewModel.openAiSupport() },
            onStartCall = { name, subtext, avatar -> viewModel.startInAppCall(name, subtext, avatar) }
        )
    }

    // AI Support Chat Dialog Modal
    if (uiState.isAiSupportShowing) {
        AiSupportChatDialog(
            onDismiss = { viewModel.closeAiSupport() }
        )
    }

    // Filter Bottom Sheet Modal
    if (uiState.isFilterSheetShowing) {
        FilterBottomSheet(
            selectedSort = uiState.selectedSort,
            selectedPriceRange = uiState.selectedPriceRange,
            selectedMinRating = uiState.selectedMinRating,
            selectedStoreType = uiState.selectedStoreType,
            selectedItemType = uiState.selectedItemType,
            onApplyFilter = { sort, priceRange, minRating, storeType, itemType ->
                viewModel.applyFilter(sort, priceRange, minRating, storeType, itemType)
            },
            onResetFilter = { viewModel.resetFilter() },
            onDismiss = { viewModel.closeFilterSheet() }
        )
    }

    // Driver Chat Dialog
    uiState.activeChatDriver?.let { driver ->
        DriverChatDialog(
            driverInfo = driver,
            onDismiss = { viewModel.closeDriverChat() },
            onStartCall = { name, subtext, avatar -> viewModel.startInAppCall(name, subtext, avatar) }
        )
    }

    // In-App Call Screen Modal
    if (uiState.isCallActive) {
        InAppCallDialog(
            callerName = uiState.callTargetName,
            callerSubtext = uiState.callTargetSubtext,
            avatarEmoji = uiState.callTargetAvatar,
            onDismiss = { viewModel.endInAppCall() }
        )
    }

    // Notifications Bottom Sheet Modal
    if (uiState.isNotificationsShowing) {
        NotificationsBottomSheet(
            onDismiss = { viewModel.closeNotifications() },
            onNotificationClick = { actionType ->
                when (actionType) {
                    "deal_9k" -> viewModel.openDealCategory("Deal 9K", "⚡ Flash Deal 9K & 15K", "DEAL9K")
                    "orders" -> viewModel.setActiveTab(4)
                    "vouchers" -> viewModel.openVoucherPicker()
                    "deal_39k" -> viewModel.openDealCategory("Bữa trưa", "🍱 Bữa Trưa Tiết Kiệm 39K", "TRUA39K")
                }
            }
        )
    }

    // Restaurant Store Detail Bottom Sheet Modal
    uiState.selectedRestaurant?.let { restaurant ->
        RestaurantDetailBottomSheet(
            restaurant = restaurant,
            menuItems = viewModel.restaurantMenuItems,
            onFoodClick = { viewModel.openFoodDetail(it) },
            onQuickAdd = { viewModel.addToCart(it) },
            onViewCartClick = { viewModel.setActiveTab(2) },
            onDismiss = { viewModel.closeRestaurantDetail() }
        )
    }

    // App Settings Dialog Modal
    if (uiState.isAppSettingsShowing) {
        AppSettingsDialog(
            userName = uiState.userName,
            userPhone = uiState.userPhone,
            userEmail = uiState.userEmail,
            isDarkMode = uiState.isDarkMode,
            onDarkModeToggle = { enabled -> viewModel.toggleDarkMode(enabled) },
            onLogout = { viewModel.logout() },
            onDismiss = { viewModel.closeAppSettings() }
        )
    }

    // Voucher Picker Bottom Sheet Modal
    if (uiState.isVoucherPickerShowing) {
        VoucherPickerBottomSheet(
            subtotal = viewModel.cartSubtotal,
            appliedVouchers = uiState.appliedVouchers,
            isUnlimitedMember = uiState.isUnlimitedMember,
            onApplyVoucher = { code -> viewModel.applyVoucher(code) },
            onRemoveVoucher = { code -> viewModel.removeVoucher(code) },
            onDismiss = { viewModel.closeVoucherPicker() }
        )
    }

    // Driver Chat Dialog
    uiState.activeChatDriver?.let { driver ->
        DriverChatDialog(
            driverInfo = driver,
            onDismiss = { viewModel.closeDriverChat() }
        )
    }

    // Deal Items Bottom Sheet Modal
    uiState.selectedDealCategory?.let { (tag, title, voucherCode) ->
        DealItemsBottomSheet(
            dealTitle = title,
            dealBannerText = "Sản phẩm ưu đãi độc quyền dành riêng cho bạn",
            voucherCodeToApply = voucherCode,
            dealFoods = viewModel.dealCategoryFoods,
            onFoodClick = { viewModel.openFoodDetail(it) },
            onQuickAdd = { viewModel.addToCart(it) },
            onApplyVoucherCode = { code ->
                viewModel.applyVoucher(code)
                viewModel.setActiveTab(2)
            },
            onDismiss = { viewModel.closeDealCategory() }
        )
    }

    // Order Delivered Success Notification & Rating Modal
    uiState.deliveredOrderNotification?.let { completedOrder ->
        OrderDeliveredDialog(
            order = completedOrder,
            onDismiss = { viewModel.dismissDeliveredNotification() }
        )
    }

    // Order Detail Dialog Modal
    uiState.selectedOrderForDetail?.let { selectedOrder ->
        OrderDetailDialog(
            order = selectedOrder,
            onReorderClick = { order -> viewModel.reorder(order) },
            onOpenRating = { order -> viewModel.openDeliveredNotification(order) },
            onOpenChat = { order -> viewModel.openDriverChat(order.driverInfo) },
            onDismiss = { viewModel.closeOrderDetail() }
        )
    }
}

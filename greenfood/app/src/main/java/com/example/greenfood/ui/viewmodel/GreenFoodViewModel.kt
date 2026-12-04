package com.example.greenfood.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.greenfood.data.model.CartItem
import com.example.greenfood.data.model.DeliveryType
import com.example.greenfood.data.model.DriverGenerator
import com.example.greenfood.data.model.DriverInfo
import com.example.greenfood.data.model.FoodCategory
import com.example.greenfood.data.model.FoodItem
import com.example.greenfood.data.model.FoodSize
import com.example.greenfood.data.model.FoodTopping
import com.example.greenfood.data.model.Order
import com.example.greenfood.data.model.OrderStatus
import com.example.greenfood.data.model.PromoBanner
import com.example.greenfood.data.model.RestaurantAd
import com.example.greenfood.data.repository.MockData
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.DecimalFormat

data class VoucherRule(
    val code: String,
    val title: String,
    val minOrderAmount: Double,
    val discountPercent: Double = 0.0,
    val fixedDiscount: Double = 0.0,
    val maxDiscountAmount: Double = Double.MAX_VALUE,
    val description: String,
    val restaurantName: String? = null,
    val isUnlimitedExclusive: Boolean = false
)

val voucherRules = mapOf(
    // === 1. CHUNG TOÀN HỆ THỐNG (12 MÃ KHUYẾN MÃI) ===
    "GREEN30" to VoucherRule(code = "GREEN30", title = "Giảm 30% Đơn từ 70K", minOrderAmount = 70000.0, discountPercent = 30.0, maxDiscountAmount = 50000.0, description = "Giảm 30% tối đa 50,000đ cho đơn từ 70,000đ"),
    "FREESHIP" to VoucherRule(code = "FREESHIP", title = "Freeship 25K Đơn từ 99K", minOrderAmount = 99000.0, fixedDiscount = 25000.0, description = "Giảm 25,000đ phí ship cho đơn từ 99,000đ"),
    "HEALTHY25" to VoucherRule(code = "HEALTHY25", title = "Giảm 25% Đơn từ 80K", minOrderAmount = 80000.0, discountPercent = 25.0, maxDiscountAmount = 40000.0, description = "Giảm 25% tối đa 40,000đ cho đơn từ 80,000đ"),
    "GREEN2025" to VoucherRule(code = "GREEN2025", title = "Giảm 20K Đơn từ 50K", minOrderAmount = 50000.0, fixedDiscount = 20000.0, description = "Giảm 20,000đ cho đơn từ 50,000đ"),
    "DEAL9K" to VoucherRule(code = "DEAL9K", title = "Deal 9K Đơn từ 39K", minOrderAmount = 39000.0, fixedDiscount = 10000.0, description = "Ưu đãi Deal 9K cho đơn từ 39,000đ"),
    "DEAL15K" to VoucherRule(code = "DEAL15K", title = "Deal 15K Đơn từ 39K", minOrderAmount = 39000.0, fixedDiscount = 15000.0, description = "Ưu đãi Deal 15K cho đơn từ 39,000đ"),
    "TRUA39K" to VoucherRule(code = "TRUA39K", title = "Bữa Trưa 39K Đơn từ 39K", minOrderAmount = 39000.0, fixedDiscount = 20000.0, description = "Ưu đãi Bữa Trưa 39K cho đơn từ 39,000đ"),
    "DON39K" to VoucherRule(code = "DON39K", title = "Giảm 15K Đơn từ 39K", minOrderAmount = 39000.0, fixedDiscount = 15000.0, description = "Giảm 15,000đ cho đơn từ 39,000đ"),
    "NEWUSER" to VoucherRule(code = "NEWUSER", title = "Bạn Mới Giảm 40K", minOrderAmount = 50000.0, fixedDiscount = 40000.0, description = "Ưu đãi khách hàng mới giảm ngay 40,000đ cho đơn từ 50,000đ"),
    "PAYMOMO" to VoucherRule(code = "PAYMOMO", title = "Ví MoMo Giảm 20K", minOrderAmount = 60000.0, fixedDiscount = 20000.0, description = "Thanh toán qua ví MoMo giảm 20,000đ cho đơn từ 60,000đ"),
    "WEEKEND" to VoucherRule(code = "WEEKEND", title = "Cuối Tuần Giảm 30K", minOrderAmount = 100000.0, fixedDiscount = 30000.0, description = "Ưu đãi tiệc cuối tuần giảm 30,000đ cho đơn từ 100,000đ"),
    "NIGHTEAT" to VoucherRule(code = "NIGHTEAT", title = "Cú Đêm Giảm 25K", minOrderAmount = 70000.0, fixedDiscount = 25000.0, description = "Ưu đãi ăn đêm giảm 25,000đ cho đơn từ 70,000đ"),

    // === 2. MÃ RIÊNG TỪNG QUÁN DÀNH CHO CỬA HÀNG (12 MÃ QUÁN) ===
    "SALAD20" to VoucherRule(code = "SALAD20", title = "Giảm 20K Bếp Salad VietGAP", minOrderAmount = 50000.0, fixedDiscount = 20000.0, description = "Giảm 20,000đ độc quyền Bếp Salad VietGAP", restaurantName = "Bếp Salad VietGAP"),
    "SALADFIT" to VoucherRule(code = "SALADFIT", title = "Giảm 30% Bếp Salad VietGAP", minOrderAmount = 80000.0, discountPercent = 30.0, maxDiscountAmount = 40000.0, description = "Giảm 30% tối đa 40k cho Salad VietGAP", restaurantName = "Bếp Salad VietGAP"),
    "BURGER15" to VoucherRule(code = "BURGER15", title = "Giảm 15K Burger Bơ House", minOrderAmount = 45000.0, fixedDiscount = 15000.0, description = "Giảm 15,000đ độc quyền Burger Bơ House", restaurantName = "Burger Bơ House"),
    "BURGERCOMBO" to VoucherRule(code = "BURGERCOMBO", title = "Giảm 30K Set Combo Burger", minOrderAmount = 90000.0, fixedDiscount = 30000.0, description = "Giảm ngay 30,000đ cho Set Combo Burger", restaurantName = "Burger Bơ House"),
    "PIZZA25" to VoucherRule(code = "PIZZA25", title = "Giảm 25K Pizza Veggie Italia", minOrderAmount = 80000.0, fixedDiscount = 25000.0, description = "Giảm 25,000đ độc quyền Pizza Veggie Italia", restaurantName = "Pizza Veggie Italia"),
    "PIZZALOVE" to VoucherRule(code = "PIZZALOVE", title = "Giảm 40% Pizza Veggie Italia", minOrderAmount = 120000.0, discountPercent = 40.0, maxDiscountAmount = 60000.0, description = "Giảm 40% tối đa 60k cho Pizza Veggie Italia", restaurantName = "Pizza Veggie Italia"),
    "CHICKEN10" to VoucherRule(code = "CHICKEN10", title = "Giảm 10K Gà Rán Organic", minOrderAmount = 40000.0, fixedDiscount = 10000.0, description = "Giảm 10,000đ độc quyền Gà Rán Organic", restaurantName = "Gà Rán Organic"),
    "CHICKENBIG" to VoucherRule(code = "CHICKENBIG", title = "Giảm 25K Tiệc Gà Rán Organic", minOrderAmount = 100000.0, fixedDiscount = 25000.0, description = "Giảm 25,000đ cho đơn Gà Rán Organic từ 100k", restaurantName = "Gà Rán Organic"),
    "MILKTEA9K" to VoucherRule(code = "MILKTEA9K", title = "Giảm 15K Quán Trà Sữa Clean", minOrderAmount = 45000.0, fixedDiscount = 15000.0, description = "Giảm 15,000đ độc quyền Quán Trà Sữa Clean", restaurantName = "Trà Sữa Clean"),
    "BOBAVIP" to VoucherRule(code = "BOBAVIP", title = "Giảm 20K Trà Sữa & Topping", minOrderAmount = 60000.0, fixedDiscount = 20000.0, description = "Giảm ngay 20,000đ khi mua Trà Sữa & Topping", restaurantName = "Trà Sữa Clean"),
    "COFFEE10" to VoucherRule(code = "COFFEE10", title = "Giảm 10K Cà Phê & Coffee", minOrderAmount = 35000.0, fixedDiscount = 10000.0, description = "Giảm 10,000đ độc quyền Cà Phê & Coffee", restaurantName = "Cà Phê & Coffee"),
    "COLDBREW15" to VoucherRule(code = "COLDBREW15", title = "Giảm 15K Cold Brew & Espresso", minOrderAmount = 50000.0, fixedDiscount = 15000.0, description = "Giảm 15,000đ cho Cold Brew & Espresso", restaurantName = "Cà Phê & Coffee"),

    // === 3. MÃ ĐỘC QUYỀN UNLIMITED VIP (👑 8 MÃ UNLIMITED VIP) ===
    "UNLIMITED50" to VoucherRule(code = "UNLIMITED50", title = "👑 Giảm 50% Độc Quyền Unlimited", minOrderAmount = 60000.0, discountPercent = 50.0, maxDiscountAmount = 100000.0, description = "Giảm 50% tối đa 100k cho thành viên Unlimited!", isUnlimitedExclusive = true),
    "UNLIMITEDSHIP" to VoucherRule(code = "UNLIMITEDSHIP", title = "👑 Freeship 0đ Độc Quyền Unlimited", minOrderAmount = 0.0, fixedDiscount = 25000.0, description = "Miễn phí vận chuyển 0đ mọi đơn cho Unlimited!", isUnlimitedExclusive = true),
    "UNLIMITEDVIP" to VoucherRule(code = "UNLIMITEDVIP", title = "👑 Giảm 35K Độc Quyền Unlimited", minOrderAmount = 70000.0, fixedDiscount = 35000.0, description = "Giảm ngay 35,000đ độc quyền cho thành viên Unlimited!", isUnlimitedExclusive = true),
    "UNLIMITED100" to VoucherRule(code = "UNLIMITED100", title = "👑 Giảm 100K Siêu Đơn Unlimited", minOrderAmount = 200000.0, fixedDiscount = 100000.0, description = "Giảm ngay 100,000đ cho đơn tiệc từ 200k!", isUnlimitedExclusive = true),
    "UNLIMITEDLUNCH" to VoucherRule(code = "UNLIMITEDLUNCH", title = "👑 Giảm 40% Bữa Trưa VIP", minOrderAmount = 50000.0, discountPercent = 40.0, maxDiscountAmount = 60000.0, description = "Bữa trưa giảm 40% tối đa 60k cho Unlimited!", isUnlimitedExclusive = true),
    "UNLIMITEDTEA" to VoucherRule(code = "UNLIMITEDTEA", title = "👑 Giảm 30K Trà Sữa & Nước Ép", minOrderAmount = 50000.0, fixedDiscount = 30000.0, description = "Giảm ngay 30,000đ khi đặt Trà sữa & Nước ép!", isUnlimitedExclusive = true),
    "UNLIMITEDNIGHT" to VoucherRule(code = "UNLIMITEDNIGHT", title = "👑 Giảm 30K Ăn Đêm VIP", minOrderAmount = 50000.0, fixedDiscount = 30000.0, description = "Ăn đêm giảm ngay 30,000đ độc quyền Unlimited!", isUnlimitedExclusive = true),
    "UNLIMITEDFAMILY" to VoucherRule(code = "UNLIMITEDFAMILY", title = "👑 Giảm 80K Set Ăn Gia Đình", minOrderAmount = 25000.0, fixedDiscount = 80000.0, description = "Giảm ngay 80,000đ cho Set ăn gia đình Unlimited!", isUnlimitedExclusive = true),
    "ADDMORE20" to VoucherRule(code = "ADDMORE20", title = "🎁 Giảm 20K & Freeship Đặt Thêm Món", minOrderAmount = 0.0, fixedDiscount = 20000.0, description = "Giảm ngay 20,000đ & Freeship 0đ khi đặt thêm món vào đơn đang giao!")
)

val driversPool = listOf(
    DriverInfo(name = "Nguyễn Văn Tài", phone = "0908 888 999", avatarEmoji = "👨‍✈️", vehicleModel = "Honda Wave RSX Black", licensePlate = "59-X1 888.99", rating = 4.9, totalTrips = 1280),
    DriverInfo(name = "Lê Hoàng Nam", phone = "0932 777 666", avatarEmoji = "🛵", vehicleModel = "Yamaha Exciter 150 Blue", licensePlate = "59-F2 345.67", rating = 5.0, totalTrips = 950),
    DriverInfo(name = "Trần Quốc Bảo", phone = "0918 555 444", avatarEmoji = "👨‍🦱", vehicleModel = "Honda Air Blade Red", licensePlate = "59-S3 912.34", rating = 4.8, totalTrips = 1420),
    DriverInfo(name = "Phạm Minh Tuấn", phone = "0977 222 333", avatarEmoji = "⚡", vehicleModel = "VinFast Feliz EV White", licensePlate = "59-E1 678.90", rating = 4.9, totalTrips = 830),
    DriverInfo(name = "Vũ Đức Anh", phone = "0988 111 222", avatarEmoji = "🛵", vehicleModel = "Honda SH Mode Silver", licensePlate = "59-P1 555.22", rating = 5.0, totalTrips = 2100)
)

data class GreenFoodUiState(
    val categories: List<FoodCategory> = MockData.categories,
    val promoBanners: List<PromoBanner> = MockData.promoBanners,
    val restaurantAds: List<RestaurantAd> = MockData.restaurantAds,
    val allFoodItems: List<FoodItem> = MockData.foodItems,
    val searchQuery: String = "",
    val selectedCategoryId: String = "all",
    val cartItems: List<CartItem> = emptyList(),
    val favoriteFoodIds: Set<String> = emptySet(),
    val favoriteRestaurantIds: Set<String> = emptySet(),
    val isOrderCountdownShowing: Boolean = false,
    val orders: List<Order> = emptyList(),
    val activeTab: Int = 0, // 0: Home, 1: Search, 2: Cart, 3: Favorites, 4: Orders
    val selectedFoodForDetail: FoodItem? = null,
    val selectedCartItemForEdit: CartItem? = null,
    val isCheckoutShowing: Boolean = false,
    val isUnlimitedMember: Boolean = false,
    val isUserLoggedIn: Boolean = false,
    val isLocationConfirmed: Boolean = false,
    val userName: String = "Nguyễn Văn Green",
    val userPhone: String = "0987654321",
    val userEmail: String = "green.user@greenfood.vn",
    val isUnlimitedModalShowing: Boolean = false,
    val unlimitedPaymentMethod: String = "Ví MoMo",
    val isUnlimitedTrialActive: Boolean = false,
    val appliedVouchers: Set<String> = emptySet(),
    val isVoucherPickerShowing: Boolean = false,
    val deliveryAddress: String = "123 Nguyễn Huệ, P. Bến Nghé, Q.1, TP.HCM",
    val deliveryType: DeliveryType = DeliveryType.DIRECT,
    val orderNote: String = "",
    val previousUsedAddresses: Set<String> = setOf("123 Nguyễn Huệ, P. Bến Nghé, Q.1, TP.HCM", "456 Lê Duẩn, Q.3, TP.HCM"),
    val paymentMethod: String = "Ví MoMo",
    val isPaymentMethodsShowing: Boolean = false,
    val isHelpCenterShowing: Boolean = false,
    val isAiSupportShowing: Boolean = false,
    val isAppSettingsShowing: Boolean = false,
    val isEnglish: Boolean = false,
    val isDarkMode: Boolean = false,
    val activeChatDriver: DriverInfo? = null,
    val deliveredOrderNotification: Order? = null,
    val selectedRestaurant: RestaurantAd? = null,
    val selectedDealCategory: Triple<String, String, String?>? = null,
    val selectedOrderForDetail: Order? = null,
    val orderSuccessNotification: Order? = null,
    val isNotificationsShowing: Boolean = false,
    val isCallActive: Boolean = false,
    val callTargetName: String = "",
    val callTargetSubtext: String = "",
    val callTargetAvatar: String = "👨‍✈️",
    val selectedSort: String = "POPULAR",
    val selectedPriceRange: String = "ALL",
    val selectedMinRating: Double = 0.0,
    val selectedStoreType: String = "ALL_STORES",
    val selectedItemType: String = "ALL_ITEMS",
    val isVeganOnly: Boolean = false,
    val isFilterSheetShowing: Boolean = false,
    val toastMessage: String? = null
)

data class UserAccount(
    val name: String,
    val phone: String,
    val email: String,
    val passwordHash: String
)

class GreenFoodViewModel : ViewModel() {

    private var persistenceManager: com.example.greenfood.data.repository.UserAccountPersistenceManager? = null

    private val _registeredAccounts = mutableListOf(
        UserAccount("Nguyễn Văn Green", "0987654321", "green.user@greenfood.vn", "123456")
    )

    fun initPersistence(context: Context) {
        if (persistenceManager != null) return
        val manager = com.example.greenfood.data.repository.UserAccountPersistenceManager(context.applicationContext)
        persistenceManager = manager

        // Load saved accounts from device storage
        val savedAccounts = manager.loadAccounts()
        if (savedAccounts.isNotEmpty()) {
            savedAccounts.forEach { acc ->
                if (_registeredAccounts.none { it.phone == acc.phone }) {
                    _registeredAccounts.add(acc)
                }
            }
        }

        // Load saved session
        val session = manager.loadSession()
        if (session != null && session.isLoggedIn) {
            val favs = manager.loadFavoriteRestaurants()
            _uiState.update { state ->
                state.copy(
                    isUserLoggedIn = true,
                    userName = session.name,
                    userPhone = session.phone,
                    userEmail = session.email,
                    favoriteRestaurantIds = favs
                )
            }
        }
    }

    fun registerAccount(name: String, phone: String, email: String, password: String): Boolean {
        val existingIndex = _registeredAccounts.indexOfFirst { it.phone == phone }
        if (existingIndex >= 0) {
            _registeredAccounts[existingIndex] = UserAccount(name, phone, email, password)
        } else {
            _registeredAccounts.add(UserAccount(name, phone, email, password))
        }
        persistenceManager?.saveAccounts(_registeredAccounts)
        _uiState.update {
            it.copy(toastMessage = "🎉 Đăng ký thành công! Vui lòng Đăng Nhập bằng SĐT $phone.")
        }
        return true
    }

    fun login(phoneOrEmail: String, password: String): Boolean {
        val matched = _registeredAccounts.find {
            (it.phone == phoneOrEmail.trim() || it.email.equals(phoneOrEmail.trim(), ignoreCase = true)) &&
            it.passwordHash == password.trim()
        }

        if (matched != null) {
            persistenceManager?.saveSession(true, matched.phone, matched.name, matched.email)
            _uiState.update { state ->
                state.copy(
                    isUserLoggedIn = true,
                    userName = matched.name,
                    userPhone = matched.phone,
                    userEmail = matched.email,
                    toastMessage = "🎉 Chào mừng ${matched.name} đã đăng nhập thành công!"
                )
            }
            return true
        } else {
            _uiState.update { it.copy(toastMessage = "❌ Sai số điện thoại hoặc mật khẩu! Vui lòng kiểm tra lại.") }
            return false
        }
    }

    fun resetPassword(phone: String, email: String, newPassword: String): Boolean {
        val matchedIndex = _registeredAccounts.indexOfFirst {
            it.phone == phone.trim() && it.email.equals(email.trim(), ignoreCase = true)
        }

        if (matchedIndex >= 0) {
            val acc = _registeredAccounts[matchedIndex]
            _registeredAccounts[matchedIndex] = acc.copy(passwordHash = newPassword.trim())
            persistenceManager?.saveAccounts(_registeredAccounts)
            _uiState.update {
                it.copy(toastMessage = "🎉 Cập nhật mật khẩu mới thành công! Mời bạn Đăng Nhập.")
            }
            return true
        } else {
            _uiState.update {
                it.copy(toastMessage = "❌ Số điện thoại hoặc Email không khớp với bất kỳ tài khoản nào!")
            }
            return false
        }
    }

    private val _uiState = MutableStateFlow(GreenFoodUiState())
    val uiState: StateFlow<GreenFoodUiState> = _uiState.asStateFlow()

    private fun isStrictlyVegan(food: FoodItem): Boolean {
        val text = "${food.name} ${food.description} ${food.tags.joinToString()}".lowercase()

        // Non-vegan words (STRICT EXCLUSION!)
        val meatKeywords = listOf(
            "thịt", "bò", "gà", "heo", "sườn", "xíu mại", "cá", "tôm", "cua", "chả lụa heo",
            "pâté heo", "bacon", "sausage", "wagyu", "angus", "vịt", "mắm", "lúc lắc", "hải nam"
        )

        // If the item explicitly says "Chay", "Veggie", or "Vegan", it is vegan
        val isExplicitlyChay = text.contains("chay") || text.contains("vegan") || text.contains("veggie")

        // If it contains meat keywords AND does NOT explicitly say "chay", exclude it!
        val containsMeat = meatKeywords.any { text.contains(it) }

        if (containsMeat && !isExplicitlyChay) {
            return false
        }

        return isExplicitlyChay || food.categoryId == "vegan" || food.categoryId == "salad" || food.categoryId == "water" || food.categoryId == "drinks" || food.categoryId == "coffee" || food.categoryId == "milktea"
    }

    val filteredFoodItems: List<FoodItem>
        get() {
            val state = _uiState.value
            val query = state.searchQuery.trim().lowercase()
            val queryNoAccent = query.removeVietnameseAccents()
            val queryTelex = query.decodeTelex().removeVietnameseAccents()

            var items = state.allFoodItems.filter { food ->
                val matchesCategory = when (state.selectedCategoryId) {
                    "all" -> true
                    "vegan" -> isStrictlyVegan(food)
                    else -> food.categoryId == state.selectedCategoryId
                }

                val matchesSearch = query.isBlank() ||
                        food.name.lowercase().contains(query) ||
                        food.name.lowercase().removeVietnameseAccents().contains(queryNoAccent) ||
                        food.name.lowercase().removeVietnameseAccents().contains(queryTelex) ||
                        food.description.lowercase().contains(query) ||
                        food.description.lowercase().removeVietnameseAccents().contains(queryNoAccent) ||
                        food.description.lowercase().removeVietnameseAccents().contains(queryTelex)
                matchesCategory && matchesSearch
            }

            // Price Filter
            items = when (state.selectedPriceRange) {
                "UNDER_30K" -> items.filter { it.price <= 30000.0 }
                "30K_70K" -> items.filter { it.price in 30000.0..70000.0 }
                "OVER_70K" -> items.filter { it.price >= 70000.0 }
                else -> items
            }

            // Min Rating Filter
            if (state.selectedMinRating > 0.0) {
                items = items.filter { it.rating >= state.selectedMinRating }
            }

            // Vegan / Chay Filter Switch
            if (state.isVeganOnly) {
                items = items.filter { isStrictlyVegan(it) }
            }

            // Sorting
            items = when (state.selectedSort) {
                "RATING_HIGH" -> items.sortedByDescending { it.rating }
                "PRICE_LOW" -> items.sortedBy { it.price }
                "PRICE_HIGH" -> items.sortedByDescending { it.price }
                else -> items
            }

            return items
        }

    fun openFilterSheet() {
        _uiState.update { it.copy(isFilterSheetShowing = true) }
    }

    fun closeFilterSheet() {
        _uiState.update { it.copy(isFilterSheetShowing = false) }
    }

    fun applyFilter(sort: String, priceRange: String, minRating: Double, storeType: String, itemType: String) {
        _uiState.update {
            it.copy(
                selectedSort = sort,
                selectedPriceRange = priceRange,
                selectedMinRating = minRating,
                selectedStoreType = storeType,
                selectedItemType = itemType,
                toastMessage = "🚀 Đã áp dụng bộ lọc mới!"
            )
        }
    }

    fun resetFilter() {
        _uiState.update {
            it.copy(
                selectedSort = "POPULAR",
                selectedPriceRange = "ALL",
                selectedMinRating = 0.0,
                selectedStoreType = "ALL_STORES",
                selectedItemType = "ALL_ITEMS",
                isVeganOnly = false,
                toastMessage = "↺ Đã khôi phục bộ lọc mặc định!"
            )
        }
    }

    private fun String.removeVietnameseAccents(): String {
        val normalized = java.text.Normalizer.normalize(this, java.text.Normalizer.Form.NFD)
        val pattern = java.util.regex.Pattern.compile("\\p{InCombiningDiacriticalMarks}+")
        return pattern.matcher(normalized).replaceAll("")
            .replace('đ', 'd')
            .replace('Đ', 'D')
    }

    private fun String.decodeTelex(): String {
        return this
            .replace("uwcs", "ức")
            .replace("uwc", "ức")
            .replace("uoc", "ước")
            .replace("aaj", "ậ").replace("aas", "ấ").replace("aaf", "ầ").replace("aar", "ẩ").replace("aax", "ẫ").replace("aa", "â").replace("aw", "ă")
            .replace("ooj", "ộ").replace("oos", "ố").replace("oof", "ồ").replace("oor", "ổ").replace("oox", "ỗ").replace("oo", "ô").replace("ow", "ơ")
            .replace("ee", "ê").replace("dd", "đ")
    }

    fun openRestaurantDetail(restaurant: RestaurantAd) {
        _uiState.update { it.copy(selectedRestaurant = restaurant) }
    }

    fun closeRestaurantDetail() {
        _uiState.update { it.copy(selectedRestaurant = null) }
    }

    private fun getMatchedItemsForStore(rest: RestaurantAd, all: List<FoodItem>): List<FoodItem> {
        val restName = rest.name.lowercase()
        return when {
            restName.contains("chè") -> all.filter { it.name.lowercase().contains("chè") }
            restName.contains("mỳ quảng") || restName.contains("mì quảng") -> all.filter { it.name.lowercase().contains("mỳ quảng") || it.name.lowercase().contains("mì quảng") }
            restName.contains("hủ tiếu") -> all.filter { it.name.lowercase().contains("hủ tiếu") }
            restName.contains("bánh canh") -> all.filter { it.name.lowercase().contains("bánh canh") }
            restName.contains("sữa hạt") || restName.contains("óc chó") -> all.filter { it.name.lowercase().contains("sữa hạt") }
            restName.contains("cần tây") || restName.contains("kale") || restName.contains("detox") || restName.contains("ép") || restName.contains("juice") || restName.contains("smoothie") -> {
                all.filter { (it.categoryId == "drinks" || it.categoryId == "water") && !it.name.lowercase().contains("cơm") && !it.name.lowercase().contains("thịt") && !it.name.lowercase().contains("phở") && !it.name.lowercase().contains("bún") }
            }
            restName.contains("mỳ ý") || restName.contains("spaghetti") -> all.filter { it.name.lowercase().contains("mỳ ý") || it.name.lowercase().contains("spaghetti") }
            restName.contains("gỏi cuốn") || restName.contains("bánh xèo") || restName.contains("bánh cuốn") -> all.filter { it.name.lowercase().contains("gỏi cuốn") || it.name.lowercase().contains("bánh xèo") || it.name.lowercase().contains("cuốn") }
            restName.contains("bánh nướng") || restName.contains("tart") || restName.contains("muffin") -> all.filter { it.name.lowercase().contains("tart") || it.name.lowercase().contains("bánh nướng") || it.name.lowercase().contains("muffin") }
            restName.contains("lẩu") -> all.filter { it.name.lowercase().contains("lẩu") }
            restName.contains("bún") -> all.filter { it.name.lowercase().contains("bún") && !it.name.lowercase().contains("phở") }
            restName.contains("phở") -> all.filter { it.name.lowercase().contains("phở") && !it.name.lowercase().contains("bún") }
            restName.contains("bánh mì") || restName.contains("bánh bao") || restName.contains("pâté") -> all.filter { it.name.lowercase().contains("bánh mì") || it.name.lowercase().contains("bánh bao") || it.name.lowercase().contains("pâté") }
            restName.contains("burger") -> all.filter { it.name.lowercase().contains("burger") }
            restName.contains("pizza") || rest.emoji == "🍕" -> all.filter { it.name.lowercase().contains("pizza") || it.categoryId == "pizza" }
            restName.contains("gà") -> all.filter { it.name.lowercase().contains("gà") || it.categoryId == "chicken" }
            restName.contains("poke") || restName.contains("sushi") -> all.filter { it.name.lowercase().contains("poke") || it.name.lowercase().contains("sushi") || it.name.lowercase().contains("cá hồi") }
            restName.contains("salad") || rest.emoji == "🥗" -> all.filter { it.name.lowercase().contains("salad") || it.categoryId == "salad" }
            restName.contains("coffee") || restName.contains("cà phê") || restName.contains("brew") || rest.emoji == "☕" -> all.filter { it.categoryId == "coffee" || it.name.lowercase().contains("cà phê") || it.name.lowercase().contains("brew") }
            restName.contains("trà trái cây") || restName.contains("trà sữa") || rest.emoji == "🧋" -> all.filter { it.categoryId == "milktea" || it.name.lowercase().contains("trà") }
            restName.contains("chay") || restName.contains("vegan") || rest.emoji == "🌱" -> all.filter { isStrictlyVegan(it) }
            restName.contains("cơm") || restName.contains("bento") || rest.emoji == "🍚" || rest.emoji == "🍛" -> all.filter { it.name.lowercase().contains("cơm") || it.categoryId == "rice" }
            restName.contains("steak") -> all.filter { it.name.lowercase().contains("steak") || it.name.lowercase().contains("bò") }
            restName.contains("cháo") -> all.filter { it.name.lowercase().contains("cháo") }
            restName.contains("súp") -> all.filter { it.name.lowercase().contains("súp") }
            else -> all.filter { it.categoryId == "rice" }
        }
    }

    val restaurantMenuItems: List<FoodItem>
        get() {
            val rest = _uiState.value.selectedRestaurant ?: return _uiState.value.allFoodItems.take(15)
            val restNameLower = rest.name.lowercase()
            val all = _uiState.value.allFoodItems

            val coreDishName = when {
                restNameLower.contains("cơm gà hải nam") -> "Cơm Gà Hải Nam"
                restNameLower.contains("cơm tấm") -> "Cơm Tấm Sườn"
                restNameLower.contains("cơm thố") -> "Cơm Thố Cháy Tỏi"
                restNameLower.contains("cơm chiên") -> "Cơm Chiên Dương Châu"
                restNameLower.contains("cơm") -> "Cơm Lứt"
                restNameLower.contains("phở bò wagyu") -> "Phở Bò Wagyu"
                restNameLower.contains("phở") -> "Phở Tươi"
                restNameLower.contains("bún bò huế") -> "Bún Bò Huế Chay"
                restNameLower.contains("bún mắm") -> "Bún Mắm Miền Tây"
                restNameLower.contains("bún riêu") -> "Bún Riêu Cua Đồng"
                restNameLower.contains("bún chả") -> "Bún Chả Hà Nội"
                restNameLower.contains("bún đậu") -> "Bún Đậu Mắm Tôm"
                restNameLower.contains("bún") -> "Bún Healthy"
                restNameLower.contains("mỳ quảng") || restNameLower.contains("mì quảng") -> "Mỳ Quảng Gà Ta"
                restNameLower.contains("mỳ ý") || restNameLower.contains("spaghetti") -> "Mỳ Ý Sốt Cà"
                restNameLower.contains("hủ tiếu") -> "Hủ Tiếu Nam Vang"
                restNameLower.contains("bánh canh") -> "Bánh Canh Cua"
                restNameLower.contains("bánh mì") -> "Bánh Mì Pâté Nấm"
                restNameLower.contains("bánh bao") -> "Bánh Bao Nguyên Cám"
                restNameLower.contains("bánh nướng") || restNameLower.contains("tart") -> "Bánh Tart Táo Nướng"
                restNameLower.contains("bánh cuốn") -> "Bánh Cuốn Tây Sơn"
                restNameLower.contains("gỏi cuốn") || restNameLower.contains("bánh xèo") -> "Gỏi Cuốn Tôm Đất"
                restNameLower.contains("burger") -> "Burger Bơ"
                restNameLower.contains("pizza") -> "Pizza Veggie Italia"
                restNameLower.contains("gà rán") || restNameLower.contains("cánh gà") -> "Gà Rán Organic No-Oil"
                restNameLower.contains("lẩu nấm") -> "Lẩu Nấm Thiên Nhiên"
                restNameLower.contains("lẩu thái") || restNameLower.contains("lẩu") -> "Lẩu Thái Chua Cay"
                restNameLower.contains("steak bò") || restNameLower.contains("steak") -> "Steak Bò Angus Mỹ"
                restNameLower.contains("cháo") -> "Cháo Yến Mạch Thịt Bằm"
                restNameLower.contains("súp cua") || restNameLower.contains("súp") -> "Súp Cua & Nấm Bờ Đông"
                restNameLower.contains("cần tây") || restNameLower.contains("kale") || restNameLower.contains("detox") || restNameLower.contains("ép") || restNameLower.contains("juice") -> "Nước Ép Cần Tây & Kale"
                restNameLower.contains("smoothie") -> "Smoothie Trái Cây Tươi"
                restNameLower.contains("trà trái cây") -> "Trà Trái Cây Tươi Dầm Dâu"
                restNameLower.contains("trà sữa") -> "Trà Sữa Jasmine Oolong"
                restNameLower.contains("matcha") -> "Trà Matcha Uji Sữa Hạt"
                restNameLower.contains("cà phê") || restNameLower.contains("coffee") || restNameLower.contains("brew") -> "Cà Phê Cold Brew Arabica"
                restNameLower.contains("sữa hạt") || restNameLower.contains("óc chó") -> "Sữa Hạt Óc Chó & Hạnh Nhân"
                restNameLower.contains("chè") -> "Chè Dưỡng Nhan Tuyết Yến"
                restNameLower.contains("poke") || restNameLower.contains("sushi") -> "Poke Bowl Cá Hồi Nauy"
                restNameLower.contains("salad") -> "Salad Rau Củ VietGAP"
                restNameLower.contains("nước suối") || restNameLower.contains("khoáng") -> "Nước Suối Tinh Khiết GreenWater"
                else -> rest.name
            }

            val rawList = getMatchedItemsForStore(rest, all).ifEmpty { all.take(12) }

            val variations = listOf(
                "Đặc Biệt Sốt Bơ Tỏi", "Hữu Cơ 100% VietGAP", "Gạo Lứt Bơ Sáp",
                "Flash Deal 15K", "Ủ Lạnh Thảo Mộc", "Nướng Mật Ong Rừng",
                "Dầm Hạt Chia", "Nguyên Cám Thơm Ngon", "Nấu Nước Cốt Dừa",
                "Chiên Không Dầu", "Ủ Lạnh 18H", "Thanh Nhiệt Giải Độc"
            )

            return rawList.mapIndexed { index, item ->
                val varText = variations[index % variations.size]
                item.copy(
                    name = "$coreDishName $varText",
                    description = "Pha chế & chế biến tươi sạch 100% nguyên chất theo công thức độc quyền của ${rest.name}."
                )
            }
        }

    val dealCategoryFoods: List<FoodItem>
        get() {
            val deal = _uiState.value.selectedDealCategory ?: return emptyList()
            val (tag, _, _) = deal
            if (tag == "all") return _uiState.value.allFoodItems
            return _uiState.value.allFoodItems.filter { food ->
                food.tags.any { it.equals(tag, ignoreCase = true) } ||
                food.name.contains(tag, ignoreCase = true) ||
                (tag.contains("9K", ignoreCase = true) && food.price <= 15000.0) ||
                (tag.contains("15K", ignoreCase = true) && food.price <= 20000.0) ||
                (tag.contains("Bữa trưa", ignoreCase = true) && (food.categoryId == "rice" || food.categoryId == "combo"))
            }
        }

    fun openDealCategory(tag: String, title: String, voucherCode: String?) {
        _uiState.update { it.copy(selectedDealCategory = Triple(tag, title, voucherCode)) }
    }

    fun closeDealCategory() {
        _uiState.update { it.copy(selectedDealCategory = null) }
    }

    val cartSubtotal: Double
        get() = _uiState.value.cartItems.sumOf { it.totalPrice }

    val deliveryFee: Double
        get() {
            val state = _uiState.value
            if (state.cartItems.isEmpty()) return 0.0
            val hasFreeshipVoucher = state.appliedVouchers.contains("FREESHIP") || state.appliedVouchers.contains("UNLIMITEDSHIP")
            return if (state.isUnlimitedMember || hasFreeshipVoucher) 0.0 else 15000.0
        }

    fun openUnlimitedModal() {
        _uiState.update { it.copy(isUnlimitedModalShowing = true) }
    }

    fun closeUnlimitedModal() {
        _uiState.update { it.copy(isUnlimitedModalShowing = false) }
    }

    fun updateUnlimitedPaymentMethod(method: String) {
        _uiState.update { it.copy(unlimitedPaymentMethod = method) }
    }

    fun startUnlimitedTrial(paymentMethod: String) {
        _uiState.update { state ->
            state.copy(
                isUnlimitedMember = true,
                isUnlimitedTrialActive = true,
                unlimitedPaymentMethod = paymentMethod,
                isUnlimitedModalShowing = false,
                toastMessage = "🎉 Kích hoạt DÙNG THỬ FREE 1 THÁNG thành công qua $paymentMethod! Tự động gia hạn 49.000đ/tháng sau 30 ngày."
            )
        }
    }

    fun payUnlimitedNow(paymentMethod: String) {
        _uiState.update { state ->
            state.copy(
                isUnlimitedMember = true,
                isUnlimitedTrialActive = false,
                unlimitedPaymentMethod = paymentMethod,
                isUnlimitedModalShowing = false,
                toastMessage = "🎉 Đã thanh toán 49.000đ qua $paymentMethod! Nâng cấp GreenFood Unlimited VIP thành công."
            )
        }
    }

    val stackedDiscountAmount: Double
        get() {
            val subtotal = cartSubtotal
            return _uiState.value.appliedVouchers.sumOf { code ->
                val rule = voucherRules[code]
                if (rule != null && subtotal >= rule.minOrderAmount) {
                    if (rule.discountPercent > 0) {
                        (subtotal * (rule.discountPercent / 100.0)).coerceAtMost(rule.maxDiscountAmount)
                    } else {
                        rule.fixedDiscount
                    }
                } else 0.0
            }
        }

    val cartTotal: Double
        get() {
            val subtotal = cartSubtotal
            val discount = stackedDiscountAmount
            val fee = deliveryFee
            return (subtotal - discount + fee).coerceAtLeast(0.0)
        }

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun onCategorySelect(categoryId: String) {
        _uiState.update { it.copy(selectedCategoryId = categoryId) }
    }

    fun toggleFavorite(foodId: String) {
        _uiState.update { state ->
            val updated = state.favoriteFoodIds.toMutableSet()
            if (updated.contains(foodId)) {
                updated.remove(foodId)
            } else {
                updated.add(foodId)
            }
            state.copy(favoriteFoodIds = updated)
        }
    }

    fun toggleFavoriteRestaurant(restaurantId: String) {
        _uiState.update { state ->
            val isFav = state.favoriteRestaurantIds.contains(restaurantId)
            val updated = if (isFav) state.favoriteRestaurantIds - restaurantId else state.favoriteRestaurantIds + restaurantId
            persistenceManager?.saveFavoriteRestaurants(updated)
            state.copy(
                favoriteRestaurantIds = updated,
                toastMessage = if (isFav) "Đã bỏ quán khỏi Yêu thích" else "❤️ Đã thêm quán vào Yêu thích!"
            )
        }
    }

    fun startOrderCheckoutCountdown() {
        val state = _uiState.value
        if (state.cartItems.isEmpty()) return
        if (state.deliveryAddress.isBlank()) {
            _uiState.update { it.copy(toastMessage = "Vui lòng nhập địa chỉ giao hàng trước khi đặt!") }
            return
        }
        _uiState.update { it.copy(isCheckoutShowing = false, isOrderCountdownShowing = true) }
    }

    fun cancelOrderCountdown() {
        _uiState.update { it.copy(isOrderCountdownShowing = false, isCheckoutShowing = true) }
    }

    fun confirmOrderNow() {
        _uiState.update { it.copy(isOrderCountdownShowing = false) }
        placeOrder()
    }

    fun openFoodDetail(foodItem: FoodItem) {
        _uiState.update { it.copy(selectedFoodForDetail = foodItem) }
    }

    fun closeFoodDetail() {
        _uiState.update { it.copy(selectedFoodForDetail = null) }
    }

    fun openCartItemEdit(cartItem: CartItem) {
        _uiState.update { it.copy(selectedCartItemForEdit = cartItem) }
    }

    fun closeCartItemEdit() {
        _uiState.update { it.copy(selectedCartItemForEdit = null) }
    }

    fun updateCartItemInPlace(
        oldCartItem: CartItem,
        newQuantity: Int,
        newSize: FoodSize,
        newToppings: List<FoodTopping>,
        newNote: String
    ) {
        _uiState.update { state ->
            val updatedList = state.cartItems.map { item ->
                if (item == oldCartItem) {
                    item.copy(
                        quantity = newQuantity,
                        selectedSize = newSize,
                        selectedToppings = newToppings,
                        note = newNote
                    )
                } else item
            }
            val newSubtotal = updatedList.sumOf { it.totalPrice }
            val (validVouchers, notice) = validateAppliedVouchers(state.appliedVouchers, newSubtotal)
            state.copy(
                cartItems = updatedList,
                selectedCartItemForEdit = null,
                appliedVouchers = validVouchers,
                toastMessage = notice ?: "Đã cập nhật ${oldCartItem.foodItem.name} trong giỏ hàng!"
            )
        }
    }

    fun addToCart(
        foodItem: FoodItem,
        quantity: Int = 1,
        size: FoodSize = foodItem.sizes.first(),
        toppings: List<FoodTopping> = emptyList(),
        note: String = ""
    ) {
        _uiState.update { state ->
            val existingIndex = state.cartItems.indexOfFirst {
                it.foodItem.id == foodItem.id &&
                        it.selectedSize.name == size.name &&
                        it.selectedToppings.map { t -> t.name }.sorted() == toppings.map { t -> t.name }.sorted()
            }

            val updatedCart = state.cartItems.toMutableList()
            if (existingIndex >= 0) {
                val existing = updatedCart[existingIndex]
                updatedCart[existingIndex] = existing.copy(quantity = existing.quantity + quantity)
            } else {
                updatedCart.add(
                    CartItem(
                        foodItem = foodItem,
                        quantity = quantity,
                        selectedSize = size,
                        selectedToppings = toppings,
                        note = note
                    )
                )
            }
            state.copy(
                cartItems = updatedCart,
                selectedFoodForDetail = null,
                toastMessage = "Đã thêm ${foodItem.name} vào giỏ hàng!"
            )
        }
    }

    fun updateCartQuantity(cartItem: CartItem, newQuantity: Int) {
        if (newQuantity <= 0) {
            removeFromCart(cartItem)
            return
        }
        _uiState.update { state ->
            val updated = state.cartItems.map {
                if (it == cartItem) it.copy(quantity = newQuantity) else it
            }
            val newSubtotal = updated.sumOf { it.totalPrice }
            val (validVouchers, notice) = validateAppliedVouchers(state.appliedVouchers, newSubtotal)
            state.copy(
                cartItems = updated,
                appliedVouchers = validVouchers,
                toastMessage = notice ?: state.toastMessage
            )
        }
    }

    fun removeFromCart(cartItem: CartItem) {
        _uiState.update { state ->
            val updated = state.cartItems.filterNot { it == cartItem }
            val newSubtotal = updated.sumOf { it.totalPrice }
            val (validVouchers, notice) = validateAppliedVouchers(state.appliedVouchers, newSubtotal)
            state.copy(
                cartItems = updated,
                appliedVouchers = validVouchers,
                toastMessage = notice ?: state.toastMessage
            )
        }
    }

    private fun validateAppliedVouchers(vouchers: Set<String>, subtotal: Double): Pair<Set<String>, String?> {
        val valid = mutableSetOf<String>()
        var removedNotice: String? = null
        val formatter = DecimalFormat("#,###đ")
        val state = _uiState.value

        vouchers.forEach { code ->
            val rule = voucherRules[code]
            if (rule != null) {
                if (rule.isUnlimitedExclusive && !state.isUnlimitedMember) {
                    removedNotice = "Đã gỡ mã $code vì tài khoản chưa đăng ký Unlimited VIP!"
                } else if (subtotal < rule.minOrderAmount) {
                    removedNotice = "Đã tự gỡ mã $code do đơn chưa đủ ${formatter.format(rule.minOrderAmount)}!"
                } else {
                    valid.add(code)
                }
            }
        }
        return Pair(valid, removedNotice)
    }

    fun applyVoucher(code: String): Boolean {
        val cleanCode = code.trim().uppercase()
        val rule = voucherRules[cleanCode]

        if (rule == null) {
            _uiState.update { it.copy(toastMessage = "Mã $cleanCode không tồn tại!") }
            return false
        }

        val state = _uiState.value

        // Unlimited Membership Check
        if (rule.isUnlimitedExclusive && !state.isUnlimitedMember) {
            _uiState.update {
                it.copy(toastMessage = "Mã $cleanCode chỉ dành riêng cho thành viên Unlimited VIP! Vui lòng bấm 'Đăng ký 49K' để sử dụng mã này.")
            }
            return false
        }

        // Min Order Amount Check
        val subtotal = cartSubtotal
        val formatter = DecimalFormat("#,###đ")

        if (subtotal < rule.minOrderAmount) {
            val needed = rule.minOrderAmount - subtotal
            _uiState.update {
                it.copy(toastMessage = "Mã $cleanCode yêu cầu đơn từ ${formatter.format(rule.minOrderAmount)} (Cần thêm ${formatter.format(needed)})!")
            }
            return false
        }

        _uiState.update { s ->
            val updated = setOf(cleanCode)
            val discountVal = if (rule.discountPercent > 0) {
                (subtotal * (rule.discountPercent / 100.0)).coerceAtMost(rule.maxDiscountAmount)
            } else {
                rule.fixedDiscount
            }
            s.copy(
                appliedVouchers = updated,
                toastMessage = "Đã áp dụng mã $cleanCode (-${formatter.format(discountVal)})!"
            )
        }
        return true
    }

    fun removeVoucher(code: String) {
        _uiState.update { state ->
            val updated = state.appliedVouchers - code
            state.copy(
                appliedVouchers = updated,
                toastMessage = "Đã bỏ áp dụng mã $code!"
            )
        }
    }

    fun openCheckout() {
        _uiState.update { it.copy(isCheckoutShowing = true) }
    }

    fun closeCheckout() {
        _uiState.update { it.copy(isCheckoutShowing = false) }
    }

    fun updateDeliveryAddress(address: String) {
        _uiState.update { it.copy(deliveryAddress = address) }
    }

    fun updateDeliveryType(type: DeliveryType) {
        _uiState.update { it.copy(deliveryType = type) }
    }

    fun updateOrderNote(note: String) {
        _uiState.update { it.copy(orderNote = note) }
    }

    fun clearAddressToForceNew() {
        _uiState.update { state ->
            state.copy(
                deliveryAddress = "",
                toastMessage = "Vui lòng nhập địa chỉ mới chưa sử dụng trước đó!"
            )
        }
    }

    fun updatePaymentMethod(method: String) {
        _uiState.update { it.copy(paymentMethod = method) }
    }

    fun placeOrder() {
        val state = _uiState.value
        if (state.cartItems.isEmpty()) return
        if (state.deliveryAddress.isBlank()) {
            _uiState.update { it.copy(toastMessage = "Vui lòng nhập địa chỉ giao hàng trước khi đặt!") }
            return
        }

        val randomOrderId = "GF-${(10000..99999).random()}"
        val freshRandomDriver = DriverGenerator.createRandomDriver()

        val newOrder = Order(
            id = randomOrderId,
            items = state.cartItems,
            subtotalPrice = cartSubtotal,
            discountAmount = stackedDiscountAmount,
            deliveryFee = deliveryFee,
            totalPrice = cartTotal,
            deliveryAddress = state.deliveryAddress,
            deliveryType = state.deliveryType,
            paymentMethod = state.paymentMethod,
            status = OrderStatus.SEARCHING_DRIVER,
            timestamp = System.currentTimeMillis(),
            note = state.orderNote,
            driverInfo = freshRandomDriver
        )

        _uiState.update {
            it.copy(
                orders = listOf(newOrder) + it.orders,
                previousUsedAddresses = it.previousUsedAddresses + state.deliveryAddress,
                cartItems = emptyList(),
                appliedVouchers = emptySet(),
                isCheckoutShowing = false,
                orderNote = "",
                orderSuccessNotification = newOrder,
                activeTab = 4 // Navigate to Orders screen
            )
        }

        // Tự động mô phỏng tiến trình giao hàng theo thời gian thực
        simulateAutoLiveDeliveryProgress(randomOrderId)
    }

    fun loginOrRegister(name: String, phone: String, email: String) {
        _uiState.update { state ->
            state.copy(
                isUserLoggedIn = true,
                userName = name,
                userPhone = phone,
                userEmail = email,
                toastMessage = "🎉 Chào mừng $name đã đăng nhập thành công!"
            )
        }
    }

    fun confirmLocationAddress(address: String) {
        _uiState.update { state ->
            state.copy(
                isLocationConfirmed = true,
                deliveryAddress = address,
                toastMessage = "📍 Địa chỉ giao hàng: $address"
            )
        }
    }

    fun logout() {
        persistenceManager?.clearSession()
        _uiState.update { state ->
            state.copy(
                isUserLoggedIn = false,
                isLocationConfirmed = false,
                isAppSettingsShowing = false,
                cartItems = emptyList(),
                orders = emptyList(),
                appliedVouchers = emptySet(),
                favoriteRestaurantIds = emptySet(),
                favoriteFoodIds = emptySet(),
                activeTab = 0,
                toastMessage = "🚪 Đã đăng xuất tài khoản thành công!"
            )
        }
    }

    fun openNotifications() {
        _uiState.update { it.copy(isNotificationsShowing = true) }
    }
    fun closeNotifications() {
        _uiState.update { it.copy(isNotificationsShowing = false) }
    }

    fun startInAppCall(name: String, subtext: String, avatarEmoji: String) {
        _uiState.update {
            it.copy(
                isCallActive = true,
                callTargetName = name,
                callTargetSubtext = subtext,
                callTargetAvatar = avatarEmoji
            )
        }
    }
    fun endInAppCall() {
        _uiState.update { it.copy(isCallActive = false) }
    }

    fun openPaymentMethods() {
        _uiState.update { it.copy(isPaymentMethodsShowing = true) }
    }
    fun closePaymentMethods() {
        _uiState.update { it.copy(isPaymentMethodsShowing = false) }
    }

    fun openHelpCenter() {
        _uiState.update { it.copy(isHelpCenterShowing = true) }
    }
    fun closeHelpCenter() {
        _uiState.update { it.copy(isHelpCenterShowing = false) }
    }

    fun openAiSupport() {
        _uiState.update { it.copy(isAiSupportShowing = true) }
    }
    fun closeAiSupport() {
        _uiState.update { it.copy(isAiSupportShowing = false) }
    }

    fun openAppSettings() {
        _uiState.update { it.copy(isAppSettingsShowing = true) }
    }
    fun closeAppSettings() {
        _uiState.update { it.copy(isAppSettingsShowing = false) }
    }

    fun toggleDarkMode(enabled: Boolean) {
        _uiState.update { state ->
            state.copy(
                isDarkMode = enabled,
                toastMessage = if (enabled) "🌙 Đã bật Giao diện Tối (Dark Mode)!" else "☀️ Đã bật Giao diện Sáng (Light Mode)!"
            )
        }
    }

    fun openVoucherPicker() {
        _uiState.update { it.copy(isVoucherPickerShowing = true) }
    }

    fun closeVoucherPicker() {
        _uiState.update { it.copy(isVoucherPickerShowing = false) }
    }

    fun openDriverChat(driverInfo: DriverInfo) {
        _uiState.update { it.copy(activeChatDriver = driverInfo) }
    }

    fun closeDriverChat() {
        _uiState.update { it.copy(activeChatDriver = null) }
    }

    fun openOrderDetail(order: Order) {
        _uiState.update { it.copy(selectedOrderForDetail = order) }
    }

    fun closeOrderDetail() {
        _uiState.update { it.copy(selectedOrderForDetail = null) }
    }

    fun onAddMoreFoodToActiveOrder() {
        _uiState.update { state ->
            state.copy(
                activeTab = 0, // Go to Home tab to pick additional foods
                appliedVouchers = state.appliedVouchers + "ADDMORE20",
                toastMessage = "🎁 Khuyến mãi đặt thêm món: Đã áp dụng mã ADDMORE20 (Giảm 20.000đ & Freeship 0đ)!"
            )
        }
    }

    fun openDeliveredNotification(order: Order) {
        _uiState.update { it.copy(deliveredOrderNotification = order) }
    }

    fun dismissDeliveredNotification() {
        _uiState.update { it.copy(deliveredOrderNotification = null) }
    }

    private fun simulateAutoLiveDeliveryProgress(orderId: String) {
        viewModelScope.launch {
            // Bước 1: Đang tìm xế (1/7) -> Bước 2: Tài xế nhận đơn (2/7) (sau 6s)
            delay(6000)
            updateOrderStatus(orderId, OrderStatus.DRIVER_ACCEPTED)

            // Bước 2 -> Bước 3: Tài xế đến quán (3/7) (sau 8s)
            delay(8000)
            updateOrderStatus(orderId, OrderStatus.ARRIVED_RESTAURANT)

            // Bước 3 -> Bước 4: Tài xế đã lấy đơn (4/7) (sau 8s)
            delay(8000)
            updateOrderStatus(orderId, OrderStatus.PICKED_UP)

            // Bước 4 -> Bước 5: Đang di chuyển trên đường giao hàng (5/7) (sau 8s)
            delay(8000)
            updateOrderStatus(orderId, OrderStatus.DELIVERING_MAP)

            // Bước 5 -> Bước 6: ĐÃ ĐẾN ĐIỂM GIAO 🏠 (Xe đỗ ngay logo nhà khách!) (sau 8s)
            delay(8000)
            updateOrderStatus(orderId, OrderStatus.ARRIVED_CUSTOMER)

            // Bước 6: TẠI NGÔI NHÀ 🏠 -> TỰ ĐỘNG BẬT CUỘC GỌI GIẢ LẬP TÀI XẾ GỌI KHÁCH TRONG 10S!
            val targetOrder = _uiState.value.orders.find { it.id == orderId }
            if (targetOrder != null) {
                val driver = targetOrder.driverInfo
                startInAppCall(
                    driver.name,
                    "📍 Tài xế đã tới nhà bạn! 📞 Đang gọi báo nhận món...",
                    driver.avatarEmoji
                )
            }

            // Gọi điện trong 10s -> Tắt máy -> Chờ 5s -> Chuyển sang Bước 7: Giao hàng thành công (COMPLETED)
            delay(10000)
            endInAppCall()
            _uiState.update { it.copy(toastMessage = "📍 Khách đã nghe máy. Đang hoàn tất giao hàng...") }
            delay(5000)
            updateOrderStatus(orderId, OrderStatus.COMPLETED)

            val completedOrder = _uiState.value.orders.find { it.id == orderId }
            if (completedOrder != null) {
                _uiState.update {
                    it.copy(
                        deliveredOrderNotification = completedOrder,
                        toastMessage = "🎉 Đơn hàng $orderId đã giao thành công!"
                    )
                }
            }
        }
    }

    fun dismissOrderSuccess() {
        _uiState.update { it.copy(orderSuccessNotification = null) }
    }

    fun updateOrderStatus(orderId: String, newStatus: OrderStatus) {
        _uiState.update { state ->
            val updatedOrders = state.orders.map { order ->
                if (order.id == orderId) {
                    order.copy(status = newStatus)
                } else {
                    order
                }
            }
            state.copy(
                orders = updatedOrders,
                toastMessage = "Đơn $orderId đã chuyển sang '${newStatus.displayName}'!"
            )
        }
    }

    fun advanceOrderStatus(orderId: String) {
        _uiState.update { state ->
            val updatedOrders = state.orders.map { order ->
                if (order.id == orderId) {
                    val nextStatus = when (order.status) {
                        OrderStatus.SEARCHING_DRIVER -> OrderStatus.DRIVER_ACCEPTED
                        OrderStatus.DRIVER_ACCEPTED -> OrderStatus.ARRIVED_RESTAURANT
                        OrderStatus.ARRIVED_RESTAURANT -> OrderStatus.PICKED_UP
                        OrderStatus.PICKED_UP -> OrderStatus.DELIVERING_MAP
                        OrderStatus.DELIVERING_MAP -> OrderStatus.ARRIVED_CUSTOMER
                        OrderStatus.ARRIVED_CUSTOMER -> OrderStatus.COMPLETED
                        OrderStatus.COMPLETED -> OrderStatus.COMPLETED
                        OrderStatus.CANCELLED -> OrderStatus.CANCELLED
                    }
                    order.copy(status = nextStatus)
                } else {
                    order
                }
            }
            val targetOrder = updatedOrders.find { it.id == orderId }
            state.copy(
                orders = updatedOrders,
                toastMessage = "Trạng thái đơn: '${targetOrder?.status?.displayName}'!"
            )
        }
    }

    fun reorder(order: Order) {
        _uiState.update { state ->
            val updatedCart = state.cartItems.toMutableList()
            order.items.forEach { item ->
                updatedCart.add(item.copy())
            }
            state.copy(
                cartItems = updatedCart,
                activeTab = 2, // Go to cart tab
                toastMessage = "Đã thêm món từ đơn ${order.id} vào giỏ hàng!"
            )
        }
    }

    fun setActiveTab(index: Int) {
        _uiState.update { it.copy(activeTab = index) }
    }

    fun clearToast() {
        _uiState.update { it.copy(toastMessage = null) }
    }
}

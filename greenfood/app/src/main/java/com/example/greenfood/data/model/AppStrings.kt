package com.example.greenfood.data.model

object AppStrings {
    fun get(key: String, isEnglish: Boolean): String {
        return when (key) {
            "tab_home" -> if (isEnglish) "Home" else "Trang chủ"
            "tab_search" -> if (isEnglish) "Search" else "Tìm kiếm"
            "tab_cart" -> if (isEnglish) "Cart" else "Giỏ hàng"
            "tab_favorites" -> if (isEnglish) "Favorites" else "Yêu thích"
            "tab_orders" -> if (isEnglish) "Orders" else "Đơn hàng"
            "tab_profile" -> if (isEnglish) "Profile" else "Tôi"

            "home_filter_title" -> if (isEnglish) "Advanced Filter (Price, Rating)" else "Bộ Lọc Nâng Cao (Giá, Rating)"
            "home_filter_btn" -> if (isEnglish) "Filter Stores >" else "Lọc quán >"
            "home_store_list_title" -> if (isEnglish) "✨ All Recommended Restaurants" else "✨ Danh Sách Các Quán Ăn"

            "login_title" -> if (isEnglish) "Login to enjoy fresh healthy meals 🥗" else "Đăng nhập thưởng thức món ngon tươi sạch 🥗"
            "register_title" -> if (isEnglish) "Register new account • Get 100K Voucher 🎁" else "Đăng ký tài khoản mới • Tặng Voucher 100K 🎁"
            "login_btn" -> if (isEnglish) "🚀 LOGIN" else "🚀 ĐĂNG NHẬP"
            "register_btn" -> if (isEnglish) "🌱 REGISTER" else "🌱 ĐĂNG KÝ"
            "forgot_password" -> if (isEnglish) "🔑 Forgot Password?" else "🔑 Quên mật khẩu?"

            "cart_title" -> if (isEnglish) "Shopping Cart" else "Giỏ hàng món ăn"
            "checkout_btn" -> if (isEnglish) "Confirm & Place Order" else "Xác Nhận & Đặt Hàng Ngay"
            "view_cart_btn" -> if (isEnglish) "🛒 View Cart & Checkout" else "🛒 Xem Giỏ Hàng & Thanh Toán"

            "settings_title" -> if (isEnglish) "Settings & Account Security" else "Cài Đặt & Bảo Mật Tài Khoản"
            "language_setting" -> if (isEnglish) "Display Language" else "Ngôn ngữ hiển thị"
            "logout_btn" -> if (isEnglish) "🚪 Logout Account" else "🚪 Đăng Xuất Tài Khoản"

            else -> key
        }
    }
}

package com.example.greenfood.data.model

enum class OrderStatus(val displayName: String, val step: Int, val description: String, val emoji: String) {
    SEARCHING_DRIVER("Đang tìm tài xế", 1, "Hệ thống đang định vị tài xế công nghệ gần nhất...", "🔍"),
    DRIVER_ACCEPTED("Tài xế đã nhận đơn", 2, "Tài xế đã nhận đơn & đang di chuyển đến quán", "🛵"),
    ARRIVED_RESTAURANT("Tài xế đã đến quán", 3, "Tài xế đang đợi bếp chuẩn bị món ăn...", "🏪"),
    PICKED_UP("Tài xế đã lấy đơn hàng", 4, "Tài xế đã kiểm tra bọc giữ nhiệt & lấy đơn hàng", "📦"),
    DELIVERING_MAP("Đang giao đến bạn", 5, "Tài xế đang trên đường di chuyển đến nhà bạn", "🗺️"),
    ARRIVED_CUSTOMER("Đã đến điểm giao", 6, "Tài xế đã đỗ tại nhà bạn & đang gọi điện thoại báo nhận món!", "📍"),
    COMPLETED("Giao hàng thành công", 7, "Đơn hàng đã được giao thành công. Chúc bạn ngon miệng!", "🎉"),
    CANCELLED("Đã hủy đơn", 0, "Đơn hàng đã bị hủy", "❌")
}

enum class DeliveryType(val displayName: String, val description: String, val emoji: String) {
    DIRECT("Giao trực tiếp", "Tài xế giao tận tay người nhận, gọi điện khi tới nơi", "🚚"),
    INDIRECT("Giao gián tiếp", "Để tại chốt bảo vệ / bàn lễ tân / treo trước cửa", "📦")
}

data class DriverInfo(
    val name: String = "Nguyễn Văn Tài",
    val phone: String = "0908 888 999",
    val avatarEmoji: String = "👨‍✈️",
    val vehicleModel: String = "Honda Wave RSX Black",
    val licensePlate: String = "59-X1 888.99",
    val rating: Double = 4.9,
    val totalTrips: Int = 1280
)

object DriverGenerator {
    private val firstNames = listOf("Nguyễn", "Lê", "Trần", "Phạm", "Vũ", "Đặng", "Bùi", "Đỗ", "Hồ", "Ngô", "Huỳnh", "Phan")
    private val middleNames = listOf("Văn", "Hoàng", "Quốc", "Minh", "Đức", "Thành", "Hữu", "Tấn", "Tuấn", "Gia", "Thanh")
    private val lastNames = listOf("Tài", "Nam", "Bảo", "Tuấn", "Anh", "Duy", "Khang", "Hùng", "Long", "Thắng", "Đạt", "Sơn", "Phúc", "Lâm")

    private val avatars = listOf("👨‍✈️", "🛵", "👨‍🦱", "⚡", "🧢", "👨‍🦰", "🏍️")

    private val vehicleModels = listOf(
        "Honda Wave Alpha", "Yamaha Exciter 150", "Honda Air Blade 125",
        "VinFast Feliz EV", "Honda Vision", "Yamaha Grande Hybrid",
        "Honda SH Mode", "Suzuki Raider 150", "Honda Winner X"
    )

    private val colors = listOf("Đen", "Đỏ", "Xanh Dương", "Trắng", "Bạc", "Xám Ghi")
    private val plateDistricts = listOf("K1", "F2", "S3", "E1", "V8", "P1", "H5", "T9", "B4")

    fun createRandomDriver(): DriverInfo {
        val name = "${firstNames.random()} ${middleNames.random()} ${lastNames.random()}"
        val phone = "09${(10000000..99999999).random()}"
        val vehicle = "${vehicleModels.random()} ${colors.random()}"
        val plate = "59-${plateDistricts.random()} ${(10..99).random()}.${(100..999).random()}"
        val rating = (47..50).random() / 10.0
        val trips = (350..2800).random()
        val avatar = avatars.random()

        return DriverInfo(
            name = name,
            phone = phone,
            avatarEmoji = avatar,
            vehicleModel = vehicle,
            licensePlate = plate,
            rating = rating,
            totalTrips = trips
        )
    }
}

data class Order(
    val id: String,
    val items: List<CartItem>,
    val subtotalPrice: Double,
    val discountAmount: Double = 0.0,
    val deliveryFee: Double = 15000.0,
    val totalPrice: Double,
    val deliveryAddress: String,
    val deliveryType: DeliveryType = DeliveryType.DIRECT,
    val paymentMethod: String,
    val status: OrderStatus = OrderStatus.SEARCHING_DRIVER,
    val timestamp: Long = System.currentTimeMillis(),
    val note: String = "",
    val driverInfo: DriverInfo = DriverGenerator.createRandomDriver()
)

package com.example.greenfood.ui.screens

import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenfood.data.model.DriverInfo
import com.example.greenfood.data.model.Order
import com.example.greenfood.data.model.OrderStatus
import com.example.greenfood.ui.theme.GreenContainer
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent
import java.text.DecimalFormat

@Composable
fun OrdersScreen(
    orders: List<Order>,
    onReorderClick: (Order) -> Unit,
    onOpenChat: (DriverInfo) -> Unit = {},
    onOpenDeliveredNotification: (Order) -> Unit = {},
    onOpenOrderDetail: (Order) -> Unit = {},
    onAddMoreFoodClick: () -> Unit = {},
    onStartCall: (name: String, subtext: String, avatarEmoji: String) -> Unit = { _, _, _ -> },
    onAdvanceOrderStatus: (orderId: String) -> Unit = {},
    onUpdateOrderStatus: (orderId: String, newStatus: OrderStatus) -> Unit = { _, _ -> }
) {
    val formatter = DecimalFormat("#,###đ")

    val activeOrders = orders.filter { it.status != OrderStatus.COMPLETED && it.status != OrderStatus.CANCELLED }
    val pastOrders = orders.filter { it.status == OrderStatus.COMPLETED || it.status == OrderStatus.CANCELLED }

    if (orders.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(GreenContainer, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Receipt,
                        contentDescription = null,
                        tint = GreenPrimary,
                        modifier = Modifier.size(54.dp)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Bạn chưa có đơn hàng nào",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Đặt món ngay để thưởng thức đồ ăn healthy giao tận nơi!",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Active Orders Section
            if (activeOrders.isNotEmpty()) {
                item {
                    Text(
                        text = "Theo dõi đơn hàng thời gian thực 🛵",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                items(activeOrders) { order ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            // Order ID & Status Header
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "Mã đơn: ${order.id}",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp,
                                        color = GreenPrimary
                                    )
                                    Text(
                                        text = "${order.status.emoji} ${order.status.displayName}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = OrangeAccent
                                    )
                                }

                                Surface(
                                    color = OrangeAccent.copy(alpha = 0.15f),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = "Bước ${order.status.step}/7",
                                        color = OrangeAccent,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // 6-Step Real-time Stepper
                            RealtimeOrderStepper(
                                currentStep = order.status.step,
                                onStepClick = { targetStep ->
                                    val newStatus = when (targetStep) {
                                        1 -> OrderStatus.SEARCHING_DRIVER
                                        2 -> OrderStatus.DRIVER_ACCEPTED
                                        3 -> OrderStatus.ARRIVED_RESTAURANT
                                        4 -> OrderStatus.PICKED_UP
                                        5 -> OrderStatus.DELIVERING_MAP
                                        6 -> OrderStatus.COMPLETED
                                        else -> OrderStatus.SEARCHING_DRIVER
                                    }
                                    onUpdateOrderStatus(order.id, newStatus)
                                }
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            // Driver Info Card (Displays if driver accepted, i.e. step >= 2)
                            if (order.status.step >= 2) {
                                DriverInfoCard(
                                    driverInfo = order.driverInfo,
                                    onOpenChat = onOpenChat,
                                    onStartCall = onStartCall
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                            }

                            // Live Map Route Visualization (Displays if step >= 2, highlighted on step 5)
                            if (order.status.step >= 2) {
                                LiveDeliveryMapCard(
                                    currentStep = order.status.step,
                                    deliveryAddress = order.deliveryAddress,
                                    driverName = order.driverInfo.name
                                )
                                Spacer(modifier = Modifier.height(12.dp))

                                // Bảng Đặt Thêm Đồ Ăn Trong Lúc Giao
                                AddMoreFoodBanner(onAddMoreFoodClick = onAddMoreFoodClick)
                                Spacer(modifier = Modifier.height(12.dp))
                            }

                            // Live Progress Status Banner
                            if (order.status != OrderStatus.COMPLETED && order.status != OrderStatus.CANCELLED) {
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = GreenContainer.copy(alpha = 0.5f)),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 12.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "⚡ Đơn hàng đang được xử lý & giao hàng tự động theo thời gian thực",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = GreenPrimary
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                            HorizontalDivider()
                            Spacer(modifier = Modifier.height(12.dp))

                            // Items Summary List
                            order.items.forEach { item ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 2.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "${item.foodItem.emoji} ${item.foodItem.name} (x${item.quantity})",
                                        fontSize = 13.sp
                                    )
                                    Text(
                                        text = formatter.format(item.totalPrice),
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Giao đến: ${order.deliveryAddress}",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Tổng: ${formatter.format(order.totalPrice)}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = GreenPrimary
                                )
                            }
                        }
                    }
                }
            }

            // History Section (Only displays when NO active delivery is in progress)
            if (pastOrders.isNotEmpty() && activeOrders.isEmpty()) {
                item {
                    Text(
                        text = "Lịch sử đơn hàng đã giao 📜",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                items(pastOrders) { order ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenOrderDetail(order) },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            // Header: Order ID & Status Badge
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = "Mã đơn: ${order.id}", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = GreenPrimary)
                                    Text(
                                        text = "👨‍✈️ Tài xế: ${order.driverInfo.name} (${order.driverInfo.vehicleModel})",
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                Surface(
                                    color = GreenContainer,
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "✅ ${order.status.displayName}",
                                        color = GreenPrimary,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp,
                                        maxLines = 1,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Food Items List Thumbnails (HÌNH ẢNH MÓN ĂN HIỂN THỊ RÕ RÀNG)
                            order.items.forEach { item ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                        Box(
                                            modifier = Modifier
                                                .size(36.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(MaterialTheme.colorScheme.primaryContainer),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(text = item.foodItem.emoji, fontSize = 20.sp)
                                        }

                                        Spacer(modifier = Modifier.width(10.dp))

                                        Column {
                                            Text(
                                                text = item.foodItem.name,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 13.sp,
                                                maxLines = 1
                                            )
                                            Text(
                                                text = "x${item.quantity} • ${item.selectedSize.name}" +
                                                        if (item.selectedToppings.isNotEmpty()) " • +${item.selectedToppings.size} topping" else "",
                                                fontSize = 11.sp,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }

                                    Text(
                                        text = formatter.format(item.totalPrice),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            HorizontalDivider()
                            Spacer(modifier = Modifier.height(10.dp))

                            // Price Total & Action Buttons
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(text = "Tổng thanh toán", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text(
                                        text = formatter.format(order.totalPrice),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = GreenPrimary
                                    )
                                }

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = OrangeAccent.copy(alpha = 0.15f),
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.clickable { onOpenChat(order.driverInfo) }
                                    ) {
                                        Text(
                                            text = "💬 Chat xế",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = OrangeAccent,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                        )
                                    }

                                    Button(
                                        onClick = { onOpenDeliveredNotification(order) },
                                        shape = RoundedCornerShape(8.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = OrangeAccent),
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(text = "⭐ Đánh giá", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }

                                    OutlinedButton(
                                        onClick = { onReorderClick(order) },
                                        shape = RoundedCornerShape(8.dp),
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Refresh,
                                            contentDescription = null,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(3.dp))
                                        Text(text = "Đặt lại", fontSize = 11.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// Driver Info Profile Card
@Composable
fun DriverInfoCard(
    driverInfo: DriverInfo,
    onOpenChat: (DriverInfo) -> Unit = {},
    onStartCall: (name: String, subtext: String, avatarEmoji: String) -> Unit = { _, _, _ -> }
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE8F5E9)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = driverInfo.avatarEmoji, fontSize = 26.sp)
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = driverInfo.name,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Text(
                        text = "🛵 ${driverInfo.vehicleModel}",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "🏷️ Biển số: ${driverInfo.licensePlate}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary
                    )
                    Text(
                        text = "⭐ ${driverInfo.rating} (${driverInfo.totalTrips} chuyến)",
                        fontSize = 10.sp,
                        color = OrangeAccent,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Surface(
                    color = GreenPrimary,
                    shape = CircleShape,
                    modifier = Modifier.size(36.dp)
                ) {
                    IconButton(onClick = {
                        onStartCall(
                            driverInfo.name,
                            "${driverInfo.vehicleModel} • ${driverInfo.licensePlate}",
                            driverInfo.avatarEmoji
                        )
                    }) {
                        Icon(imageVector = Icons.Default.Call, contentDescription = "Gọi điện", tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }

                Surface(
                    color = OrangeAccent,
                    shape = CircleShape,
                    modifier = Modifier.size(36.dp)
                ) {
                    IconButton(onClick = { onOpenChat(driverInfo) }) {
                        Icon(imageVector = Icons.Default.Message, contentDescription = "Nhắn tin", tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
}

// Interactive Live Map Card with Scooter Marker starting at Far Left!
@Composable
fun LiveDeliveryMapCard(
    currentStep: Int,
    deliveryAddress: String,
    driverName: String
) {
    // 0.0f = Far Left Start, 0.5f = Center Restaurant, 1.0f = Far Right Customer
    val targetFraction = when (currentStep) {
        1 -> 0.0f   // Scooter starts AT FAR LEFT (x = 0%)
        2 -> 0.25f  // Scooter driving from Far Left to Center Restaurant
        3 -> 0.50f  // Scooter arrives at Center Restaurant 🏪 in Middle
        4 -> 0.50f  // Scooter picking up food at Center Restaurant 🏪
        5 -> 0.75f  // Scooter driving from Center Restaurant to Far Right Customer House 🏠
        6 -> 1.00f  // Scooter arrives AT FAR RIGHT CUSTOMER HOUSE 🏠
        7 -> 1.00f  // Scooter Delivery Completed 🎉
        else -> 0.0f
    }

    val animatedFraction by animateFloatAsState(
        targetValue = targetFraction,
        animationSpec = tween(durationMillis = 1200, easing = LinearOutSlowInEasing),
        label = "DriverMapPosition"
    )

    val statusSubtitle = when (currentStep) {
        1 -> "🔍 Tài xế đang ở vị trí xuất phát..."
        2 -> "🛵 Tài xế $driverName đã nhận đơn & đang di chuyển ĐẾN QUÁN 🏪"
        3 -> "🏪 Tài xế $driverName ĐÃ ĐẾN QUÁN 🏪 (Đang chờ lấy món)"
        4 -> "📦 Tài xế đã nhận món từ quán & bắt đầu di chuyển đến nhà bạn"
        5 -> "🗺️ Tài xế đang trên đường giao TỪ QUÁN 🏪 ĐẾN NHÀ BẠN 🏠"
        6 -> "📍 Tài xế $driverName ĐÃ ĐẾN ĐIỂM GIAO 🏠 📞 Đang gọi điện thoại báo nhận món (10s)..."
        7 -> "🎉 Đã giao hàng thành công đến $deliveryAddress!"
        else -> ""
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
        border = BorderStroke(1.5.dp, GreenPrimary),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(imageVector = Icons.Default.Map, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Bản Đồ Giao Hàng Live (Google Maps API)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = GreenPrimary,
                        maxLines = 1
                    )
                }

                Spacer(modifier = Modifier.width(6.dp))

                Surface(
                    color = GreenPrimary,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = if (currentStep == 5) "🗺️ Đang giao" else if (currentStep == 6) "📍 Đã đến nhà" else if (currentStep == 7) "🎉 Hoàn tất" else "⏱️ Dự kiến 10 phút",
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Address Subtitle
            Text(
                text = "📍 $statusSubtitle",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32),
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Canvas Map Route Visualizer (Scooter Marker starts AT FAR LEFT!)
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(115.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFFDCEDC8))
            ) {
                val totalWidth = maxWidth - 70.dp
                val driverOffsetX = (totalWidth * animatedFraction).coerceIn(0.dp, totalWidth)

                // Route Line Canvas (Far Left Start -> Center Restaurant -> Far Right Customer)
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val pathEffect = PathEffect.dashPathEffect(floatArrayOf(15f, 15f), 0f)
                    drawLine(
                        color = Color(0xFF2E7D32),
                        start = Offset(35f, size.height / 2 + 10f),
                        end = Offset(size.width - 35f, size.height / 2 + 10f),
                        strokeWidth = 6f,
                        pathEffect = pathEffect
                    )
                }

                // 1. PIN GIỮA: Quán ăn Bếp GreenFood (Fixed Center)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.align(Alignment.Center)
                ) {
                    Text(text = "🏪", fontSize = 26.sp)
                    Text(text = "Quán ăn", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
                }

                // 2. PIN PHẢI: Địa chỉ Nhà Bạn (Fixed Right)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 8.dp)
                ) {
                    Text(text = "🏠", fontSize = 26.sp)
                    Text(text = "Nhà bạn", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
                }

                // 3. BIỂU TƯỢNG XE MÁY TÀI XẾ 🛵 NẰM Ở ĐẦU TRÁI (x = 0dp -> Giữa Quán -> Phải Nhà Khách!)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .offset(x = driverOffsetX, y = (-14).dp)
                ) {
                    Surface(
                        color = OrangeAccent,
                        shape = CircleShape,
                        shadowElevation = 6.dp
                    ) {
                        Text(text = "🛵", fontSize = 20.sp, modifier = Modifier.padding(4.dp))
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Surface(
                        color = Color.White.copy(alpha = 0.95f),
                        shape = RoundedCornerShape(6.dp),
                        shadowElevation = 2.dp
                    ) {
                        Text(
                            text = if (animatedFraction < 0.1f) "📍 Xế xuất phát" else driverName,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = OrangeAccent,
                            maxLines = 1,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Real Google Maps Route Info
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🏠 Địa chỉ thực tế: $deliveryAddress",
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "🗺️ Tổng 3.2 km",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = GreenPrimary
                )
            }
        }
    }
}

@Composable
fun AddMoreFoodBanner(
    onAddMoreFoodClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
        border = BorderStroke(1.5.dp, Color(0xFFFF8F00))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = "➕", fontSize = 24.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "Đặt thêm món vào đơn đang giao",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color(0xFFE65100)
                        )
                        Text(
                            text = "Tài xế đang ở quán! Bổ sung thêm trà sữa, tráng miệng...",
                            fontSize = 11.sp,
                            color = Color(0xFFF57C00)
                        )
                    }
                }

                Button(
                    onClick = onAddMoreFoodClick,
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF8F00)),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text("➕ Đặt thêm", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(color = Color(0xFFFFE0B2))
            Spacer(modifier = Modifier.height(8.dp))

            Surface(
                color = Color(0xFFFFE0B2),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "🎁 ", fontSize = 13.sp)
                    Text(
                        text = "Tặng mã ADDMORE20: Giảm ngay 20.000đ & Freeship 0đ cho món đặt thêm!",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE65100)
                    )
                }
            }
        }
    }
}

// 7-Step 2-Row Real-time Stepper
@Composable
fun RealtimeOrderStepper(
    currentStep: Int,
    onStepClick: (Int) -> Unit = {}
) {
    val row1Steps = listOf(
        Triple("1. Tìm xế", Icons.Default.Search, 1),
        Triple("2. Nhận đơn", Icons.Default.Person, 2),
        Triple("3. Đến quán", Icons.Default.Store, 3),
        Triple("4. Lấy đơn", Icons.Default.Receipt, 4)
    )

    val row2Steps = listOf(
        Triple("5. Đang giao", Icons.Default.DeliveryDining, 5),
        Triple("6. Đến nơi", Icons.Default.LocationOn, 6),
        Triple("7. Thành công", Icons.Default.CheckCircle, 7)
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Hàng 1 (Bước 1 - 4)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            row1Steps.forEach { (label, icon, stepNumber) ->
                val isPassed = currentStep >= stepNumber
                val isCurrent = currentStep == stepNumber

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onStepClick(stepNumber) }
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(
                                if (isPassed) GreenPrimary else MaterialTheme.colorScheme.surfaceVariant
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = label,
                            tint = if (isPassed) Color.White else Color.Gray,
                            modifier = Modifier.size(17.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(3.dp))

                    Text(
                        text = label,
                        fontSize = 10.sp,
                        fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                        color = if (isPassed) GreenPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
            }
        }

        // Hàng 2 (Bước 5 - 7)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            row2Steps.forEach { (label, icon, stepNumber) ->
                val isPassed = currentStep >= stepNumber
                val isCurrent = currentStep == stepNumber

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onStepClick(stepNumber) }
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(
                                if (isPassed) GreenPrimary else MaterialTheme.colorScheme.surfaceVariant
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = label,
                            tint = if (isPassed) Color.White else Color.Gray,
                            modifier = Modifier.size(17.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(3.dp))

                    Text(
                        text = label,
                        fontSize = 10.sp,
                        fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                        color = if (isPassed) GreenPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

package com.example.greenfood.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenfood.data.model.CartItem
import com.example.greenfood.ui.theme.GreenContainer
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent
import androidx.compose.runtime.saveable.rememberSaveable
import java.text.DecimalFormat

@Composable
fun CartScreen(
    cartItems: List<CartItem>,
    subtotal: Double,
    deliveryFee: Double,
    discountAmount: Double,
    totalPrice: Double,
    appliedVouchers: Set<String>,
    isUnlimitedMember: Boolean = true,
    onUpdateQuantity: (CartItem, Int) -> Unit,
    onRemoveItem: (CartItem) -> Unit,
    onEditCartItem: (CartItem) -> Unit = {},
    onApplyVoucher: (String) -> Unit,
    onRemoveVoucher: (String) -> Unit,
    onOpenVoucherPicker: () -> Unit = {},
    onSubscribeUnlimited: () -> Unit = {},
    onCheckoutClick: () -> Unit,
    onExploreMenuClick: () -> Unit
) {
    val formatter = DecimalFormat("#,###đ")

    if (cartItems.isEmpty()) {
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
                        imageVector = Icons.Default.ShoppingBag,
                        contentDescription = null,
                        tint = GreenPrimary,
                        modifier = Modifier.size(54.dp)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Giỏ hàng của bạn đang trống",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Hãy thêm những món ăn healthy tươi ngon từ GreenFood!",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = onExploreMenuClick,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                ) {
                    Text(text = "Khám phá thực đơn ngay", fontWeight = FontWeight.Bold)
                }
            }
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            // Cart Item List
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        text = "Giỏ hàng món ăn (${cartItems.sumOf { it.quantity }})",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                items(cartItems) { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onEditCartItem(item) },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Food Emoji Graphic
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = item.foodItem.emoji, fontSize = 32.sp)
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            // Details
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.foodItem.name,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    maxLines = 1
                                )
                                Text(
                                    text = "Kích cỡ: ${item.selectedSize.name}",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (item.selectedToppings.isNotEmpty()) {
                                    Text(
                                        text = "Topping: ${item.selectedToppings.joinToString { it.name }}",
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (item.note.isNotBlank()) {
                                    Text(
                                        text = "📝 Ghi chú: ${item.note}",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = OrangeAccent
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = formatter.format(item.totalPrice),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = GreenPrimary
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Surface(
                                        color = GreenContainer,
                                        shape = RoundedCornerShape(6.dp),
                                        modifier = Modifier.clickable { onEditCartItem(item) }
                                    ) {
                                        Text(
                                            text = "✏️ Sửa tùy chọn",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = GreenPrimary,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }

                            // Quantity Picker + Delete
                            Column(horizontalAlignment = Alignment.End) {
                                IconButton(
                                    onClick = { onRemoveItem(item) },
                                    modifier = Modifier.size(24.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Xóa món",
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
                                        .padding(horizontal = 4.dp, vertical = 2.dp)
                                ) {
                                    IconButton(
                                        onClick = { onUpdateQuantity(item, item.quantity - 1) },
                                        modifier = Modifier.size(24.dp)
                                    ) {
                                        Icon(imageVector = Icons.Default.Remove, contentDescription = null, modifier = Modifier.size(14.dp))
                                    }

                                    Text(
                                        text = "${item.quantity}",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 6.dp)
                                    )

                                    IconButton(
                                        onClick = { onUpdateQuantity(item, item.quantity + 1) },
                                        modifier = Modifier.size(24.dp)
                                    ) {
                                        Icon(imageVector = Icons.Default.Add, contentDescription = null, modifier = Modifier.size(14.dp))
                                    }
                                }
                            }
                        }
                    }
                }

                // Unlimited VIP Promo Banner
                item {
                    UnlimitedBannerCard(
                        isUnlimitedMember = isUnlimitedMember,
                        onSubscribeUnlimited = onSubscribeUnlimited,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                // Voucher Input Box
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.LocalOffer, contentDescription = null, tint = OrangeAccent, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "Mã ưu đãi / Voucher (Có thể cộng dồn mã)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            // Applied Vouchers List (Stacking)
                            if (appliedVouchers.isNotEmpty()) {
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    appliedVouchers.forEach { code ->
                                        val voucherDiscount = when (code) {
                                            "UNLIMITED50" -> (subtotal * 0.50).coerceAtMost(100000.0)
                                            "UNLIMITEDSHIP" -> 25000.0
                                            "UNLIMITEDVIP" -> 35000.0
                                            "SALAD20" -> 20000.0
                                            "BURGER15" -> 15000.0
                                            "PIZZA25" -> 25000.0
                                            "CHICKEN10" -> 10000.0
                                            "GREEN30" -> (subtotal * 0.30).coerceAtMost(50000.0)
                                            "FREESHIP" -> 25000.0
                                            "HEALTHY25" -> (subtotal * 0.25).coerceAtMost(40000.0)
                                            "GREEN2025" -> 20000.0
                                            "DEAL9K" -> 10000.0
                                            "DEAL15K" -> 15000.0
                                            "TRUA39K" -> 20000.0
                                            "DON39K" -> 15000.0
                                            else -> 0.0
                                        }
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(OrangeAccent.copy(alpha = 0.15f), RoundedCornerShape(10.dp))
                                                .padding(horizontal = 10.dp, vertical = 4.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = if (code.startsWith("UNLIMITED")) "👑 Mã $code: -${formatter.format(voucherDiscount)}" else "🎉 Mã $code: -${formatter.format(voucherDiscount)}",
                                                fontWeight = FontWeight.Bold,
                                                color = if (code.startsWith("UNLIMITED")) Color(0xFFFF8F00) else OrangeAccent,
                                                fontSize = 12.sp
                                            )
                                            TextButton(onClick = { onRemoveVoucher(code) }) {
                                                Text(text = "Bỏ mã", color = MaterialTheme.colorScheme.error, fontSize = 11.sp)
                                            }
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                            }

                            // Voucher Selection Trigger Card
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenVoucherPicker() },
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                                border = BorderStroke(1.5.dp, OrangeAccent)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(text = "🎟️", fontSize = 24.sp)
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column {
                                            Text(
                                                text = if (appliedVouchers.isNotEmpty()) "Đã áp dụng ${appliedVouchers.size} mã Voucher" else "Chọn mã Voucher giảm giá",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 14.sp,
                                                color = Color(0xFFE65100)
                                            )
                                            Text(
                                                text = if (appliedVouchers.isNotEmpty()) "Mã: ${appliedVouchers.joinToString()}" else "Bấm để xem kho 32+ mã ưu đãi khả dụng",
                                                fontSize = 11.sp,
                                                color = Color(0xFFF57C00)
                                            )
                                        }
                                    }

                                    Surface(
                                        color = OrangeAccent,
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = "Chọn mã >",
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Check active categories in cart for store-specific vouchers
                            val activeStoreVouchers = buildList {
                                if (cartItems.any { it.foodItem.categoryId == "salad" }) {
                                    add("SALAD20")
                                    add("SALADFIT")
                                }
                                if (cartItems.any { it.foodItem.categoryId == "burger" }) {
                                    add("BURGER15")
                                    add("BURGERCOMBO")
                                }
                                if (cartItems.any { it.foodItem.categoryId == "pizza" }) {
                                    add("PIZZA25")
                                    add("PIZZALOVE")
                                }
                                if (cartItems.any { it.foodItem.categoryId == "chicken" }) {
                                    add("CHICKEN10")
                                    add("CHICKENBIG")
                                }
                                if (cartItems.any { it.foodItem.categoryId == "milktea" }) {
                                    add("MILKTEA9K")
                                    add("BOBAVIP")
                                }
                                if (cartItems.any { it.foodItem.categoryId == "coffee" }) {
                                    add("COFFEE10")
                                    add("COLDBREW15")
                                }
                            }

                            // SECTION 1: 👑 UNLIMITED EXCLUSIVE VOUCHERS (8 Mã VIP)
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "👑 Mã Độc Quyền Unlimited (8 Mã VIP):",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFFF8F00)
                                )
                                LazyRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    val unlimitedCodes = listOf(
                                        Pair("UNLIMITED50", 60000.0),
                                        Pair("UNLIMITEDSHIP", 0.0),
                                        Pair("UNLIMITEDVIP", 70000.0),
                                        Pair("UNLIMITED100", 200000.0),
                                        Pair("UNLIMITEDLUNCH", 50000.0),
                                        Pair("UNLIMITEDTEA", 50000.0),
                                        Pair("UNLIMITEDNIGHT", 50000.0),
                                        Pair("UNLIMITEDFAMILY", 250000.0)
                                    )

                                    items(unlimitedCodes) { (code, minOrder) ->
                                        val isApplied = appliedVouchers.contains(code)
                                        val isEligible = isUnlimitedMember && subtotal >= minOrder

                                        FilterChip(
                                            selected = isApplied,
                                            onClick = {
                                                if (isApplied) onRemoveVoucher(code) else onApplyVoucher(code)
                                            },
                                            label = {
                                                Text(
                                                    text = if (isApplied) "✓ $code" else if (isEligible) "👑 $code" else "🔒 $code",
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = if (isEligible) Color(0xFFFF8F00) else Color.Gray,
                                                selectedLabelColor = Color.White,
                                                containerColor = if (isEligible) Color(0xFFFFF3E0) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                                                labelColor = if (isEligible) Color(0xFFE65100) else Color.Gray
                                            )
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(4.dp))

                                // SECTION 2: 🏪 STORE-SPECIFIC VOUCHERS (Chỉ xuất hiện khi giỏ hàng có món của quán đó)
                                if (activeStoreVouchers.isNotEmpty()) {
                                    Text(
                                        text = "🏪 Mã Ưu Đãi Riêng Từng Quán (Có trong giỏ):",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    LazyRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        items(activeStoreVouchers) { code ->
                                            val isApplied = appliedVouchers.contains(code)
                                            FilterChip(
                                                selected = isApplied,
                                                onClick = {
                                                    if (isApplied) onRemoveVoucher(code) else onApplyVoucher(code)
                                                },
                                                label = { Text(if (isApplied) "✓ $code" else "+ $code", fontSize = 10.sp, fontWeight = FontWeight.Bold) },
                                                colors = FilterChipDefaults.filterChipColors(
                                                    selectedContainerColor = GreenPrimary,
                                                    selectedLabelColor = Color.White
                                                )
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(4.dp))
                                }

                                // SECTION 3: 🎉 GLOBAL SYSTEM VOUCHERS (12 Mã Khuyến Mãi)
                                Text(
                                    text = "🎉 Mã Ưu Đãi Hệ Thống (12 Mã Khuyến Mãi):",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                LazyRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    val systemCodes = listOf(
                                        "GREEN30", "FREESHIP", "HEALTHY25", "GREEN2025",
                                        "DEAL9K", "DEAL15K", "TRUA39K", "DON39K",
                                        "NEWUSER", "PAYMOMO", "WEEKEND", "NIGHTEAT"
                                    )
                                    items(systemCodes) { code ->
                                        val isApplied = appliedVouchers.contains(code)
                                        FilterChip(
                                            selected = isApplied,
                                            onClick = {
                                                if (isApplied) onRemoveVoucher(code) else onApplyVoucher(code)
                                            },
                                            label = { Text(if (isApplied) "✓ $code" else "+ $code", fontSize = 10.sp, fontWeight = FontWeight.Bold) },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = OrangeAccent,
                                                selectedLabelColor = Color.White
                                            )
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Summary Calculation Card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(text = "Tạm tính món ăn", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(text = formatter.format(subtotal), fontSize = 13.sp)
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(text = "Phí giao hàng", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(text = formatter.format(deliveryFee), fontSize = 13.sp)
                            }
                            if (discountAmount > 0) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(text = "Giảm giá", fontSize = 13.sp, color = OrangeAccent)
                                    Text(text = "-${formatter.format(discountAmount)}", fontSize = 13.sp, color = OrangeAccent, fontWeight = FontWeight.Bold)
                                }
                            }
                            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(text = "Tổng thanh toán", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text(
                                    text = formatter.format(totalPrice),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 17.sp,
                                    color = GreenPrimary
                                )
                            }
                        }
                    }
                }
            }

            // Bottom Checkout Button Bar
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                color = MaterialTheme.colorScheme.surface
            ) {
                Button(
                    onClick = onCheckoutClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                ) {
                    Text(
                        text = "Đặt Hàng • ${formatter.format(totalPrice)}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                }
            }
        }
    }
}

@Composable
fun UnlimitedBannerCard(
    isUnlimitedMember: Boolean,
    onSubscribeUnlimited: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isUnlimitedMember) Color(0xFFFFF8E1) else Color(0xFFFFF3E0)
        ),
        border = BorderStroke(1.5.dp, Color(0xFFFFB300))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = "👑", fontSize = 26.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "GreenFood Unlimited VIP",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = Color(0xFFE65100)
                        )
                        Text(
                            text = if (isUnlimitedMember) "Đã kích hoạt • Thành viên VIP 🌟" else "Đăng ký chỉ 49.000đ/tháng",
                            fontSize = 11.sp,
                            color = Color(0xFFF57C00)
                        )
                    }
                }

                if (!isUnlimitedMember) {
                    Button(
                        onClick = onSubscribeUnlimited,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF8F00)),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text("Đăng ký 49K", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                } else {
                    Surface(
                        color = Color(0xFFFFB300),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "VIP Active",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(color = Color(0xFFFFE0B2))
            Spacer(modifier = Modifier.height(8.dp))

            // Unlimited Benefits
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "🛵", fontSize = 13.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Freeship 0đ MỌI MÓN (<5km)",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE65100)
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "🎁", fontSize = 13.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Mã Voucher VIP đến 50%",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE65100)
                    )
                }
            }
        }
    }
}

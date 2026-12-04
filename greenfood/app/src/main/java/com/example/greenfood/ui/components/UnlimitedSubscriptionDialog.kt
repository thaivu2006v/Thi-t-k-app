package com.example.greenfood.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent

@Composable
fun UnlimitedSubscriptionDialog(
    selectedPaymentMethod: String,
    onPaymentMethodChange: (String) -> Unit,
    onStartTrial: (paymentMethod: String) -> Unit,
    onPayNow: (paymentMethod: String) -> Unit,
    onDismiss: () -> Unit
) {
    val paymentOptions = listOf(
        "Ví MoMo" to "Ủy quyền tự động gia hạn 49k/tháng qua MoMo",
        "Thẻ Visa / Mastercard" to "Tự động trừ thẻ khi hết 30 ngày dùng thử",
        "Ví ZaloPay" to "Liên kết tự động gia hạn qua ZaloPay",
        "Ví ShopeePay" to "Thanh toán & tự động trừ qua ShopeePay"
    )

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp,
            modifier = Modifier.fillMaxWidth().padding(4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Close Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "👑", fontSize = 28.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "GreenFood Unlimited VIP",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE65100)
                        )
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Đóng")
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Free Trial Highlight Banner
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFF8F00)),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "🎉 DÙNG THỬ 0Đ - TẶNG FREE 1 THÁNG ĐẦU!",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Trải nghiệm ngay mọi đặc quyền VIP miễn phí trong 30 ngày đầu tiên",
                            fontSize = 11.sp,
                            color = Color(0xFFFFF8E1),
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Benefits Bullet Points
                Surface(
                    color = Color(0xFFFFF8E1),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "🛵 ", fontSize = 14.sp)
                            Text(
                                text = "Mặc định Freeship 0đ MỌI món ăn (<5km)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE65100)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "🎁 ", fontSize = 14.sp)
                            Text(
                                text = "Kho Mã Ưu Đãi VIP độc quyền giảm tới 50%",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE65100)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "⚡ ", fontSize = 14.sp)
                            Text(
                                text = "Ưu tiên giao nhanh bởi tài xế VIP",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE65100)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Payment Method Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.Payment, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Chọn phương thức gia hạn tự động",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Payment Options Radio Cards
                paymentOptions.forEach { (option, desc) ->
                    val isSelected = selectedPaymentMethod == option
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 3.dp)
                            .clickable { onPaymentMethodChange(option) }
                            .then(
                                if (isSelected) Modifier.border(2.dp, Color(0xFFFF8F00), RoundedCornerShape(12.dp))
                                else Modifier
                            ),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = option, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(text = desc, fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }

                            RadioButton(
                                selected = isSelected,
                                onClick = { onPaymentMethodChange(option) },
                                colors = RadioButtonDefaults.colors(selectedColor = Color(0xFFFF8F00))
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Auto-Renewal Notice
                Text(
                    text = "🔒 Nếu không đóng tiền ngay, hệ thống sẽ cho bạn dùng thử 1 tháng FREE (0đ). Sau 30 ngày nếu không hủy, tài khoản sẽ tự động trừ 49.000đ/tháng vào phương thức $selectedPaymentMethod.",
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 14.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Action Buttons
                Button(
                    onClick = { onStartTrial(selectedPaymentMethod) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF8F00))
                ) {
                    Text(
                        text = "🎁 Bắt Đầu Dùng Thử 1 Tháng Free (0đ)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedButton(
                    onClick = { onPayNow(selectedPaymentMethod) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.5.dp, GreenPrimary)
                ) {
                    Text(
                        text = "⚡ Thanh Toán Ngay 49.000đ / Tháng",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary
                    )
                }
            }
        }
    }
}

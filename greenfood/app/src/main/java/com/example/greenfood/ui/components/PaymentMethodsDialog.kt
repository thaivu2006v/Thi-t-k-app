package com.example.greenfood.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.greenfood.ui.theme.GreenPrimary

@Composable
fun PaymentMethodsDialog(
    currentPaymentMethod: String,
    onPaymentMethodSelected: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedMethod by remember { mutableStateOf(currentPaymentMethod) }

    val methods = listOf(
        Triple("Ví MoMo", "📱 Liên kết sđt 0908***321 • Ưu đãi cashback 5%", "Ví MoMo"),
        Triple("Ví ZaloPay", "🔷 Liên kết tài khoản Zalo • Giảm 10k đơn đầu", "Ví ZaloPay"),
        Triple("Ví ShopeePay", "🟧 Thanh toán ví ShopeePay • Freeship 0đ", "Ví ShopeePay"),
        Triple("Thẻ Quốc Tế Visa / Mastercard", "💳 Thẻ **** 8839 • Trừ tiền tự động", "Visa/Mastercard"),
        Triple("Tiền mặt khi nhận hàng (COD)", "💵 Thanh toán trực tiếp cho tài xế", "Tiền mặt (COD)")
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
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Payment, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Phương Thức Thanh Toán",
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp,
                            color = GreenPrimary
                        )
                    }

                    IconButton(onClick = onDismiss) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Đóng")
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(12.dp))

                methods.forEach { (name, desc, valueKey) ->
                    val isSelected = selectedMethod == valueKey || selectedMethod == name
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable {
                                selectedMethod = valueKey
                                onPaymentMethodSelected(valueKey)
                            }
                            .then(
                                if (isSelected) Modifier.border(2.dp, GreenPrimary, RoundedCornerShape(14.dp))
                                else Modifier
                            ),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = name, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(text = desc, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }

                            RadioButton(
                                selected = isSelected,
                                onClick = {
                                    selectedMethod = valueKey
                                    onPaymentMethodSelected(valueKey)
                                },
                                colors = RadioButtonDefaults.colors(selectedColor = GreenPrimary)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                ) {
                    Text("Lưu Phương Thức Thanh Toán", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }
    }
}

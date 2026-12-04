package com.example.greenfood.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.LocalOffer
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
import com.example.greenfood.ui.theme.GreenContainer
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent
import com.example.greenfood.ui.viewmodel.VoucherRule
import com.example.greenfood.ui.viewmodel.voucherRules
import java.text.DecimalFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VoucherPickerBottomSheet(
    subtotal: Double,
    appliedVouchers: Set<String>,
    isUnlimitedMember: Boolean,
    onApplyVoucher: (String) -> Unit,
    onRemoveVoucher: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val formatter = DecimalFormat("#,###đ")
    var inputCodeText by remember { mutableStateOf(TextFieldValue("")) }

    val allVouchers = voucherRules.values.toList()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.ConfirmationNumber, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Chọn Mã Khuyến Mãi / Voucher",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = GreenPrimary
                    )
                }

                IconButton(onClick = onDismiss) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Đóng")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Manual Code Entry Box
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = inputCodeText,
                    onValueChange = { inputCodeText = it },
                    placeholder = { Text("Nhập mã voucher cá nhân...", fontSize = 12.sp) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = {
                        if (inputCodeText.text.isNotBlank()) {
                            onApplyVoucher(inputCodeText.text.trim())
                            inputCodeText = TextFieldValue("")
                        }
                    },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                ) {
                    Text("Áp dụng", fontSize = 12.sp)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Danh sách mã ưu đãi khả dụng",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Vouchers List
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 380.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(allVouchers) { rule ->
                    val isSelected = appliedVouchers.contains(rule.code)
                    val isMinOrderSatisfied = subtotal >= rule.minOrderAmount
                    val isMemberSatisfied = !rule.isUnlimitedExclusive || isUnlimitedMember
                    val hasAnotherVoucherApplied = appliedVouchers.isNotEmpty() && !isSelected
                    val isEligible = isMinOrderSatisfied && isMemberSatisfied && !hasAnotherVoucherApplied

                    val discountDetailText = when {
                        rule.discountPercent > 0 -> "Giảm ${rule.discountPercent.toInt()}% (Tối đa ${formatter.format(rule.maxDiscountAmount)})"
                        rule.fixedDiscount > 0 -> "Giảm ngay ${formatter.format(rule.fixedDiscount)}"
                        else -> "Ưu đãi đặc biệt"
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = isSelected || (isEligible && !hasAnotherVoucherApplied)) {
                                if (isSelected) onRemoveVoucher(rule.code)
                                else onApplyVoucher(rule.code)
                            }
                            .then(
                                if (isSelected) Modifier.border(2.dp, GreenPrimary, RoundedCornerShape(14.dp))
                                else Modifier
                            ),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) GreenContainer
                            else if (isEligible && !hasAnotherVoucherApplied) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            else Color.LightGray.copy(alpha = 0.2f)
                        )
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
                                Surface(
                                    color = if (isSelected) GreenPrimary else if (hasAnotherVoucherApplied) Color.Gray else if (rule.isUnlimitedExclusive) Color(0xFFFF8F00) else GreenPrimary,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = rule.code,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.width(10.dp))

                                Column {
                                    Text(
                                        text = rule.title,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = if (isSelected || (isEligible && !hasAnotherVoucherApplied)) MaterialTheme.colorScheme.onSurface else Color.Gray
                                    )
                                    Text(
                                        text = discountDetailText,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (isSelected || (isEligible && !hasAnotherVoucherApplied)) OrangeAccent else Color.Gray
                                    )
                                    Text(
                                        text = "Đơn tối thiểu: ${formatter.format(rule.minOrderAmount)}",
                                        fontSize = 10.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            if (isSelected) {
                                Button(
                                    onClick = { onRemoveVoucher(rule.code) },
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Icon(imageVector = Icons.Default.Check, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(2.dp))
                                    Text("Bỏ chọn", fontSize = 11.sp)
                                }
                            } else if (hasAnotherVoucherApplied) {
                                Surface(
                                    color = Color.Gray.copy(alpha = 0.15f),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "🔒 Đã dùng 1 mã khác",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Gray,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                                    )
                                }
                            } else if (isEligible) {
                                OutlinedButton(
                                    onClick = { onApplyVoucher(rule.code) },
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(1.dp, GreenPrimary),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text("Áp dụng", fontSize = 11.sp, color = GreenPrimary, fontWeight = FontWeight.Bold)
                                }
                            } else {
                                Surface(
                                    color = Color.Gray.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    val needed = rule.minOrderAmount - subtotal
                                    Text(
                                        text = if (!isMemberSatisfied) "🔒 Cần Unlimited" else "Mua thêm ${formatter.format(needed)}",
                                        fontSize = 10.sp,
                                        color = Color.DarkGray,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
            ) {
                Text(
                    text = if (appliedVouchers.isNotEmpty()) "Xác Nhận Áp Dụng (${appliedVouchers.size} Mã)" else "Đóng Kho Voucher",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }
    }
}

package com.example.greenfood.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NoteAlt
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenfood.data.model.CartItem
import com.example.greenfood.data.model.DeliveryType
import com.example.greenfood.ui.screens.UnlimitedBannerCard
import com.example.greenfood.ui.theme.GreenContainer
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent
import java.text.DecimalFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutBottomSheet(
    cartItems: List<CartItem>,
    subtotal: Double,
    discount: Double,
    deliveryFee: Double,
    totalPrice: Double,
    deliveryAddress: String,
    deliveryType: DeliveryType,
    orderNote: String,
    previousUsedAddresses: Set<String>,
    paymentMethod: String,
    isUnlimitedMember: Boolean = true,
    onAddressChange: (String) -> Unit,
    onClearAddressToForceNew: () -> Unit,
    onDeliveryTypeChange: (DeliveryType) -> Unit,
    onOrderNoteChange: (String) -> Unit,
    onPaymentMethodChange: (String) -> Unit,
    onSubscribeUnlimited: () -> Unit = {},
    onDismiss: () -> Unit,
    onConfirmOrder: () -> Unit
) {
    val formatter = DecimalFormat("#,###đ")
    var isEditingAddress by remember { mutableStateOf(false) }
    var addressInput by rememberSaveable(stateSaver = TextFieldValue.Saver) {
        mutableStateOf(TextFieldValue(deliveryAddress, TextRange(deliveryAddress.length)))
    }
    var noteInput by rememberSaveable(stateSaver = TextFieldValue.Saver) {
        mutableStateOf(TextFieldValue(orderNote, TextRange(orderNote.length)))
    }

    val paymentOptions = listOf(
        Pair("Ví MoMo", "📱 Sắm nhanh qua ví MoMo"),
        Pair("Tiền mặt (COD)", "💵 Thanh toán khi nhận hàng"),
        Pair("Ví ZaloPay", "⚡ Nhận voucher ZaloPay 10k"),
        Pair("Chuyển khoản VietQR", "🏦 Quét mã QR Ngân hàng")
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Xác nhận đặt hàng GreenFood 📝",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 1. Address Section with "Không dùng địa chỉ này" button
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = GreenPrimary
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Địa chỉ giao hàng",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                        }

                        if (isEditingAddress) {
                            Button(
                                onClick = {
                                    if (addressInput.text.isNotBlank()) {
                                        onAddressChange(addressInput.text.trim())
                                    }
                                    isEditingAddress = false
                                },
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Icon(imageVector = Icons.Default.Check, contentDescription = "Xong", modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "✅ Xong", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        } else {
                            OutlinedButton(
                                onClick = { isEditingAddress = true },
                                shape = RoundedCornerShape(8.dp),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Icon(imageVector = Icons.Default.Edit, contentDescription = "Sửa", modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "✏️ Sửa", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    if (isEditingAddress) {
                        OutlinedTextField(
                            value = addressInput,
                            onValueChange = { newValue ->
                                addressInput = newValue
                                onAddressChange(newValue.text)
                            },
                            placeholder = { Text("Nhập địa chỉ mới chưa sử dụng trước đó...") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )
                    } else {
                        Text(
                            text = if (deliveryAddress.isBlank()) "Chưa nhập địa chỉ (Vui lòng chọn hoặc nhập mới)" else deliveryAddress,
                            fontSize = 14.sp,
                            fontWeight = if (deliveryAddress.isBlank()) FontWeight.Bold else FontWeight.Normal,
                            color = if (deliveryAddress.isBlank()) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Button: "🚫 Không dùng địa chỉ này để đổi địa chỉ mới"
                    OutlinedButton(
                        onClick = {
                            addressInput = TextFieldValue("")
                            onClearAddressToForceNew()
                            isEditingAddress = true
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
                    ) {
                        Icon(imageVector = Icons.Default.Block, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "🚫 Không dùng địa chỉ này (Đổi địa chỉ mới)", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }

                    if (previousUsedAddresses.isNotEmpty() && isEditingAddress) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Lưu ý: Tránh nhập lại địa chỉ cũ (${previousUsedAddresses.joinToString(", ")})",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 2. Delivery Method Options (2 Lựa chọn: Giao trực tiếp & Giao gián tiếp)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.DeliveryDining, contentDescription = null, tint = GreenPrimary)
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Hình thức giao hàng",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            DeliveryType.entries.forEach { type ->
                val isSelected = deliveryType == type
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { onDeliveryTypeChange(type) }
                        .then(
                            if (isSelected) Modifier.border(2.dp, GreenPrimary, RoundedCornerShape(12.dp))
                            else Modifier
                        ),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) GreenPrimary.copy(alpha = 0.08f)
                        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Text(text = type.emoji, fontSize = 24.sp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(text = type.displayName, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Text(text = type.description, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }

                        RadioButton(
                            selected = isSelected,
                            onClick = { onDeliveryTypeChange(type) },
                            colors = RadioButtonDefaults.colors(selectedColor = GreenPrimary)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 3. Order Note Field at the end of delivery options (Cuối dòng ghi chú)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.NoteAlt, contentDescription = null, tint = GreenPrimary)
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Ghi chú giao hàng cho tài xế/bếp",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = noteInput,
                onValueChange = { newValue ->
                    noteInput = newValue
                    onOrderNoteChange(newValue.text)
                },
                placeholder = { Text("Vd: Để đồ ở bàn lễ tân, gọi điện trước khi tới...") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 4. Payment Methods Section
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.Payment, contentDescription = null, tint = GreenPrimary)
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Phương thức thanh toán",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            paymentOptions.forEach { (option, desc) ->
                val isSelected = paymentMethod == option
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { onPaymentMethodChange(option) }
                        .then(
                            if (isSelected) Modifier.border(2.dp, GreenPrimary, RoundedCornerShape(12.dp))
                            else Modifier
                        ),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) GreenPrimary.copy(alpha = 0.08f)
                        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(text = option, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text(text = desc, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }

                        RadioButton(
                            selected = isSelected,
                            onClick = { onPaymentMethodChange(option) },
                            colors = RadioButtonDefaults.colors(selectedColor = GreenPrimary)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Unlimited VIP Promo Banner
            UnlimitedBannerCard(
                isUnlimitedMember = isUnlimitedMember,
                onSubscribeUnlimited = onSubscribeUnlimited
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Order Items Summary
            Text(
                text = "Tóm tắt món ăn (${cartItems.sumOf { it.quantity }})",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            cartItems.forEach { item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = item.foodItem.emoji, fontSize = 20.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(text = item.foodItem.name, fontWeight = FontWeight.Medium, fontSize = 13.sp)
                            Text(
                                text = "Size: ${item.selectedSize.name}" +
                                        if (item.selectedToppings.isNotEmpty()) " • +${item.selectedToppings.size} topping" else "",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (item.note.isNotBlank()) {
                                Text(
                                    text = "📝 Ghi chú: ${item.note}",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = OrangeAccent
                                )
                            }
                        }
                    }
                    Text(
                        text = "x${item.quantity}  ${formatter.format(item.totalPrice)}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(12.dp))

            // Price Breakdown
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = "Tiền món", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 14.sp)
                    Text(text = formatter.format(subtotal), fontSize = 14.sp)
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = "Phí giao hàng", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 14.sp)
                    Text(text = formatter.format(deliveryFee), fontSize = 14.sp)
                }

                if (discount > 0) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(text = "Mã giảm giá", color = OrangeAccent, fontSize = 14.sp)
                        Text(text = "-${formatter.format(discount)}", color = OrangeAccent, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = "Tổng thanh toán", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(
                        text = formatter.format(totalPrice),
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = GreenPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Final Confirm & Place Order Action
            Button(
                onClick = onConfirmOrder,
                enabled = deliveryAddress.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
            ) {
                Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (deliveryAddress.isBlank()) "Vui lòng nhập địa chỉ!" else "Xác Nhận & Đặt Hàng Ngay • ${formatter.format(totalPrice)}",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

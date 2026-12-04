package com.example.greenfood.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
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
import com.example.greenfood.data.model.Order
import com.example.greenfood.ui.theme.GreenContainer
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent

@Composable
fun OrderDeliveredDialog(
    order: Order,
    onDismiss: () -> Unit
) {
    var ratingStars by remember { mutableIntStateOf(5) }
    var selectedFeedbackTags by remember { mutableStateOf(setOf("Lịch sự, vui vẻ", "Giao đúng giờ", "Bảo quản tốt")) }

    val feedbackOptions = listOf("Lịch sự, vui vẻ", "Giao đúng giờ", "Bảo quản tốt", "Nhiệt tình", "Giao tận tay")

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp,
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Success Icon
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(GreenContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = GreenPrimary,
                        modifier = Modifier.size(48.dp)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Giao Hàng Thành Công! 🎉",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = GreenPrimary
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Đơn hàng ${order.id} đã được tài xế ${order.driverInfo.name} giao thành công đến địa chỉ của bạn.",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 16.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Star Rating Selection Bar
                Text(
                    text = "Đánh giá dịch vụ giao hàng & tài xế",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    (1..5).forEach { star ->
                        val isSelected = star <= ratingStars
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Sao $star",
                            tint = if (isSelected) Color(0xFFFFB300) else Color.LightGray,
                            modifier = Modifier
                                .size(32.dp)
                                .clickable { ratingStars = star }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Feedback Tags Chips
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    feedbackOptions.take(3).forEach { tag ->
                        val isSelected = selectedFeedbackTags.contains(tag)
                        FilterChip(
                            selected = isSelected,
                            onClick = {
                                selectedFeedbackTags = if (isSelected) selectedFeedbackTags - tag else selectedFeedbackTags + tag
                            },
                            label = { Text(tag, fontSize = 10.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = OrangeAccent,
                                selectedLabelColor = Color.White
                            )
                        )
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
                    Text("Đánh Giá & Hoàn Tất", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }
    }
}

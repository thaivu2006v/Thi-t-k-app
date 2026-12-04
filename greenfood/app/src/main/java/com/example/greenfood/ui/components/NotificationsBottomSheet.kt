package com.example.greenfood.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenfood.ui.theme.GreenContainer
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent

data class NotificationItem(
    val id: String,
    val title: String,
    val body: String,
    val time: String,
    val iconEmoji: String,
    val actionType: String // "deal_9k", "orders", "vouchers", "deal_39k"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsBottomSheet(
    onDismiss: () -> Unit,
    onNotificationClick: (actionType: String) -> Unit
) {
    val notifications = listOf(
        NotificationItem(
            id = "n1",
            title = "⚡ Flash Deal Đồng Giá 9K & 15K Đang Diễn Ra!",
            body = "Nước ép Táo Cold-Pressed chỉ 9.000đ, Gà Popcorn Yến Mạch 15.000đ cho đơn từ 39K. Bấm xem ngay!",
            time = "5 phút trước",
            iconEmoji = "⚡",
            actionType = "deal_9k"
        ),
        NotificationItem(
            id = "n2",
            title = "🛵 Cập Nhật Đơn Hàng Mới Nhất",
            body = "Tài xế của bạn đang di chuyển trực tiếp trên bản đồ Google Maps. Bấm để theo dõi lộ trình live!",
            time = "12 phút trước",
            iconEmoji = "🛵",
            actionType = "orders"
        ),
        NotificationItem(
            id = "n3",
            title = "🎁 Ưu Đãi Đặc Quyền Member Unlimited VIP",
            body = "Kho mã VIP giảm 50% & Freeship 0đ MỌI MÓN đã sẵn sàng trong kho voucher của bạn!",
            time = "1 giờ trước",
            iconEmoji = "👑",
            actionType = "vouchers"
        ),
        NotificationItem(
            id = "n4",
            title = "🍱 Bữa Trưa Tiết Kiệm Đồng Giá 39K",
            body = "Thực đơn Cơm Tấm Sườn Clean & Phở Bò Wagyu Healthy đồng giá 39.000đ trưa nay!",
            time = "2 giờ trước",
            iconEmoji = "🍱",
            actionType = "deal_39k"
        )
    )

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
                    Icon(imageVector = Icons.Default.Notifications, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Thông Báo Khuyến Mãi & Đơn Hàng",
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

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 420.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(notifications) { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onDismiss()
                                onNotificationClick(item.actionType)
                            },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.Top,
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(text = item.iconEmoji, fontSize = 28.sp)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = item.title,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = item.body,
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        lineHeight = 16.sp
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = item.time,
                                        fontSize = 10.sp,
                                        color = OrangeAccent,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }

                            Icon(imageVector = Icons.Default.ChevronRight, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

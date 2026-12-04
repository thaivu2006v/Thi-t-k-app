package com.example.greenfood.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.Message
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenfood.ui.theme.GreenContainer
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpCenterDialog(
    onDismiss: () -> Unit,
    onOpenAiSupport: () -> Unit = {},
    onStartCall: (name: String, subtext: String, avatarEmoji: String) -> Unit = { _, _, _ -> }
) {
    var expandedFaqIndex by remember { mutableStateOf<Int?>(null) }

    val faqsWithAnswers = listOf(
        "Làm thế nào để áp dụng mã giảm giá / Voucher?" to
                "👉 Bạn có thể mở Kho Voucher trong Giỏ hàng hoặc bấm vào nút 'Chọn mã' khi checkout. Hệ thống sẽ tự động trừ tiền giảm giá vào tổng đơn hàng!",

        "Thời gian giao hàng trung bình là bao lâu?" to
                "👉 Thời gian giao hàng trung bình từ 10 - 20 phút. Bạn có thể theo dõi xe máy tài xế di chuyển lăn bánh trực tiếp trên bản đồ Google Maps live!",

        "Quy định hủy đơn hàng và hoàn tiền?" to
                "👉 Bạn có thể hủy đơn miễn phí ở bước Đang tìm tài xế. GreenFood cam kết hoàn tiền 100% qua ví điện tử/ngân hàng nếu món ăn không đúng chất lượng.",

        "Đăng ký thành viên GreenFood Unlimited VIP như thế nào?" to
                "👉 Bấm nút 'Đăng ký 49K' tại giỏ hàng để nhận ngay 1 tháng Dùng Thử FREE 0đ! Bạn được hưởng đặc quyền Freeship 0đ không giới hạn cho mọi đơn dưới 5km.",

        "Đổi điểm GreenPoints lấy quà tặng bằng cách nào?" to
                "👉 Mỗi đơn hàng bạn tích lũy 10 GreenPoints cho mỗi 10.000đ. Điểm dùng để đổi voucher giảm giá 50k, ly giữ nhiệt hoặc túi vải sinh học thân thiện môi trường."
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
                .verticalScroll(rememberScrollState())
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.HelpOutline, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Trung Tâm Trợ Giúp & CSKH",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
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

            // Hotline Card
            Card(
                colors = CardDefaults.cardColors(containerColor = GreenContainer),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(GreenPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(imageVector = Icons.Default.Call, contentDescription = null, tint = Color.White)
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(text = "Tổng đài Hotline 24/7", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text(text = "1900 8888 (Miễn phí cuộc gọi)", fontSize = 11.sp, color = GreenPrimary)
                        }
                    }

                    Button(
                        onClick = {
                            onDismiss()
                            onStartCall("Tổng đài CSKH GreenFood", "Hotline 1900 8888 (24/7)", "🎧")
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text("📞 Gọi Ngay", fontSize = 11.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Live Chat CSKH Card
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(OrangeAccent),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(imageVector = Icons.AutoMirrored.Filled.Message, contentDescription = null, tint = Color.White)
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(text = "Chat với Trợ Lý AI CSKH", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text(text = "Giải đáp trực tuyến ngay lập tức 24/7", fontSize = 11.sp, color = OrangeAccent)
                        }
                    }

                    Button(
                        onClick = {
                            onDismiss()
                            onOpenAiSupport()
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = OrangeAccent),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text("💬 Chat AI CSKH", fontSize = 11.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Câu hỏi thường gặp (FAQs) • Bấm để xem hướng dẫn",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            faqsWithAnswers.forEachIndexed { index, (question, answer) ->
                val isExpanded = expandedFaqIndex == index
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                        .clickable {
                            expandedFaqIndex = if (isExpanded) null else index
                        },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isExpanded) GreenContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                    )
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = question,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isExpanded) GreenPrimary else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.ExpandMore else Icons.Default.ChevronRight,
                                contentDescription = null,
                                tint = if (isExpanded) GreenPrimary else Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        AnimatedVisibility(visible = isExpanded) {
                            Column {
                                Spacer(modifier = Modifier.height(8.dp))
                                HorizontalDivider(color = GreenPrimary.copy(alpha = 0.2f))
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = answer,
                                    fontSize = 11.sp,
                                    lineHeight = 16.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

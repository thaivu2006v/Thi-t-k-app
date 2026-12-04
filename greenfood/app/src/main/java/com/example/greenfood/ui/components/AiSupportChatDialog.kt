package com.example.greenfood.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.Normalizer
import java.util.regex.Pattern

data class AiChatMessage(
    val id: String,
    val sender: String, // "ai" or "user"
    val text: String,
    val timestamp: String = "Vừa xong"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiSupportChatDialog(
    onDismiss: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    var messages by remember {
        mutableStateOf(
            listOf(
                AiChatMessage("1", "ai", "🌱 Xin chào Nguyễn Văn Green! Em là Trợ Lý AI CSKH của GreenFood.\nEm có thể giúp gì cho mình hôm nay ạ?"),
                AiChatMessage("2", "ai", "Chị/Anh có thể chọn các chủ đề bên dưới hoặc nhập câu hỏi trực tiếp nhé!")
            )
        )
    }

    var inputText by rememberSaveable(stateSaver = TextFieldValue.Saver) {
        mutableStateOf(TextFieldValue(""))
    }

    var isAiTyping by remember { mutableStateOf(false) }

    // Auto-scroll when new messages arrive
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    val quickQuestions = listOf(
        "Mã giảm giá áp dụng thế nào?",
        "Tài xế đang giao ở đâu?",
        "Gói Unlimited VIP có ưu đãi gì?",
        "Nước lọc đóng chai có topping không?",
        "Chính sách hoàn tiền ra sao?"
    )

    fun removeVietnameseAccents(str: String): String {
        val normalized = Normalizer.normalize(str, Normalizer.Form.NFD)
        val pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+")
        return pattern.matcher(normalized).replaceAll("")
            .replace('đ', 'd')
            .replace('Đ', 'D')
    }

    fun getAiResponse(userQuery: String): String {
        val q = userQuery.lowercase().trim()
        val qNoAccent = removeVietnameseAccents(q)

        return when {
            qNoAccent.contains("chao") || qNoAccent.contains("hi") || qNoAccent.contains("hello") || qNoAccent.contains("alo") ->
                "Dạ em chào anh/chị! 👋 Em là Trợ Lý AI CSKH GreenFood. Em có thể giúp gì cho mình hôm nay ạ?"

            qNoAccent.contains("ma") || qNoAccent.contains("voucher") || qNoAccent.contains("giam gia") || qNoAccent.contains("km") || qNoAccent.contains("uu dai") ->
                "🎟️ **Kho Mã Ưu Đãi GreenFood (32+ Mã)**:\n• Mã **GREEN30**: Giảm 30% tối đa 50.000đ cho đơn từ 70k\n• Mã **UNLIMITED50**: Giảm 50% dành cho thành viên Unlimited VIP\n• Mã **FREESHIP**: Giảm 25.000đ phí giao hàng\n• Mã **ADDMORE20**: Giảm 20.000đ & 0đ ship khi đặt thêm món\n👉 Anh/chị mở **Giỏ Hàng** ➔ Bấm **'Chọn mã'** để tự động trừ tiền ngay ạ!"

            qNoAccent.contains("tai xe") || qNoAccent.contains("giao") || qNoAccent.contains("ban do") || qNoAccent.contains("don hang") || qNoAccent.contains("o dau") ->
                "🛵 **Theo Dõi Đơn Hàng Live 6 Bước**:\nĐơn hàng sẽ tự động trải qua các bước: Tìm xế ➔ Nhận đơn ➔ Đến quán ➔ Lấy đơn ➔ Đang giao trên Map ➔ Thành công.\n👉 Anh/chị vào tab **Đơn Hàng** để xem xe máy di chuyển trực tiếp trên bản đồ Google Maps nhé!"

            qNoAccent.contains("mon") || qNoAccent.contains("com") || qNoAccent.contains("pho") || qNoAccent.contains("bun") || qNoAccent.contains("tra sua") || qNoAccent.contains("nuoc") ->
                "🥗 **Thực Đơn Tươi Sạch GreenFood**:\n• Cơm Clean & Bento (Cơm Tấm Sườn, Cơm Gà Hải Nam...)\n• Phở & Bún Healthy (Phở Bò Wagyu, Bún Bò Huế...)\n• Burger, Salad, Pizza, Trà Sữa & Nước Ép Cold-Pressed!\n👉 Mỗi món đều chọn được 3 kích cỡ (Nhỏ/Vừa/Lớn) phù hợp nhu cầu của anh/chị ạ!"

            qNoAccent.contains("unlimited") || qNoAccent.contains("vip") || qNoAccent.contains("hoi vien") ->
                "👑 **Thành Viên GreenFood Unlimited VIP**:\nĐăng ký gói 49.000đ/tháng (Tặng 1 THÁNG DÙNG THỬ FREE 0Đ)!\nĐặc quyền: Freeship 0đ mọi đơn dưới 5km & mở khóa kho mã VIP giảm đến 50%!"

            qNoAccent.contains("hoan tien") || qNoAccent.contains("huy") || qNoAccent.contains("loi") || qNoAccent.contains("doi tra") ->
                "🛡️ **Cam Kết Chất Lượng 100%**:\nNếu món ăn bị đổ vỡ hoặc không đạt chất lượng, GreenFood cam kết hoàn tiền 100% qua ví điện tử. Hotline hỗ trợ khẩn cấp: 1900 8888 (24/7)."

            qNoAccent.contains("cam on") || qNoAccent.contains("thanks") || qNoAccent.contains("ok") || qNoAccent.contains("hay qua") ->
                "Dạ không có gì ạ! 🥰 Chúc anh/chị có một bữa ăn ngon miệng cùng GreenFood. Nếu cần hỗ trợ thêm cứ nhắn em nhé!"

            else ->
                "🤖 Dạ em đã hiểu ý anh/chị về '$userQuery'! Em đã ghi nhận và tư vấn thông tin. Anh/chị cần em hỗ trợ áp mã giảm giá, kiểm tra tài xế hay đặt món trưa nay ạ?"
        }
    }

    fun sendUserMessage(query: String) {
        if (query.isBlank()) return
        val userMsg = AiChatMessage(
            id = System.currentTimeMillis().toString(),
            sender = "user",
            text = query
        )
        messages = messages + userMsg
        inputText = TextFieldValue("")
        isAiTyping = true

        coroutineScope.launch {
            delay(1000)
            isAiTyping = false
            val aiReply = getAiResponse(query)
            val aiMsg = AiChatMessage(
                id = (System.currentTimeMillis() + 1).toString(),
                sender = "ai",
                text = aiReply
            )
            messages = messages + aiMsg
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp,
            modifier = Modifier
                .fillMaxWidth()
                .height(580.dp)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Header
                Surface(
                    color = GreenPrimary,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(Color.White),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(24.dp))
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "🤖 Trợ Lý AI CSKH GreenBot",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                                Text(
                                    text = "Trực tuyến 24/7 • Phản hồi thông minh",
                                    color = Color.White.copy(alpha = 0.85f),
                                    fontSize = 10.sp
                                )
                            }
                        }

                        IconButton(onClick = onDismiss) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Đóng", tint = Color.White)
                        }
                    }
                }

                // Chat Messages List
                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(messages) { msg ->
                        val isUser = msg.sender == "user"
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                        ) {
                            Surface(
                                color = if (isUser) GreenPrimary else MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(
                                    topStart = 16.dp,
                                    topEnd = 16.dp,
                                    bottomStart = if (isUser) 16.dp else 2.dp,
                                    bottomEnd = if (isUser) 2.dp else 16.dp
                                ),
                                modifier = Modifier.widthIn(max = 270.dp)
                            ) {
                                Text(
                                    text = msg.text,
                                    fontSize = 13.sp,
                                    lineHeight = 18.sp,
                                    color = if (isUser) Color.White else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }

                    if (isAiTyping) {
                        item {
                            Text(
                                text = "🤖 AI GreenBot đang suy nghĩ...",
                                fontSize = 11.sp,
                                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                                color = OrangeAccent,
                                modifier = Modifier.padding(start = 4.dp)
                            )
                        }
                    }
                }

                // Quick Question Chips
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 80.dp)
                        .padding(horizontal = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            quickQuestions.take(2).forEach { q ->
                                SuggestionChip(
                                    onClick = { sendUserMessage(q) },
                                    label = { Text(q, fontSize = 10.sp) },
                                    shape = RoundedCornerShape(8.dp)
                                )
                            }
                        }
                    }
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            quickQuestions.drop(2).take(2).forEach { q ->
                                SuggestionChip(
                                    onClick = { sendUserMessage(q) },
                                    label = { Text(q, fontSize = 10.sp) },
                                    shape = RoundedCornerShape(8.dp)
                                )
                            }
                        }
                    }
                }

                // Input Bar
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            placeholder = { Text("Hỏi AI CSKH về đơn hàng, voucher...", fontSize = 12.sp) },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(20.dp),
                            singleLine = true
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        IconButton(
                            onClick = { sendUserMessage(inputText.text) },
                            modifier = Modifier
                                .size(44.dp)
                                .background(GreenPrimary, CircleShape)
                        ) {
                            Icon(imageVector = Icons.AutoMirrored.Filled.Send, contentDescription = "Gửi", tint = Color.White, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}

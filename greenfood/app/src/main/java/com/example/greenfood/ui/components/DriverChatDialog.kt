package com.example.greenfood.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Send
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
import com.example.greenfood.data.model.DriverInfo
import com.example.greenfood.ui.theme.GreenPrimary
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class ChatMessage(
    val id: String,
    val sender: String, // "driver" or "user"
    val text: String,
    val timestamp: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DriverChatDialog(
    driverInfo: DriverInfo,
    onDismiss: () -> Unit,
    onStartCall: (name: String, subtext: String, avatarEmoji: String) -> Unit = { _, _, _ -> }
) {
    val coroutineScope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    var messages by remember {
        mutableStateOf(
            listOf(
                ChatMessage("1", "driver", "Dạ em chào anh/chị! Em là tài xế ${driverInfo.name} đang phụ trách đơn hàng của mình ạ.", "12:00"),
                ChatMessage("2", "driver", "Em đang di chuyển đến quán để lấy đồ ăn, có ghi chú gì đặc biệt không anh/chị ơi?", "12:01")
            )
        )
    }

    var inputText by rememberSaveable(stateSaver = TextFieldValue.Saver) {
        mutableStateOf(TextFieldValue(""))
    }

    // Auto-scroll list when message count changes
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    val quickReplies = listOf(
        "Anh tới đâu rồi ạ?",
        "Nhớ gọi điện khi tới nơi nhé!",
        "Gửi ở bàn bảo vệ giúp em",
        "Để ở cửa nhà giúp em"
    )

    fun sendMessage(userText: String) {
        if (userText.isBlank()) return
        val newMsg = ChatMessage(
            id = System.currentTimeMillis().toString(),
            sender = "user",
            text = userText,
            timestamp = "12:02"
        )
        messages = messages + newMsg
        inputText = TextFieldValue("")

        // Auto driver response simulation after 1.5s
        coroutineScope.launch {
            delay(1500)
            val driverResponses = listOf(
                "Dạ vâng em nhớ rồi ạ, em đang chạy qua đây ngay!",
                "Dạ em lấy xong đồ ăn rồi, đang di chuyển trên đường ạ!",
                "Dạ vâng ạ, tới nơi em gọi điện ngay cho mình nhé!",
                "Em đang cách nhà mình khoảng 3 phút nữa thôi ạ!"
            )
            val replyMsg = ChatMessage(
                id = (System.currentTimeMillis() + 1).toString(),
                sender = "driver",
                text = driverResponses.random(),
                timestamp = "12:03"
            )
            messages = messages + replyMsg
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp,
            modifier = Modifier
                .fillMaxWidth()
                .height(550.dp)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Header Row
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
                                Text(text = driverInfo.avatarEmoji, fontSize = 22.sp)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = driverInfo.name,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                                Text(
                                    text = "🛵 Tài xế GreenFood Express • Đang hoạt động",
                                    color = Color.White.copy(alpha = 0.85f),
                                    fontSize = 10.sp
                                )
                            }
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = {
                                onDismiss()
                                onStartCall(
                                    driverInfo.name,
                                    "${driverInfo.vehicleModel} • ${driverInfo.licensePlate}",
                                    driverInfo.avatarEmoji
                                )
                            }) {
                                Icon(imageVector = Icons.Default.Call, contentDescription = "Gọi điện", tint = Color.White)
                            }
                            IconButton(onClick = onDismiss) {
                                Icon(imageVector = Icons.Default.Close, contentDescription = "Đóng", tint = Color.White)
                            }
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
                                modifier = Modifier.widthIn(max = 260.dp)
                            ) {
                                Text(
                                    text = msg.text,
                                    fontSize = 13.sp,
                                    color = if (isUser) Color.White else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }

                // Quick Replies Chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    quickReplies.take(2).forEach { reply ->
                        SuggestionChip(
                            onClick = { sendMessage(reply) },
                            label = { Text(reply, fontSize = 10.sp) },
                            shape = RoundedCornerShape(8.dp)
                        )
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
                            placeholder = { Text("Nhắn tin cho tài xế...", fontSize = 12.sp) },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(20.dp),
                            singleLine = true
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        IconButton(
                            onClick = { sendMessage(inputText.text) },
                            modifier = Modifier
                                .size(44.dp)
                                .background(GreenPrimary, CircleShape)
                        ) {
                            Icon(imageVector = Icons.Default.Send, contentDescription = "Gửi", tint = Color.White, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}

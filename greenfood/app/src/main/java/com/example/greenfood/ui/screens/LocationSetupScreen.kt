package com.example.greenfood.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GpsFixed
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenfood.ui.theme.GreenContainer
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent
import kotlinx.coroutines.delay

@Composable
fun LocationSetupScreen(
    currentAddress: String,
    onLocationConfirmed: (address: String) -> Unit
) {
    var addressInput by rememberSaveable(stateSaver = TextFieldValue.Saver) {
        mutableStateOf(TextFieldValue(currentAddress.ifBlank { "123 Nguyễn Huệ, P. Bến Nghé, Q.1, TP.HCM" }))
    }

    var isGpsLocating by remember { mutableStateOf(false) }
    var gpsNotice by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(GreenContainer),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // GPS Radar Animation Pin
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(GreenContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = GreenPrimary,
                        modifier = Modifier.size(44.dp)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Định Vị Địa Chỉ Giao Hàng 📍",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = GreenPrimary
                )

                Text(
                    text = "Chọn vị trí chính xác để tài xế giao món tận nơi đúng 10-15 phút!",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Auto GPS Location Button
                Button(
                    onClick = {
                        isGpsLocating = true
                        gpsNotice = "📡 Đang định vị GPS thời gian thực..."
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                ) {
                    Icon(imageVector = Icons.Default.GpsFixed, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("📍 Lấy vị trí GPS tự động hiện tại", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }

                // Simulate GPS Location Detection with LaunchedEffect
                if (isGpsLocating) {
                    LaunchedEffect(Unit) {
                        delay(1200)
                        addressInput = TextFieldValue("123 Nguyễn Huệ, P. Bến Nghé, Q.1, TP.HCM")
                        gpsNotice = "✅ GPS đã định vị thành công: 123 Nguyễn Huệ, Q.1"
                        isGpsLocating = false
                    }
                }

                gpsNotice?.let { notice ->
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = notice,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (notice.contains("thành công")) GreenPrimary else OrangeAccent
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(14.dp))

                // Manual Input
                Text(
                    text = "Hoặc nhập địa chỉ giao hàng thủ công:",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = addressInput,
                    onValueChange = { addressInput = it },
                    placeholder = { Text("Số nhà, Tên đường, Phường/Xã, Quận/Huyện...") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Confirm & Enter Main App Button
                Button(
                    onClick = {
                        val finalAddr = addressInput.text.ifBlank { "123 Nguyễn Huệ, P. Bến Nghé, Q.1, TP.HCM" }
                        onLocationConfirmed(finalAddr)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OrangeAccent)
                ) {
                    Text(
                        text = "🚀 BẮT ĐẦU ĐẶT MÓN NGON",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}

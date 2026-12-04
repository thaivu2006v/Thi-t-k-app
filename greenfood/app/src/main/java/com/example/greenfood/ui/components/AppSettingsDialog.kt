package com.example.greenfood.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenfood.ui.theme.GreenContainer
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppSettingsDialog(
    userName: String = "Nguyễn Văn Green",
    userPhone: String = "0987654321",
    userEmail: String = "green.user@greenfood.vn",
    isDarkMode: Boolean = false,
    onDarkModeToggle: (Boolean) -> Unit = {},
    onLogout: () -> Unit = {},
    onDismiss: () -> Unit,
    onClearCacheClick: () -> Unit = {}
) {
    var notificationsEnabled by remember { mutableStateOf(true) }
    var is2faEnabled by remember { mutableStateOf(true) }
    var isBiometricEnabled by remember { mutableStateOf(true) }
    var selectedLanguage by remember { mutableStateOf("Tiếng Việt 🇻🇳") }

    var userNameText by remember(userName) { mutableStateOf(userName.ifBlank { "Nguyễn Văn Green" }) }
    var isEditingName by remember { mutableStateOf(false) }
    var tempNameInput by remember { mutableStateOf(TextFieldValue(userNameText)) }

    var userEmailText by remember(userEmail) { mutableStateOf(userEmail.ifBlank { "green.user@greenfood.vn" }) }
    var isEditingEmail by remember { mutableStateOf(false) }
    var tempEmailInput by remember { mutableStateOf(TextFieldValue(userEmailText)) }

    var isChangingPassword by remember { mutableStateOf(false) }
    var currentPassword by remember { mutableStateOf(TextFieldValue("")) }
    var newPassword by remember { mutableStateOf(TextFieldValue("")) }
    var confirmPassword by remember { mutableStateOf(TextFieldValue("")) }
    var passwordChangeNotice by remember { mutableStateOf<String?>(null) }

    var isCacheCleared by remember { mutableStateOf(false) }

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
                    Icon(imageVector = Icons.Default.Settings, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Cài Đặt & Bảo Mật Tài Khoản",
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

            // Section 1: Account Profile & Security
            Text("👤 Quản lý tài khoản & Bảo mật", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = GreenPrimary)
            Spacer(modifier = Modifier.height(8.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    // Edit Name Row
                    if (!isEditingName) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.Person, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(text = "Họ và tên", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text(text = userNameText, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                }
                            }
                            TextButton(onClick = {
                                tempNameInput = TextFieldValue(userNameText)
                                isEditingName = true
                            }) {
                                Text(text = "Sửa", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = GreenPrimary)
                            }
                        }
                    } else {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text(text = "Nhập Họ và tên mới:", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                OutlinedTextField(
                                    value = tempNameInput,
                                    onValueChange = { tempNameInput = it },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(8.dp),
                                    singleLine = true
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Button(
                                    onClick = {
                                        if (tempNameInput.text.isNotBlank()) {
                                            userNameText = tempNameInput.text.trim()
                                        }
                                        isEditingName = false
                                    },
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text("Lưu", fontSize = 11.sp)
                                }
                            }
                        }
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    // Registered Phone Number
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.Phone, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(text = "Số điện thoại đăng ký", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(text = "$userPhone (Đã xác thực 🟢)", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    // Edit Email Row
                    if (!isEditingEmail) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.Email, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(text = "Email liên kết", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text(text = userEmailText, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                }
                            }
                            TextButton(onClick = {
                                tempEmailInput = TextFieldValue(userEmailText)
                                isEditingEmail = true
                            }) {
                                Text(text = "Đổi", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = GreenPrimary)
                            }
                        }
                    } else {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text(text = "Nhập Email mới:", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                OutlinedTextField(
                                    value = tempEmailInput,
                                    onValueChange = { tempEmailInput = it },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(8.dp),
                                    singleLine = true
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Button(
                                    onClick = {
                                        if (tempEmailInput.text.isNotBlank()) {
                                            userEmailText = tempEmailInput.text.trim()
                                        }
                                        isEditingEmail = false
                                    },
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text("Lưu", fontSize = 11.sp)
                                }
                            }
                        }
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    // Change Password Expandable
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { isChangingPassword = !isChangingPassword },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Lock, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Đổi Mật Khẩu Đăng Nhập", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Icon(imageVector = Icons.Default.ChevronRight, contentDescription = null, modifier = Modifier.size(18.dp))
                    }

                    if (isChangingPassword) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text("Nhập thông tin đổi mật khẩu:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = OrangeAccent)
                                Spacer(modifier = Modifier.height(6.dp))

                                OutlinedTextField(
                                    value = currentPassword,
                                    onValueChange = { currentPassword = it },
                                    placeholder = { Text("Mật khẩu hiện tại", fontSize = 11.sp) },
                                    visualTransformation = PasswordVisualTransformation(),
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp),
                                    singleLine = true
                                )
                                Spacer(modifier = Modifier.height(6.dp))

                                OutlinedTextField(
                                    value = newPassword,
                                    onValueChange = { newPassword = it },
                                    placeholder = { Text("Mật khẩu mới (Tối thiểu 6 ký tự)", fontSize = 11.sp) },
                                    visualTransformation = PasswordVisualTransformation(),
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp),
                                    singleLine = true
                                )
                                Spacer(modifier = Modifier.height(6.dp))

                                OutlinedTextField(
                                    value = confirmPassword,
                                    onValueChange = { confirmPassword = it },
                                    placeholder = { Text("Xác nhận mật khẩu mới", fontSize = 11.sp) },
                                    visualTransformation = PasswordVisualTransformation(),
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp),
                                    singleLine = true
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Button(
                                    onClick = {
                                        if (newPassword.text.length >= 6 && newPassword.text == confirmPassword.text) {
                                            passwordChangeNotice = "🎉 Đã đổi mật khẩu thành công!"
                                            currentPassword = TextFieldValue("")
                                            newPassword = TextFieldValue("")
                                            confirmPassword = TextFieldValue("")
                                            isChangingPassword = false
                                        } else {
                                            passwordChangeNotice = "❌ Mật khẩu mới chưa khớp hoặc dưới 6 ký tự!"
                                        }
                                    },
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = OrangeAccent),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Lưu Mật Khẩu Mới", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    passwordChangeNotice?.let { notice ->
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(text = notice, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = if (notice.contains("thành công")) GreenPrimary else Color.Red)
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    // 2FA Security Switch
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Security, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(text = "Xác thực 2 lớp (2FA OTP)", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(text = "Gửi mã SMS OTP khi đăng nhập máy mới", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Switch(checked = is2faEnabled, onCheckedChange = { is2faEnabled = it })
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    // Biometric Switch
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Fingerprint, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(text = "Xác thực Vân tay / FaceID", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(text = "Mở ứng dụng & xác nhận thanh toán", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Switch(checked = isBiometricEnabled, onCheckedChange = { isBiometricEnabled = it })
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    // Active Devices
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.PhoneAndroid, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(text = "Thiết bị đang đăng nhập", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(text = "Android Phone (Thiết bị này) • Online", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Section 2: Notifications & Display Settings
            Text("🔔 Giao diện & Cài đặt hệ thống", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = GreenPrimary)
            Spacer(modifier = Modifier.height(8.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    // Dark Mode Switch
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.DarkMode, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(text = "Giao diện Tối (Dark Mode)", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(text = if (isDarkMode) "🌙 Đang bật Dark Mode" else "☀️ Đang bật Light Mode", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Switch(
                            checked = isDarkMode,
                            onCheckedChange = { onDarkModeToggle(it) },
                            colors = SwitchDefaults.colors(checkedThumbColor = GreenPrimary)
                        )
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    // Notifications Toggle
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Notifications, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(text = "Thông báo đơn hàng live", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(text = "Theo dõi tài xế & tiến trình 7 bước", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Switch(checked = notificationsEnabled, onCheckedChange = { notificationsEnabled = it })
                    }

                    var promoNotifEnabled by remember { mutableStateOf(true) }
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    // Promo Notifications Switch
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.LocalOffer, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(text = "Thông báo khuyến mãi & Deal 9K", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(text = "Nhận tin voucher sốc & deal đồng giá", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Switch(checked = promoNotifEnabled, onCheckedChange = { promoNotifEnabled = it }, colors = SwitchDefaults.colors(checkedThumbColor = GreenPrimary))
                    }

                    var driverNotifEnabled by remember { mutableStateOf(true) }
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    // Driver & Chat Notifications Switch
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Message, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(text = "Thông báo tin nhắn từ Tài xế & AI", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(text = "Nhận thông báo chat khi tài xế gọi hoặc nhắn", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Switch(checked = driverNotifEnabled, onCheckedChange = { driverNotifEnabled = it }, colors = SwitchDefaults.colors(checkedThumbColor = GreenPrimary))
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    // Default Language Badge
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Language, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(text = "Ngôn ngữ hệ thống", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(text = "Ngôn ngữ mặc định ứng dụng", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Surface(
                            color = GreenContainer,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "Tiếng Việt 🇻🇳 (Mặc định)",
                                color = GreenPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Clear Cache Button
            OutlinedButton(
                onClick = {
                    isCacheCleared = true
                    onClearCacheClick()
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isCacheCleared) "🧹 Đã dọn dẹp bộ nhớ tạm (0.0 MB)" else "Dọn dẹp bộ nhớ tạm (Đã dùng 14.8 MB)",
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Logout Button
            Button(
                onClick = {
                    onDismiss()
                    onLogout()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(46.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Icon(imageVector = Icons.AutoMirrored.Filled.Logout, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Đăng Xuất Tài Khoản", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

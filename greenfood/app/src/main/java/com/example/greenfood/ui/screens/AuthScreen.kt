package com.example.greenfood.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MarkEmailRead
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenfood.ui.theme.GreenContainer
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent

@Composable
fun AuthScreen(
    onLogin: (phone: String, password: String) -> Boolean,
    onRegister: (name: String, phone: String, email: String, password: String) -> Boolean,
    onResetPassword: (phone: String, email: String, newPassword: String) -> Boolean = { _, _, _ -> false },
    onQuickSocialLogin: (name: String, phone: String, email: String) -> Unit
) {
    var isLoginMode by remember { mutableStateOf(true) }
    var isForgotPasswordMode by remember { mutableStateOf(false) }
    var forgotPasswordStep by remember { mutableIntStateOf(1) } // 1: ENTER_INFO, 2: ENTER_OTP, 3: RESET_PASSWORD

    // Form inputs
    var nameInput by rememberSaveable(stateSaver = TextFieldValue.Saver) { mutableStateOf(TextFieldValue("")) }
    var phoneInput by rememberSaveable(stateSaver = TextFieldValue.Saver) { mutableStateOf(TextFieldValue("")) }
    var emailInput by rememberSaveable(stateSaver = TextFieldValue.Saver) { mutableStateOf(TextFieldValue("")) }
    var otpInput by rememberSaveable(stateSaver = TextFieldValue.Saver) { mutableStateOf(TextFieldValue("")) }
    var passwordInput by rememberSaveable(stateSaver = TextFieldValue.Saver) { mutableStateOf(TextFieldValue("")) }
    var confirmPasswordInput by rememberSaveable(stateSaver = TextFieldValue.Saver) { mutableStateOf(TextFieldValue("")) }
    var passwordVisible by remember { mutableStateOf(false) }

    var errorMessage by remember { mutableStateOf<String?>(null) }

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
                // Logo Icon
                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .clip(CircleShape)
                        .background(GreenPrimary),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🌱", fontSize = 38.sp)
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "GreenFood",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 24.sp,
                    color = GreenPrimary
                )

                Text(
                    text = when {
                        isForgotPasswordMode && forgotPasswordStep == 1 -> "🔑 Khôi phục mật khẩu • Bước 1/3: Nhập SĐT & Email"
                        isForgotPasswordMode && forgotPasswordStep == 2 -> "✉️ Nhập mã OTP Email • Bước 2/3: Xác thực OTP"
                        isForgotPasswordMode && forgotPasswordStep == 3 -> "🔒 Tạo mật khẩu mới • Bước 3/3: Đặt lại mật khẩu"
                        isLoginMode -> "Đăng nhập thưởng thức món ngon tươi sạch 🥗"
                        else -> "Đăng ký tài khoản mới • Tặng Voucher 100K 🎁"
                    },
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Login / Register Toggle Tabs (Only shown when NOT in Forgot Password mode)
                if (!isForgotPasswordMode) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .padding(4.dp)
                    ) {
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    isLoginMode = true
                                    errorMessage = null
                                },
                            shape = RoundedCornerShape(10.dp),
                            color = if (isLoginMode) GreenPrimary else Color.Transparent
                        ) {
                            Text(
                                text = "Đăng Nhập",
                                color = if (isLoginMode) Color.White else MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                modifier = Modifier.padding(vertical = 10.dp),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    isLoginMode = false
                                    nameInput = TextFieldValue("")
                                    phoneInput = TextFieldValue("")
                                    emailInput = TextFieldValue("")
                                    passwordInput = TextFieldValue("")
                                    confirmPasswordInput = TextFieldValue("")
                                    errorMessage = null
                                },
                            shape = RoundedCornerShape(10.dp),
                            color = if (!isLoginMode) GreenPrimary else Color.Transparent
                        ) {
                            Text(
                                text = "Đăng Ký Mới",
                                color = if (!isLoginMode) Color.White else MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                modifier = Modifier.padding(vertical = 10.dp),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))
                }

                // Register Name Field (Only in Register Mode)
                AnimatedVisibility(visible = !isLoginMode && !isForgotPasswordMode) {
                    Column {
                        OutlinedTextField(
                            value = nameInput,
                            onValueChange = { nameInput = it },
                            label = { Text("Họ và tên") },
                            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = GreenPrimary) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            singleLine = true
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                    }
                }

                // Phone Input (Shown in Login, Register, OR Forgot Password Step 1)
                if (!isForgotPasswordMode || forgotPasswordStep == 1) {
                    OutlinedTextField(
                        value = phoneInput,
                        onValueChange = { phoneInput = it },
                        label = { Text(if (!isLoginMode) "Số điện thoại" else "Số điện thoại đã đăng ký") },
                        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = GreenPrimary) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                }

                // Email Input (In Register OR Forgot Password Step 1)
                if (!isLoginMode || (isForgotPasswordMode && forgotPasswordStep == 1)) {
                    OutlinedTextField(
                        value = emailInput,
                        onValueChange = { emailInput = it },
                        label = { Text("Email liên kết đã đăng ký") },
                        leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = GreenPrimary) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }

                // OTP Input (In Forgot Password Step 2)
                if (isForgotPasswordMode && forgotPasswordStep == 2) {
                    OutlinedTextField(
                        value = otpInput,
                        onValueChange = { otpInput = it },
                        label = { Text("Mã OTP xác thực (6 chữ số)") },
                        placeholder = { Text("Vd: 123456") },
                        leadingIcon = { Icon(Icons.Default.MarkEmailRead, contentDescription = null, tint = OrangeAccent) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }

                // Password Input (Shown in Login, Register, OR Forgot Password Step 3)
                if (!isForgotPasswordMode || forgotPasswordStep == 3) {
                    OutlinedTextField(
                        value = passwordInput,
                        onValueChange = { passwordInput = it },
                        label = { Text(if (isForgotPasswordMode) "Mật khẩu mới" else "Mật khẩu") },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = GreenPrimary) },
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                    contentDescription = null
                                )
                            }
                        },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true
                    )
                }

                // Confirm Password Input (In Register OR Forgot Password Step 3)
                if (!isLoginMode || (isForgotPasswordMode && forgotPasswordStep == 3)) {
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = confirmPasswordInput,
                        onValueChange = { confirmPasswordInput = it },
                        label = { Text(if (isForgotPasswordMode) "Nhập lại mật khẩu mới" else "Nhập lại mật khẩu") },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = GreenPrimary) },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true
                    )
                }

                // Forgot Password Trigger Link (In Login Mode)
                if (isLoginMode && !isForgotPasswordMode) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Text(
                            text = "🔑 Quên mật khẩu?",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = OrangeAccent,
                            modifier = Modifier.clickable {
                                isForgotPasswordMode = true
                                forgotPasswordStep = 1
                                phoneInput = TextFieldValue("")
                                emailInput = TextFieldValue("")
                                passwordInput = TextFieldValue("")
                                confirmPasswordInput = TextFieldValue("")
                                otpInput = TextFieldValue("")
                                errorMessage = null
                            }
                        )
                    }
                }

                errorMessage?.let { err ->
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = err,
                        color = if (err.contains("thành công") || err.contains("hợp lệ") || err.contains("OTP")) GreenPrimary else Color.Red,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Submit Button
                Button(
                    onClick = {
                        if (isForgotPasswordMode) {
                            when (forgotPasswordStep) {
                                1 -> {
                                    if (phoneInput.text.isBlank() || emailInput.text.isBlank()) {
                                        errorMessage = "Vui lòng nhập SĐT và Email liên kết đã đăng ký!"
                                        return@Button
                                    }
                                    forgotPasswordStep = 2
                                    errorMessage = "✉️ Mã OTP (6 chữ số) đã được gửi tới ${emailInput.text}! Vui lòng nhập mã để tiếp tục."
                                }
                                2 -> {
                                    if (otpInput.text.isBlank() || otpInput.text.trim().length < 4) {
                                        errorMessage = "Vui lòng nhập đủ 6 chữ số mã OTP!"
                                        return@Button
                                    }
                                    forgotPasswordStep = 3
                                    errorMessage = "✅ Mã OTP hợp lệ! Vui lòng nhập mật khẩu mới."
                                }
                                3 -> {
                                    if (passwordInput.text.isBlank() || confirmPasswordInput.text.isBlank()) {
                                        errorMessage = "Vui lòng nhập mật khẩu mới!"
                                        return@Button
                                    }
                                    if (passwordInput.text.trim() != confirmPasswordInput.text.trim()) {
                                        errorMessage = "❌ Mật khẩu mới nhập lại chưa trùng khớp!"
                                        return@Button
                                    }
                                    val success = onResetPassword(phoneInput.text.trim(), emailInput.text.trim(), passwordInput.text.trim())
                                    if (success) {
                                        isForgotPasswordMode = false
                                        isLoginMode = true
                                        forgotPasswordStep = 1
                                        errorMessage = "🎉 Đổi mật khẩu mới thành công! Vui lòng Đăng Nhập bằng mật khẩu mới."
                                        passwordInput = TextFieldValue("")
                                        confirmPasswordInput = TextFieldValue("")
                                    }
                                }
                            }
                        } else if (!isLoginMode) {
                            if (nameInput.text.isBlank() || phoneInput.text.isBlank() || passwordInput.text.isBlank() || confirmPasswordInput.text.isBlank()) {
                                errorMessage = "Vui lòng nhập đầy đủ thông tin đăng ký!"
                                return@Button
                            }
                            if (passwordInput.text.trim() != confirmPasswordInput.text.trim()) {
                                errorMessage = "❌ Mật khẩu nhập lại không trùng khớp! Vui lòng kiểm tra lại."
                                return@Button
                            }
                            val success = onRegister(nameInput.text.trim(), phoneInput.text.trim(), emailInput.text.trim(), passwordInput.text.trim())
                            if (success) {
                                isLoginMode = true
                                errorMessage = "🎉 Đăng ký thành công! Vui lòng nhập Mật Khẩu để Đăng Nhập."
                                passwordInput = TextFieldValue("")
                                confirmPasswordInput = TextFieldValue("")
                            }
                        } else {
                            if (phoneInput.text.isBlank() || passwordInput.text.isBlank()) {
                                errorMessage = "Vui lòng nhập số điện thoại và mật khẩu!"
                                return@Button
                            }
                            val success = onLogin(phoneInput.text.trim(), passwordInput.text.trim())
                            if (!success) {
                                errorMessage = "❌ Sai số điện thoại hoặc mật khẩu! Vui lòng kiểm tra lại."
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                ) {
                    Text(
                        text = when {
                            isForgotPasswordMode && forgotPasswordStep == 1 -> "📩 GỬI MÃ OTP VỀ EMAIL"
                            isForgotPasswordMode && forgotPasswordStep == 2 -> "✅ XÁC THỰC MÃ OTP"
                            isForgotPasswordMode && forgotPasswordStep == 3 -> "🔑 ĐỔI MẬT KHẨU MỚI"
                            isLoginMode -> "🚀 ĐĂNG NHẬP"
                            else -> "🌱 ĐĂNG KÝ"
                        },
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }

                // Back to Login link when in Forgot Password Mode
                if (isForgotPasswordMode) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "👈 Quay lại Đăng Nhập",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary,
                        modifier = Modifier.clickable {
                            isForgotPasswordMode = false
                            forgotPasswordStep = 1
                            errorMessage = null
                        }
                    )
                }

                // Quick Social Logins (Only shown when NOT in Forgot Password mode)
                if (!isForgotPasswordMode) {
                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Hoặc đăng nhập nhanh bằng",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onQuickSocialLogin("Nguyễn Văn Green", "0987654321", "google.user@gmail.com") },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("🌐 Google", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }

                        OutlinedButton(
                            onClick = { onQuickSocialLogin("Nguyễn Văn Green", "0987654321", "zalo.user@zalo.me") },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("🔷 Zalo ID", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = OrangeAccent)
                        }
                    }
                }
            }
        }
    }
}

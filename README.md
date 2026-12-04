<div align="center">

# 🌱 GREENFOOD

**Ứng dụng đặt đồ ăn, thức uống trực tuyến & tiêu dùng xanh (Healthy, Kcal, GreenPoints)**

[![Android](https://img.shields.io/badge/Android-Jetpack%20Compose-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/compose)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Architecture](https://img.shields.io/badge/Architecture-MVVM-00796B?style=for-the-badge)](https://developer.android.com/topic/architecture)
[![Gradle](https://img.shields.io/badge/Build-Gradle%209.6.0-02303A?style=for-the-badge&logo=gradle&logoColor=white)](https://gradle.org/)
[![Status](https://img.shields.io/badge/Status-Coursework%20Demo-2E7D32?style=for-the-badge)](#)

</div>

---

## 📋 Mục lục

- [Chạy nhanh](#-chạy-nhanh)
- [Giới thiệu](#-giới-thiệu)
- [Vấn đề & mục tiêu](#-vấn-đề--mục-tiêu)
- [Tính năng chính](#-tính-năng-chính)
- [Công nghệ sử dụng](#-công-nghệ-sử-dụng)
- [Kiến trúc hệ thống](#-kiến-trúc-hệ-thống)
- [Cài đặt chi tiết](#-cài-đặt-chi-tiết)
- [Luồng nghiệp vụ & Demo](#-luồng-nghiệp-vụ--demo)
- [Thành viên nhóm](#-thành-viên-nhóm)
- [Giấy phép](#-giấy-phép)

---

## ⚡ Chạy nhanh

Cần **Android Studio** (hỗ trợ Kotlin & Jetpack Compose) và **Android Emulator** hoặc thiết bị Android thật.

| Bước | Việc | Lệnh / Nơi làm |
| :---: | :--- | :--- |
| **1** | Lấy mã nguồn | `git clone https://github.com/[ten-nhom]/greenfood.git && cd greenfood` |
| **2** | Mở dự án | Mở thư mục gốc trong **Android Studio** và chờ **Gradle Sync** hoàn tất |
| **3** | Khởi chạy thiết bị | Bật **Android Emulator** hoặc kết nối điện thoại Android (bật *USB Debugging*) |
| **4** | Cài bản build có sẵn (nhanh) | Cài file `app/build/intermediates/apk/debug/app-debug.apk` |
| **5** | Chạy ứng dụng từ source | Chọn cấu hình `app` → bấm **Run (`Shift + F10`)** |

---

## 📖 Giới thiệu

**GreenFood** là ứng dụng di động Android được phát triển trong khuôn khổ môn **Lập trình thiết bị di động**, hướng tới trải nghiệm đặt đồ ăn và thức uống trực tuyến nhanh chóng, minh bạch thông tin dinh dưỡng (calo, nguyên liệu, tiêu chuẩn sạch) và khuyến khích thói quen tiêu dùng bền vững thông qua tích điểm **GreenPoints** và thống kê **CO2 tiết kiệm**.

---

## 🎯 Vấn đề & mục tiêu

### Vấn đề
* Khi đặt đồ ăn online, người dùng thường khó nhận biết lượng **calories**, thành phần nguyên liệu hoặc mức độ lành mạnh của món ăn.
* Các món ăn lành mạnh, ít dầu mỡ hoặc thực phẩm sạch thường bị trộn lẫn trong danh sách đồ ăn nhanh phổ thông, khó lọc theo nhu cầu.
* Thiếu cơ chế ghi nhận và khuyến khích thói quen ăn uống xanh, giảm phát thải qua từng đơn hàng.

### Mục tiêu
1. Cung cấp giao diện khám phá quán ăn, deal ưu đãi và tìm kiếm món ăn theo tên, **calories** hoặc nguyên liệu.
2. Hỗ trợ tùy chỉnh món (size, topping, ghi chú), quản lý giỏ hàng, áp dụng voucher và thanh toán linh hoạt.
3. Mô phỏng trọn vẹn vòng đời đơn hàng từ lúc đặt, chỉnh sửa nhanh, theo dõi giao hàng trực tiếp, liên hệ tài xế đến đánh giá và tích điểm **GreenPoints**.

---

## ✨ Tính năng chính

* **Trang chủ & Khám phá:** Hiển thị địa chỉ giao hàng, cụm deal giá tốt (`Deal 9K`, `Deal 15K`, `Bữa Trưa 39K`), banner ưu đãi (`DEAL9K`), dải quán đề xuất tự chuyển, bộ lọc nâng cao và danh sách quán ăn.
* **Tìm kiếm & Lọc thông minh:** Tìm theo món ăn, calories hoặc nguyên liệu; lọc nhanh theo danh mục (*Phở*, *Bún*, *Cơm Clean*...) và hashtag (*#Bán chạy*, *#Healthy*, *#Giảm cân*, *#Chiên không dầu*).
* **Chi tiết quán & Tùy chỉnh món:** Xem thực đơn quán, chọn kích thước (`FoodSize`), topping (`FoodTopping`) và thêm món vào giỏ.
* **Giỏ hàng, Voucher & Thanh toán:** Điều chỉnh số lượng món, chọn mã giảm giá (`VoucherPickerBottomSheet`), chọn phương thức thanh toán (*MoMo*, *ZaloPay*, *Tiền mặt COD*) và xác nhận đơn (`CheckoutBottomSheet`).
* **Theo dõi giao hàng & Hỗ trợ:** Theo dõi trạng thái đơn theo thời gian thực (`simulateAutoLiveDeliveryProgress`), đếm ngược chỉnh sửa đơn, chat/gọi tài xế, đánh giá đơn hoàn thành và trợ lý hỗ trợ (`AiSupportChatDialog`, `HelpCenterDialog`).
* **Hồ sơ cá nhân & GreenPoints:** Theo dõi số đơn đã đặt, lượng `CO2 Tiết kiệm`, điểm `GreenPoints`, quản lý sổ địa chỉ, phương thức thanh toán, kho voucher và cài đặt ứng dụng.

---

## 🛠️ Công nghệ sử dụng

| Thành phần | Công nghệ / Thư viện |
| :--- | :--- |
| **Nền tảng & Ngôn ngữ** | Android, Kotlin |
| **Giao diện (UI)** | Jetpack Compose, Material Design (`ui.theme`, `ui.screens`, `ui.components`) |
| **Quản lý trạng thái & Kiến trúc** | MVVM (`GreenFoodViewModel`, `GreenFoodUiState`) |
| **Mô hình & Dữ liệu mẫu** | Kotlin Data Classes / Models (`FoodItem`, `Order`, `CartItem`, `DriverInfo`...) & `MockData` |
| **Hệ thống build & Công cụ** | Gradle `9.6.0`, Android Studio, Git / GitHub |

---

## 🏗️ Kiến trúc hệ thống

Ứng dụng tổ chức theo kiến trúc **MVVM** kết hợp **Jetpack Compose** cho tầng giao diện phản ứng theo luồng trạng thái (`GreenFoodUiState`):

```mermaid
flowchart LR
    subgraph UI["UI Layer (Jetpack Compose)"]
        Screens["Screens\nHome, Search, Cart, Orders, Profile"]
        Components["Components & Sheets\nFoodDetail, Checkout, Voucher, DriverChat"]
    end

    subgraph VM["ViewModel & State Layer"]
        ViewModel["GreenFoodViewModel\n& GreenFoodUiState"]
        DeliverySim["Live Delivery Simulator\nsimulateAutoLiveDeliveryProgress"]
    end

    subgraph DATA["Data & Domain Layer"]
        Models["Domain Models\nFoodItem, CartItem, Order, VoucherRule"]
        Mock["MockData & Presets\nSizePresets, ToppingPresets, DriverGenerator"]
    end

    Screens <--> ViewModel
    Components <--> ViewModel
    ViewModel --> DeliverySim
    ViewModel <--> Models
    Models --- Mock

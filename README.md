# 🌱 GREENFOOD — ỨNG DỤNG ĐẶT MÓN ĂN SẠCH, LÀNH MẠNH & TIÊU DÙNG XANH

**GreenFood** là ứng dụng di động Android được phát triển bằng **Kotlin** và **Jetpack Compose** theo kiến trúc **MVVM**, hướng tới trải nghiệm đặt đồ ăn, thức uống trực tuyến minh bạch thông tin dinh dưỡng (Calories, nguyên liệu, tiêu chuẩn sạch) và khuyến khích thói quen sống xanh thông qua **GreenPoints** cùng thống kê **CO2 Tiết kiệm**.

---

## 📋 Mục lục

1. [Tổng quan dự án GreenFood](#1-tổng-quan-dự-án-greenfood)
2. [Vấn đề thực tế & giải pháp của GreenFood](#2-vấn-đề-thực-tế--giải-pháp-của-greenfood)
3. [Hệ thống màn hình & tính năng chi tiết](#3-hệ-thống-màn-hình--tính-năng-chi-tiết)
4. [Thành phần giao diện, BottomSheet & Dialog](#4-thành-phần-giao-diện-bottomsheet--dialog)
5. [Kiến trúc hệ thống & quản lý trạng thái (MVVM)](#5-kiến-trúc-hệ-thống--quản-lý-trạng-thái-mvvm)
6. [Cấu trúc thư mục & các gói mã nguồn](#6-cấu-trúc-thư-mục--các-gói-mã-nguồn)
7. [Luồng nghiệp vụ tiêu biểu trong ứng dụng](#7-luồng-nghiệp-vụ-tiêu-biểu-trong-ứng-dụng)
8. [Công nghệ sử dụng & môi trường phát triển](#8-công-nghệ-sử-dụng--môi-trường-phát-triển)
9. [Hướng dẫn cài đặt & chạy dự án](#9-hướng-dẫn-cài-đặt--chạy-dự-án)
10. [Quy trình làm việc nhóm & quản lý Git](#10-quy-trình-làm-việc-nhóm--quản-lý-git)
11. [Thông tin thành viên nhóm](#11-thành-viên-nhóm)
12. [Định hướng phát triển & ghi chú](#12-định-hướng-phát-triển--ghi-chú)

---

## 1. Tổng quan dự án GreenFood

Trong nhịp sống hiện đại, nhu cầu đặt đồ ăn và thức uống qua ứng dụng di động ngày càng phổ biến, nhưng người dùng quan tâm đến sức khỏe, kiểm soát cân nặng hoặc ăn uống lành mạnh thường gặp khó khăn khi tìm kiếm lựa chọn phù hợp. **GreenFood** được xây dựng như một nền tảng đặt món tập trung vào:

* **Minh bạch thông tin món ăn:** Hiển thị rõ lượng **calories**, thời gian chuẩn bị, giá bán / giá gốc và các thẻ phân loại như `#Bán chạy`, `#Healthy`, `#Giảm cân`, `#Chiên không dầu`.
* **Hệ sinh thái quán ăn & ưu đãi đa dạng:** Kết hợp các cụm ưu đãi theo khung giờ/mức giá (*Deal 9K*, *Deal 15K*, *Bữa Trưa 39K*, mã *DEAL9K*), quán ngon đề xuất tự chuyển, bộ lọc nâng cao theo giá và rating, cùng danh sách quán ăn chuẩn sạch (*Bếp Salad Healthy VietGAP*, *Burger Bơ House*, *Pizza Veggie Italia*, *Gà Rán Organic No-Oil*...).
* **Trải nghiệm đặt hàng & giao hàng trọn vẹn:** Từ chọn size, topping, áp voucher, chọn phương thức thanh toán (*MoMo*, *ZaloPay*, *Tiền mặt COD*) đến theo dõi tiến trình giao hàng trực tiếp, nhắn tin/gọi tài xế, đánh giá đơn hoàn thành và hỗ trợ qua trợ lý ảo / trung tâm trợ giúp.
* **Gắn kết tiêu dùng xanh:** Ghi nhận các chỉ số trực quan trên hồ sơ người dùng như **Đơn đã đặt**, **CO2 Tiết kiệm** và **GreenPoints**.

---

## 2. Vấn đề thực tế & giải pháp của GreenFood

| Khía cạnh | Vấn đề người dùng thường gặp | Cách GreenFood giải quyết |
| :--- | :--- | :--- |
| **Dinh dưỡng & Calo** | Nhiều ứng dụng đặt món ít hiển thị lượng calories hoặc nguyên liệu, khiến người ăn kiêng/tập luyện khó ước lượng khẩu phần. | Tích hợp tìm kiếm theo **món ăn, calories, nguyên liệu**, hiển thị thông số calo ngay trên thẻ món và lọc nhanh theo hashtag dinh dưỡng. |
| **Lọc món & quán sạch** | Món healthy, ít dầu mỡ hoặc quán chuẩn sạch dễ bị chìm giữa vô số lựa chọn đồ ăn nhanh thông thường. | Phân tách rõ danh mục (*Phở*, *Bún*, *Cơm Clean*...), cụm deal, quán ngon đề xuất và **Bộ Lọc Nâng Cao (Giá, Rating)**. |
| **Quản lý đơn & tương tác** | Người dùng cần thao tác nhanh sau khi đặt, theo dõi trạng thái giao hàng và liên hệ hỗ trợ khi cần. | Cung cấp luồng đơn hàng có đếm ngược chỉnh sửa, mô phỏng tiến trình giao hàng tự động, chat/gọi tài xế và chat hỗ trợ AI / trung tâm trợ giúp. |
| **Động lực sống xanh** | Thiếu phản hồi trực quan về giá trị bền vững từ thói quen lựa chọn bữa ăn của người dùng. | Hiển thị chỉ số **CO2 Tiết kiệm**, **GreenPoints**, hạng thành viên và kho voucher gắn với trải nghiệm người dùng. |

---

## 3. Hệ thống màn hình & tính năng chi tiết

Ứng dụng tổ chức các màn hình chính trong gói `com.example.greenfood.ui.screens`:

* **`AuthScreen`:** Xử lý luồng đăng nhập và xác thực tài khoản người dùng trước/trong quá trình sử dụng ứng dụng.
* **`LocationSetupScreen`:** Cho phép thiết lập và cập nhật địa chỉ giao hàng (ví dụ: `123 Nguyễn Huệ, P. Bến Nghé, Q.1, TP.HCM`).
* **`MainScreen`:** Điều phối bố cục tổng thể và thanh điều hướng dưới cùng gồm 6 tab: **Trang chủ**, **Tìm kiếm**, **Giỏ hàng**, **Yêu thích**, **Đơn hàng**, **Tôi**.
* **`HomeScreen`:**
  * Hiển thị thương hiệu **GreenFood**, địa chỉ giao hàng hiện tại và nút thông báo.
  * Thanh tìm kiếm nhanh (*Tìm Burger, Salad, Nước ép...*).
  * Khu vực **DEALS SẬP SÀN** (*Deal 9K*, *Deal 15K*, *Bữa Trưa 39K*...).
  * Khu vực **Ưu đãi đặc biệt** với banner nổi bật (như mã *DEAL9K*, *Flash Deal Đồng Giá 9K & 15K*...).
  * Khu vực **Quán ngon đề xuất (Tự chuyển)** kèm nhãn tự chuyển và thẻ ưu đãi (*Freeship 0Đ Mọi Đơn*, *Mua 1 Tặng 1 Nước...*).
  * Thanh **Bộ Lọc Nâng Cao (Giá, Rating)** và lưới **Danh Sách Các Quán Ăn** có nút lưu yêu thích, điểm đánh giá sao và thời gian giao dự kiến.
* **`SearchScreen`:**
  * Ô tìm kiếm theo **món ăn, calories, nguyên liệu**.
  * Dải chip danh mục (*Tất cả*, *Phở*, *Bún*, *Cơm Clean*...) và thẻ hashtag (*#Bán chạy*, *#Healthy*, *#Giảm cân*, *#Chiên không dầu*...).
  * Hiển thị tổng số kết quả và danh sách món ăn dạng lưới kèm thời gian chuẩn bị, mức `kcal`, giá bán, giá gạch ngang và nút thêm nhanh `+`.
* **`CartScreen`:** Quản lý các món ăn đã thêm vào giỏ, tăng/giảm số lượng, xem tổng tiền và mở luồng thanh toán.
* **`FavoritesScreen`:** Quản lý danh sách các quán ăn / món ăn đã đánh dấu yêu thích để truy cập nhanh.
* **`OrdersScreen`:** Theo dõi các đơn hàng đang giao và lịch sử đơn hàng, mở chi tiết đơn, tương tác giao hàng hoặc xem trạng thái hoàn tất.
* **`ProfileScreen`:**
  * Hiển thị thông tin tài khoản (ví dụ: *Nguyễn Văn Green*, số điện thoại, huy hiệu *Thành viên Bạc*).
  * Bảng thống kê 3 chỉ số nổi bật: **Đơn đã đặt**, **CO2 Tiết kiệm** (`kg`), **GreenPoints**.
  * Danh sách mục **Cài đặt & Tiện ích**: *Sổ địa chỉ giao hàng*, *Phương thức thanh toán* (*MoMo, ZaloPay, Tiền mặt COD*), *Kho Voucher & Đổi quà GreenPoints*, *Trung tâm trợ giúp & CSKH* và *Cài đặt ứng dụng*.

---

## 4. Thành phần giao diện, BottomSheet & Dialog

Gói `com.example.greenfood.ui.components` cung cấp các thành phần tái sử dụng và hộp thoại tương tác cho từng tác vụ cụ thể:

* **Thẻ & danh sách:** `FoodCard`, `RestaurantCard`, `NotificationItem`, `ChatMessage`, `AiChatMessage`.
* **Khám phá & tùy chỉnh món/quán:**
  * `FoodDetailBottomSheet`: Xem chi tiết món ăn, lựa chọn kích thước (`FoodSize` / `SizePresets`), topping (`FoodTopping` / `ToppingPresets`) và thêm vào giỏ.
  * `RestaurantDetailBottomSheet`: Xem thông tin quán ăn và danh sách món thuộc quán.
  * `DealItemsBottomSheet`: Hiển thị danh sách món áp dụng theo từng chương trình deal/ưu đãi.
  * `FilterBottomSheet`: Lọc quán/món theo các tiêu chí nâng cao như khoảng giá, mức đánh giá (`Rating`) và thuộc tính liên quan.
* **Giỏ hàng, voucher, hội viên & thanh toán:**
  * `CheckoutBottomSheet`: Xác nhận thông tin giao hàng, phương thức thanh toán, ưu đãi và hoàn tất đặt món.
  * `VoucherPickerBottomSheet`: Chọn mã giảm giá phù hợp với quy tắc áp dụng (`VoucherRule`).
  * `PaymentMethodsDialog`: Quản lý/lựa chọn phương thức thanh toán (*MoMo*, *ZaloPay*, *Tiền mặt COD*...).
  * `UnlimitedSubscriptionDialog`: Giới thiệu và quản lý gói ưu đãi hội viên.
* **Đơn hàng, giao tiếp & hỗ trợ:**
  * `OrderEditCountdownDialog`: Hộp thoại đếm ngược thời gian chỉnh sửa nhanh sau khi đặt đơn.
  * `OrderDetailDialog`: Xem chi tiết từng đơn hàng, món đã đặt, giá trị và trạng thái.
  * `OrderSuccessDialog` & `OrderDeliveredDialog`: Thông báo đặt hàng thành công và xác nhận/đánh giá khi đơn được giao thành công.
  * `DriverChatDialog` & `InAppCallDialog`: Nhắn tin và gọi điện trong ứng dụng với tài xế giao hàng.
  * `AiSupportChatDialog` & `HelpCenterDialog`: Hỗ trợ giải đáp thắc mắc, gợi ý món/tư vấn và tra cứu thông tin chăm sóc khách hàng.
* **Hệ thống & cài đặt:**
  * `NotificationsBottomSheet`: Xem danh sách thông báo trong ứng dụng.
  * `AppSettingsDialog`: Cấu hình thông báo, ngôn ngữ (ví dụ: *Tiếng Việt*) và các tùy chọn ứng dụng.

---

## 5. Kiến trúc hệ thống & quản lý trạng thái (MVVM)

Ứng dụng được triển khai theo kiến trúc **MVVM** nhằm tách bạch phần hiển thị giao diện Compose khỏi logic xử lý trạng thái và dữ liệu:

```mermaid
flowchart TB
    subgraph Presentation["Presentation Layer (Jetpack Compose)"]
        Main["MainScreen & Bottom Navigation"]
        Screens["Home / Search / Cart / Favorites / Orders / Profile / Auth / Location"]
        UIKit["BottomSheets, Dialogs, FoodCard, RestaurantCard, Theme"]
    end

    subgraph State["State & Business Logic (ui.viewmodel)"]
        VM["GreenFoodViewModel"]
        StateHolder["GreenFoodUiState, UserAccount, VoucherRule"]
        Sim["simulateAutoLiveDeliveryProgress"]
    end

    subgraph DataLayer["Data Layer (data.model & data.repository)"]
        Models["FoodItem, FoodCategory, FoodSize, FoodTopping, CartItem, Order, OrderStatus, DeliveryType, DriverInfo, PromoBanner, RestaurantAd"]
        Presets["SizePresets, ToppingPresets, DriverGenerator"]
        Repo["MockData"]
    end

    Main --> Screens
    Screens --> UIKit
    Screens <-->|"Sự kiện người dùng & quan sát State"| VM
    UIKit <-->|"Thao tác chọn món, lọc, voucher, thanh toán, chat/call"| VM
    VM --> StateHolder
    VM --> Sim
    VM <-->|"Đọc dữ liệu mẫu & tạo/cập nhật đơn hàng"| Repo
    Repo --> Models
    Repo --> Presets
```

* **`GreenFoodUiState` & `GreenFoodViewModel`:** Tập trung quản lý trạng thái toàn ứng dụng như danh mục, món ăn, quán ăn, banner, bộ lọc tìm kiếm, giỏ hàng, mã giảm giá, đơn hàng, trạng thái giao hàng trực tiếp, thông tin tài khoản (`UserAccount`) và các hộp thoại/bottom sheet đang mở.
* **`simulateAutoLiveDeliveryProgress`:** Cơ chế mô phỏng tiến trình giao hàng tự động theo thời gian thực để người dùng và người trình diễn có thể quan sát chuyển biến trạng thái đơn hàng ngay trên ứng dụng.
* **`MockData` & Presets:** Cung cấp tập dữ liệu mẫu phong phú cho danh sách quán ăn, món ăn, thông số calories/giá, ưu đãi, tài xế (`DriverGenerator`), kích thước (`SizePresets`) và topping (`ToppingPresets`).

---

## 6. Cấu trúc thư mục & các gói mã nguồn

```text
greenfood/
├── app/
│   ├── build.gradle / build.gradle.kts
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── java/com/example/greenfood/
│           │   ├── MainActivity.kt
│           │   ├── data/
│           │   │   ├── model/
│           │   │   │   ├── CartItem.kt
│           │   │   │   ├── DeliveryType.kt
│           │   │   │   ├── DriverGenerator.kt
│           │   │   │   ├── DriverInfo.kt
│           │   │   │   ├── FoodCategory.kt
│           │   │   │   ├── FoodItem.kt
│           │   │   │   ├── FoodSize.kt
│           │   │   │   ├── FoodTopping.kt
│           │   │   │   ├── Order.kt
│           │   │   │   ├── OrderStatus.kt
│           │   │   │   ├── PromoBanner.kt
│           │   │   │   ├── RestaurantAd.kt
│           │   │   │   ├── SizePresets.kt
│           │   │   │   └── ToppingPresets.kt
│           │   │   └── repository/
│           │   │       └── MockData.kt
│           │   └── ui/
│           │       ├── components/
│           │       │   ├── AiSupportChatDialog.kt
│           │       │   ├── AppSettingsDialog.kt
│           │       │   ├── CheckoutBottomSheet.kt
│           │       │   ├── DealItemsBottomSheet.kt
│           │       │   ├── DriverChatDialog.kt
│           │       │   ├── FilterBottomSheet.kt
│           │       │   ├── FoodCard.kt
│           │       │   ├── FoodDetailBottomSheet.kt
│           │       │   ├── HelpCenterDialog.kt
│           │       │   ├── InAppCallDialog.kt
│           │       │   ├── NotificationsBottomSheet.kt
│           │       │   ├── OrderDeliveredDialog.kt
│           │       │   ├── OrderDetailDialog.kt
│           │       │   ├── OrderEditCountdownDialog.kt
│           │       │   ├── OrderSuccessDialog.kt
│           │       │   ├── PaymentMethodsDialog.kt
│           │       │   ├── RestaurantCard.kt
│           │       │   ├── RestaurantDetailBottomSheet.kt
│           │       │   ├── UnlimitedSubscriptionDialog.kt
│           │       │   └── VoucherPickerBottomSheet.kt
│           │       ├── screens/
│           │       │   ├── AuthScreen.kt
│           │       │   ├── CartScreen.kt
│           │       │   ├── FavoritesScreen.kt
│           │       │   ├── HomeScreen.kt
│           │       │   ├── LocationSetupScreen.kt
│           │       │   ├── MainScreen.kt
│           │       │   ├── OrdersScreen.kt
│           │       │   ├── ProfileScreen.kt
│           │       │   └── SearchScreen.kt
│           │       ├── theme/
│           │       │   ├── Color.kt
│           │       │   ├── Theme.kt
│           │       │   └── Type.kt
│           │       └── viewmodel/
│           │           ├── GreenFoodUiState.kt
│           │           ├── GreenFoodViewModel.kt
│           │           ├── UserAccount.kt
│           │           └── VoucherRule.kt
│           └── res/
└── gradle/
```

---

## 7. Luồng nghiệp vụ tiêu biểu trong ứng dụng

### Luồng 1: Khám phá ưu đãi, lọc quán & tìm kiếm món theo calories
1. Người dùng mở **Trang chủ** (`HomeScreen`) để xem địa chỉ nhận hàng, chọn deal (*Deal 9K*, *Deal 15K*, *Bữa Trưa 39K*), mở **Bộ Lọc Nâng Cao (Giá, Rating)** hoặc chọn quán ăn từ danh sách.
2. Khi cần tìm món cụ thể theo năng lượng hoặc nguyên liệu, người dùng chuyển sang **Tìm kiếm** (`SearchScreen`), nhập từ khóa (món ăn, `calories`, nguyên liệu) và chọn chip danh mục hoặc thẻ hashtag (`#Healthy`, `#Giảm cân`, `#Chiên không dầu`...).
3. Người dùng có thể bấm `+` để thêm nhanh hoặc mở `FoodDetailBottomSheet` để chọn `FoodSize` và `FoodTopping`.

### Luồng 2: Giỏ hàng, chọn voucher & đặt hàng
1. Tại **Giỏ hàng** (`CartScreen`), người dùng kiểm tra danh sách `CartItem` và điều chỉnh số lượng.
2. Mở `VoucherPickerBottomSheet` để áp dụng voucher hợp lệ theo `VoucherRule`, chọn phương thức thanh toán (*MoMo*, *ZaloPay*, *Tiền mặt COD*) qua `PaymentMethodsDialog` và xác nhận đặt hàng tại `CheckoutBottomSheet`.
3. Hệ thống tạo `Order`, hiển thị `OrderEditCountdownDialog` (đếm ngược chỉnh sửa đơn) và `OrderSuccessDialog`.

### Luồng 3: Theo dõi giao hàng trực tiếp, tương tác tài xế & tích điểm xanh
1. Trong **Đơn hàng** (`OrdersScreen`), tiến trình giao hàng được cập nhật tự động thông qua `simulateAutoLiveDeliveryProgress` cùng thông tin tài xế từ `DriverGenerator` / `DriverInfo`.
2. Người dùng có thể mở `DriverChatDialog` để nhắn tin, `InAppCallDialog` để gọi điện trong ứng dụng hoặc xem `OrderDetailDialog`.
3. Khi đơn hoàn tất, `OrderDeliveredDialog` hiển thị xác nhận giao hàng và các chỉ số trên **Hồ sơ** (`ProfileScreen`) như **Đơn đã đặt**, **CO2 Tiết kiệm** và **GreenPoints** được phản ánh tương ứng.

---

## 8. Công nghệ sử dụng & môi trường phát triển

* **Ngôn ngữ lập trình:** Kotlin
* **Bộ công cụ giao diện:** Jetpack Compose
* **Kiến trúc:** MVVM (`GreenFoodViewModel`, `GreenFoodUiState`, `VoucherRule`, `UserAccount`)
* **Hệ thống build:** Gradle `9.6.0` (Android Gradle Plugin / Kotlin compiler cho Android)
* **Môi trường phát triển & thiết kế:** Android Studio, Figma (thiết kế hệ thống màn hình và luồng tương tác)

---

## 9. Hướng dẫn cài đặt & chạy dự án

### Yêu cầu trước khi chạy
* **Android Studio** đã cài đặt Android SDK và hỗ trợ phiên bản Gradle của dự án (`9.6.0`).
* **Android Emulator** (máy ảo) hoặc thiết bị điện thoại Android đã bật chế độ nhà phát triển & *USB Debugging*.

### Các bước chạy từ mã nguồn
1. Clone repository về máy tính:
   ```bash
   git clone https://github.com/[ten-nhom]/greenfood.git
   cd greenfood
   ```
2. Mở **Android Studio**, chọn **Open** và trỏ tới thư mục `greenfood`.
3. Chờ **Gradle Sync** hoàn tất việc tải thư viện và lập chỉ mục dự án.
4. Khởi động **Android Emulator** trong **Device Manager** hoặc kết nối thiết bị Android thật.
5. Chọn cấu hình `app` và nhấn **Run** để biên dịch và chạy ứng dụng.

### Cài đặt nhanh bản build debug có sẵn (nếu có)
Nếu bản debug đã được build sẵn tại `app/build/intermediates/apk/debug/app-debug.apk`, có thể cài trực tiếp lên thiết bị/emulator đang kết nối bằng lệnh:
```bash
adb install -r app/build/intermediates/apk/debug/app-debug.apk
```

---

## 10. Quy trình làm việc nhóm & quản lý Git

* **Quản lý nhánh:** Giữ nhánh chính (`main` / `master`) ổn định; tạo các nhánh riêng theo tính năng/màn hình khi phát triển và kiểm tra kỹ trước khi merge.
* **Vệ sinh repository:** Đảm bảo `.gitignore` loại trừ các thư mục sinh tự động hoặc cache cục bộ như `.gradle/`, `.idea/caches/`, `app/build/`, `.kotlin/` trước khi push mã nguồn lên GitHub.
* **Đối chiếu thiết kế & hiện thực:** Thường xuyên đối chiếu các màn hình và bottom sheet trên Figma với giao diện Compose thực tế để đồng bộ bố cục, màu sắc, trạng thái và luồng thao tác.

---

## 11. Thông tin thành viên nhóm

| STT | Họ và tên | MSSV | Vai trò & Nhiệm vụ chính | GitHub cá nhân |
| :---: | :--- | :--- | :--- | :--- |
| **1** | *[Họ và tên thành viên 1]* | *[MSSV 1]* | *[Phụ trách kiến trúc MVVM, ViewModel, giỏ hàng, thanh toán, mô phỏng giao hàng & luồng tương tác]* | `https://github.com/[username-1]` |
| **2** | *[Họ và tên thành viên 2]* | *[MSSV 2]* | *[Phụ trách giao diện Jetpack Compose, màn hình Trang chủ/Tìm kiếm/Hồ sơ, dữ liệu mẫu & đối chiếu Figma]* | `https://github.com/[username-2]` |

---

## 12. Định hướng phát triển & ghi chú

* **Kết nối dữ liệu thực:** Chuyển đổi từ dữ liệu mẫu cục bộ (`MockData`) sang REST API / cơ sở dữ liệu đám mây để đồng bộ thực đơn, tồn kho, voucher và lịch sử đơn hàng theo thời gian thực.
* **Bản đồ & định vị thực tế:** Tích hợp dịch vụ bản đồ và GPS thật để tính khoảng cách giao hàng, phí ship động và theo dõi vị trí tài xế trực tiếp.
* **Xác thực & bảo mật:** Hoàn thiện đăng nhập/đăng ký tài khoản thực tế, lưu trữ an toàn thông tin phiên đăng nhập và phân quyền người dùng.
* **Kiểm thử tự động:** Bổ sung unit test cho `GreenFoodViewModel` và `VoucherRule`, kết hợp UI test cho các luồng tìm kiếm, thêm món, đặt hàng và theo dõi đơn.

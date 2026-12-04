package com.example.greenfood.data.repository

import com.example.greenfood.data.model.CartItem
import com.example.greenfood.data.model.FoodCategory
import com.example.greenfood.data.model.FoodItem
import com.example.greenfood.data.model.Order
import com.example.greenfood.data.model.OrderStatus
import com.example.greenfood.data.model.PromoBanner
import com.example.greenfood.data.model.RestaurantAd
import com.example.greenfood.data.model.SizePresets
import com.example.greenfood.data.model.ToppingPresets

object MockData {
    val categories = listOf(
        FoodCategory("all", "Tất cả", "🥗"),
        FoodCategory("pho", "Phở", "🍜"),
        FoodCategory("bun", "Bún", "🍲"),
        FoodCategory("rice", "Cơm Clean", "🍚"),
        FoodCategory("burger", "Burger & Bánh Mì", "🍔"),
        FoodCategory("salad", "Salad & Poke", "🥗"),
        FoodCategory("pizza", "Pizza Veggie", "🍕"),
        FoodCategory("chicken", "Gà Rán Organic", "🍗"),
        FoodCategory("vegan", "Món Chay / Vegan", "🌱"),
        FoodCategory("milktea", "Trà Sữa", "🧋"),
        FoodCategory("coffee", "Cà Phê", "☕"),
        FoodCategory("drinks", "Nước Ép & Smoothies", "🥤"),
        FoodCategory("water", "Nước Suối Khoáng", "💧")
    )

    // 40 Unique Restaurants!
    val restaurantAds: List<RestaurantAd> = buildList {
        val names = listOf(
            "Bếp Salad Healthy VietGAP", "Burger Bơ House Organic", "Pizza Veggie Italia",
            "Gà Rán Organic No-Oil", "Smoothie & Juice Cold-Pressed Bar", "Cơm Tấm Yến Mạch Clean",
            "Phở Bò Wagyu Healthy Bar", "Trà Sữa Clean Jasmine Tea", "Cold Brew & Specialty Coffee",
            "Poke Bowl & Sushi Nhật Bản", "Bún Bò Huế Chay Thanh Tịnh", "Bánh Mì Lúa Mạch Pâté Nấm",
            "Bếp Lẩu Nấm Thiên Nhiên Organics", "Bún Mắm Healthy Miền Tây", "Trà Trái Cây Tươi Cold-Brew",
            "Cơm Gà Hải Nam Ép Dừa VietGAP", "Gỏi Cuốn & Bánh Xèo Healthy", "Bánh Nướng Yến Mạch & Tart Táo",
            "Nước Ép Cần Tây & Kale Detox", "Nước Suối & Khoáng Thiên Nhiên Bar", "Cơm Thố Cháy Tỏi Gạo Lứt",
            "Mỳ Ý Sốt Cà Tươi & Bò Organic", "Bún Đậu Mắm Tôm Healthy Veggie", "Lẩu Thái Chay Chua Cay",
            "Salad Cá Hồi Sốt Bơ Tỏi", "Steak Bò Angus Áp Chảo Bơ Tỏi", "Trà Matcha Uji & Sữa Hạt",
            "Bánh Cuốn Tây Sơn Gạo Lứt", "Bún Chả Hà Nội Nướng Mật Ong", "Cháo Yến Mạch Thịt Bằm Organic",
            "Súp Cua & Nấm Bờ Đông", "Bánh Bao Nguyên Cám Nhân Thịt Bò", "Cơm Chiên Dương Châu Gạo Lứt",
            "Bún Riêu Cua Đồng Clean", "Bánh Canh Cua Cao Cấp VietGAP", "Hủ Tiếu Nam Vang Khô Healthy",
            "Mỳ Quảng Gà Ta Hữu Cơ", "Nước Mát Sâm Dứa Hạt Chia", "Sữa Hạt Óc Chó & Hạnh Nhân Bar",
            "Chè Dưỡng Nhan Tuyết Yến Organic"
        )
        val taglines = listOf(
            "Rau củ hái trong ngày • Chuẩn VietGAP", "Thịt bò Angus áp chảo & Bơ dẻo chín mọng",
            "Bánh nướng củi củ • Đế yến mạch giòn tan", "Chiên không dầu 100% • Da giòn rụm rụm",
            "100% Trái cây nguyên chất ép lạnh tươi", "Sườn nướng mật ong & gạo lứt Bến Tre",
            "Nước dùng thảo mộc ninh 18 tiếng", "Trà lá hữu cơ & Sữa hạt hạnh nhân",
            "Hạt Arabica Cầu Đất rang mộc thủ công", "Cá hồi Nauy tươi mọng xếp lớp",
            "Chua thanh tự nhiên • Nguyên liệu chay tươi", "Pâté nấm đùi gà & giò chay cao cấp"
        )
        val emojis = listOf("🥗", "🍔", "🍕", "🍗", "🥤", "🍚", "🍜", "🧋", "☕", "🍱", "🍲", "🥖", "🥘", "🍜", "🍓", "🍛", "🌯", "🧁", "🥬", "💧", "🍚", "🍝", "🍱", "🍲", "🥗", "🥩", "🍵", "🌯", "🍜", "🥣", "🍲", "🥟", "🍳", "🦀", "🍜", "🍲", "🍜", "🍹", "🥛", "🍧")
        val promoBadges = listOf("🔥 Giảm 30% Đơn từ 70K", "⚡ Flash Deal 9K & 15K", "🎉 Mua 1 Tặng 1 Nước Ép", "🍗 Deal 15K Gà Popcorn", "🍱 Bữa Trưa 39K", "🚚 Freeship 0Đ Mọi Đơn")
        val colors = listOf(0xFF2E7D32, 0xFFE53935, 0xFFEF6C00, 0xFF388E3C, 0xFF0288D1, 0xFF8E24AA, 0xFF4E342E, 0xFF00695C)

        for (i in 1..40) {
            add(
                RestaurantAd(
                    id = "r$i",
                    name = names.getOrElse(i - 1) { "Quán Ăn GreenFood #$i" },
                    tagline = taglines.getOrElse((i - 1) % taglines.size) { "Nguồn nguyên liệu tươi sạch chuẩn VietGAP 100%" },
                    rating = (47..50).random() / 10.0,
                    deliveryTime = "${(8..15).random()}-${(18..25).random()} phút",
                    promoBadge = promoBadges.random(),
                    emoji = emojis.getOrElse(i - 1) { "🥗" },
                    backgroundColorHex = colors.random()
                )
            )
        }
    }

    val promoBanners = listOf(
        PromoBanner(
            id = "p0",
            title = "⚡ Flash Deal Đồng Giá 9K & 15K",
            description = "Nước ép Táo 9K, Gà Popcorn 15K cho đơn từ 39K!",
            code = "DEAL9K",
            discountText = "Chỉ 9K",
            emoji = "⚡",
            backgroundColorHex = 0xFFE53935
        ),
        PromoBanner(
            id = "p1",
            title = "🍱 Bữa Trưa Tiết Kiệm 39K",
            description = "Burger Bò Bơ & Salad Ức Gà chỉ 39,000đ trưa nay",
            code = "TRUA39K",
            discountText = "39K",
            emoji = "🍱",
            backgroundColorHex = 0xFF2E7D32
        ),
        PromoBanner(
            id = "p2",
            title = "🛵 Giảm 15K Đơn Từ 39K",
            description = "Nhập mã DON39K giảm 15,000đ cho đơn từ 39K",
            code = "DON39K",
            discountText = "-15K",
            emoji = "🔥",
            backgroundColorHex = 0xFFFF6F00
        ),
        PromoBanner(
            id = "p3",
            title = "🚚 Freeship 25K Đơn Từ 99K",
            description = "Nhập mã FREESHIP giảm 25,000đ phí giao hàng",
            code = "FREESHIP",
            discountText = "25k Ship",
            emoji = "🛵",
            backgroundColorHex = 0xFF1E88E5
        )
    )

    // 600+ Unique Food & Beverage Items with 100% Strict Category Alignment!
    val foodItems: List<FoodItem> = buildList {
        var foodCount = 1

        // ☕ 1. COFFEE SPECIALTY ITEMS
        add(FoodItem("f_cf1", "Cold Brew Arabica Cầu Đất Ủ Lạnh 18H", "Hạt Arabica Cầu Đất rang mộc mọng thơm vị trái cây chín, ủ lạnh 18 tiếng.", 35000.0, 45000.0, 4.9, 820, 8, 45, "coffee", "☕", true, true, listOf("Cold Brew", "Cà phê", "Cầu Đất"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_cf2", "Cà Phê Muối Kem Béo Sài Gòn", "Cà phê phin Đắk Lắk đậm đà phủ lớp kem béo mặn nhẹ quyến rũ.", 29000.0, 38000.0, 4.9, 950, 8, 120, "coffee", "☕", true, true, listOf("Cà phê muối", "Cà phê"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_cf3", "Espresso Macchiato Sữa Hạnh Nhân", "Espresso nguyên chất đôi kết hợp bọt sữa hạnh nhân béo ngậy.", 32000.0, 40000.0, 4.8, 410, 8, 85, "coffee", "☕", false, false, listOf("Espresso", "Sữa hạt"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_cf4", "Americano Đá Mát Lạnh Cầu Đất", "Cà phê Arabica pha loãng đá lạnh thanh nhẹ giải nhiệt.", 25000.0, 32000.0, 4.7, 630, 5, 15, "coffee", "☕", true, false, listOf("Americano", "Cà phê"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_cf5", "Latte Bơ Sáp Đắk Lắk Fit", "Sự kết hợp độc đáo giữa Espresso và bơ sáp Đắk Lắk xay nhuyễn béo thơm.", 42000.0, 50000.0, 5.0, 520, 10, 180, "coffee", "☕", true, true, listOf("Latte Bơ", "Cà phê"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🧋 2. MILK TEA & TEA ITEMS
        add(FoodItem("f_mt1", "Trà Sữa Jasmine Oolong Hạnh Nhân", "Trà Jasmine Oolong hữu cơ ủ tươi kết hợp sữa hạt hạnh nhân thanh nhẹ.", 38000.0, 45000.0, 4.8, 1100, 8, 150, "milktea", "🧋", true, true, listOf("Trà sữa", "Jasmine"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_mt2", "Trà Trái Cây Tươi Dầm Dâu Tây Đà Lạt", "Lá trà xanh Thái Nguyên dầm dâu tươi Đà Lạt mọng nước ngọt thanh.", 35000.0, 42000.0, 4.9, 890, 8, 90, "drinks", "🍓", true, true, listOf("Trà trái cây", "Dâu tây"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_mt3", "Trà Matcha Uji Nhật Bản Sữa Hạt", "Bột Matcha Uji nguyên chất nhập khẩu Nhật Bản béo đậm vị trà trà.", 45000.0, 55000.0, 5.0, 740, 8, 140, "milktea", "🍵", true, true, listOf("Matcha", "Uji"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 💧 3. WATER & MINERAL DRINKS
        add(FoodItem("f_w1", "Nước Suối Tinh Khiết GreenWater 500ml", "Nước suối đóng chai tinh khiết tiệt trùng 100%, bổ sung khoáng nhẹ.", 10000.0, 12000.0, 5.0, 1500, 3, 0, "water", "💧", true, true, listOf("Nước suối", "GreenWater", "Deal 9K"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_w2", "Nước Khoáng Aquafina Chai 500ml", "Nước khoáng tinh khiết Aquafina đóng chai mát lạnh nguyên bản.", 12000.0, 15000.0, 4.9, 1300, 3, 0, "water", "💦", true, false, listOf("Aquafina", "Nước khoáng"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_w3", "Nước Khoáng Dasani Chai 500ml", "Nước khoáng thiên nhiên Dasani chai giải khát thanh nhẹ.", 11000.0, 14000.0, 4.8, 980, 3, 0, "water", "🍶", true, false, listOf("Dasani", "Nước khoáng"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🍕 4. PIZZA ITEMS
        add(FoodItem("f_pz1", "Pizza Veggie Italia Đế Yến Mạch Nấm Hữu Cơ", "Pizza nướng củi Italia đế yến mạch giòn rụm phủ nấm đùi gà & phô mai Mozzarella.", 89000.0, 110000.0, 4.9, 620, 18, 520, "pizza", "🍕", true, true, listOf("Pizza", "Veggie", "Italia"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_pz2", "Pizza Bơ Sáp Đắk Lắk & Phô Mai Béo", "Pizza đế lúa mạch nướng củi phủ bơ sáp Đắk Lắk béo dẻo & phô mai kéo sợi.", 79000.0, 95000.0, 4.8, 480, 18, 490, "pizza", "🍕", true, true, listOf("Pizza", "Bơ sáp"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_pz3", "Pizza Ức Gà Xé Sốt BBQ Organic", "Pizza sốt BBQ cay ngọt phủ ức gà tơ áp chảo xé sợi & ớt chuông VietGAP.", 85000.0, 99000.0, 4.9, 730, 18, 540, "pizza", "🍕", true, false, listOf("Pizza", "Ức gà"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_pz4", "Pizza Chay Cà Chua Nướng Củi VietGAP", "Pizza thuần chay đế nguyên cám phủ cà chua tươi, húng tây & nấm đùi gà.", 75000.0, 89000.0, 4.8, 390, 18, 430, "pizza", "🍕", true, true, listOf("Pizza chay", "VietGAP"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🍗 5. CHICKEN ORGANIC ITEMS
        add(FoodItem("f_ck1", "Gà Rán Organic Chiên Không Dầu No-Oil", "Gà ta thả vườn chiên không dầu 100%, da giòn rụm rụm không ngấy mỡ.", 65000.0, 78000.0, 4.9, 1200, 15, 380, "chicken", "🍗", true, true, listOf("Gà rán", "Chiên không dầu"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_ck2", "Cánh Gà Sốt Mật Ong Yến Mạch Giòn", "Cánh gà tươi ướp mật ong rừng áo lớp yến mạch giòn thơm cay nhẹ.", 55000.0, 68000.0, 4.9, 890, 12, 340, "chicken", "🍗", true, true, listOf("Cánh gà", "Mật ong"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_ck3", "Gà Popcorn Yến Mạch Flash Deal 15K", "Gà viên Popcorn bọc yến mạch giòn rụm chiên không dầu thơm nức.", 15000.0, 28000.0, 4.8, 1500, 10, 180, "chicken", "🍗", true, true, listOf("Gà Popcorn", "Deal 15K"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_ck4", "Đùi Gà Tơ Áp Chảo Sốt Bơ Tỏi", "Đùi gà tơ mọng nước áp chảo sốt bơ tỏi thơm lừng ăn kèm xà lách.", 49000.0, 59000.0, 4.8, 670, 12, 320, "chicken", "🍗", false, false, listOf("Đùi gà", "Bơ tỏi"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🍣 6. SUSHI & POKE BOWL ITEMS
        add(FoodItem("f_pk1", "Poke Bowl Cá Hồi Nauy & Bơ Sáp Fit", "Sashimi cá hồi Nauy tươi mọng, bơ sáp Đắk Lắk, rong biển & cơm gạo lứt.", 89000.0, 105000.0, 5.0, 910, 12, 420, "salad", "🍱", true, true, listOf("Poke Bowl", "Cá hồi", "Bơ sáp"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_pk2", "Sushi Cuốn Bơ & Tôm Đất Cà Mau", "Cuốn Sushi cơm gạo lứt kẹp tôm đất tươi Cà Mau & bơ dẻo chín mọng.", 69000.0, 82000.0, 4.9, 580, 12, 360, "salad", "🍣", true, false, listOf("Sushi", "Tôm đất"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_pk3", "Sashimi Cá Hồi Tươi Mọng 100g", "Cá hồi Nauy tươi nguyên con thái lát ăn kèm mù tạt & gừng hồng.", 99000.0, 120000.0, 5.0, 1100, 8, 220, "salad", "🐟", true, true, listOf("Sashimi", "Cá hồi"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🍧 7. CHÈ & TRÁNG MIỆNG ITEMS
        add(FoodItem("f_ch1", "Chè Dưỡng Nhan Tuyết Yến Hạt Chia Organic", "Chè dưỡng nhan tuyết yến, nhựa đào, hạt chia & táo đỏ Tân Cương mát lạnh.", 29000.0, 38000.0, 4.9, 1100, 5, 120, "drinks", "🍧", true, true, listOf("Chè", "Dưỡng nhan", "Tuyệt yến"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_ch2", "Chè Bưởi An Giang Nước Cốt Dừa Bến Tre", "Cùi bưởi giòn sần sật bọc bột năng, nước cốt dừa béo ngậy thơm nức.", 25000.0, 32000.0, 4.8, 850, 5, 140, "drinks", "🍧", true, true, listOf("Chè bưởi", "An Giang"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_ch3", "Chè Khúc Bạch Trái Cây Tươi Đà Lạt", "Khúc bạch phô mai béo dẻo ăn kèm nhãn xuồng, dâu tây & hạnh nhân lát.", 35000.0, 42000.0, 5.0, 920, 5, 160, "drinks", "🍧", true, true, listOf("Chè khúc bạch", "Đà Lạt"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🍜 8. HỦ TIẾU & MỲ QUẢNG & BÁNH CANH ITEMS
        add(FoodItem("f_ht1", "Hủ Tiếu Nam Vang Khô Healthy VietGAP", "Hủ tiếu mì trứng mềm dai rưới sốt xì dầu đặc biệt, kèm tôm đất & thịt heo tơ.", 49000.0, 58000.0, 4.9, 780, 10, 380, "noodles", "🍲", true, true, listOf("Hủ tiếu", "Nam Vang"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_mq1", "Mỳ Quảng Gà Ta Hữu Cơ Bánh Tráng Giòn", "Mỳ Quảng sợi nghệ vàng tươi, thịt gà ta xé phay & bánh tráng nướng Mạch.", 45000.0, 55000.0, 4.9, 650, 10, 360, "noodles", "🍜", true, true, listOf("Mỳ Quảng", "Gà ta"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_bc1", "Bánh Canh Cua Cao Cấp VietGAP", "Bánh canh bột lọc mọng mướt, thịt cua biển Cà Mau & chả cua nêm nếm đậm đà.", 59000.0, 69000.0, 5.0, 890, 12, 410, "noodles", "🦀", true, true, listOf("Bánh canh", "Cua biển"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🥛 9. SỮA HẠT ITEMS
        add(FoodItem("f_sh1", "Sữa Hạt Óc Chó & Hạnh Nhân Nguyên Chất", "Sữa hạt óc chó Mỹ & hạnh nhân xay sánh mịn, không đường tinh luyện.", 28000.0, 35000.0, 4.9, 930, 5, 80, "milktea", "🥛", true, true, listOf("Sữa hạt", "Óc chó"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_sh2", "Sữa Hạt Dừa & Yến Mạch Bến Tre", "Sữa hạt yến mạch nguyên cám thơm mùi nước cốt dừa tươi Bến Tre.", 25000.0, 32000.0, 4.8, 620, 5, 75, "milktea", "🥛", true, false, listOf("Sữa hạt", "Yến mạch"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🥘 10. LẨU NẤM ITEMS
        add(FoodItem("f_ln1", "Set Lẩu Nấm Thiên Nhiên VietGAP Chay", "Set lẩu 8 loại nấm tươi Ninh Bình, đậu hũ non & rau mầm thảo mộc.", 119000.0, 149000.0, 5.0, 840, 20, 320, "noodles", "🥘", true, true, listOf("Lẩu nấm", "Chay VietGAP"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_ln2", "Lẩu Thái Chay Chua Cay Nấm Rơm", "Lẩu Thái chay chua cay đậm vị sả tắc, nấm rơm & chả chay yến mạch.", 99000.0, 129000.0, 4.9, 610, 18, 310, "noodles", "🥘", true, true, listOf("Lẩu Thái", "Chua cay"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🌯 11. GỎI CUỐN & BÁNH XÈO ITEMS
        add(FoodItem("f_gc1", "Gỏi Cuốn Tôm Đất Cà Mau & Bơ Sáp", "Gỏi cuốn tôm đất luộc, bơ sáp Đắk Lắk, bún tươi & rau mầm chấm mắm nêm.", 32000.0, 40000.0, 4.9, 1020, 8, 160, "salad", "🌯", true, true, listOf("Gỏi cuốn", "Tôm đất"), SizePresets.foodSizes, ToppingPresets.burgerToppings))
        add(FoodItem("f_bx1", "Bánh Xèo Yến Mạch Nhân Nấm VietGAP", "Bánh xèo vỏ yến mạch giòn rụm nhân nấm đùi gà, giá đậu & tôm đất.", 42000.0, 52000.0, 4.8, 730, 12, 280, "salad", "🌯", true, true, listOf("Bánh xèo", "Yến mạch"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🥖 12. BÁNH MÌ & PÂTÉ NẤM ITEMS
        add(FoodItem("f_bm1", "Bánh Mì Lúa Mạch Pâté Nấm & Giò Chay", "Bánh mì giòn vỏ lúa mạch kẹp Pâté nấm đùi gà hữu cơ, giò chay & dưa góp.", 25000.0, 32000.0, 4.9, 1400, 5, 220, "burger", "🥖", true, true, listOf("Bánh mì", "Pâté nấm"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🍝 13. MỲ Ý SPAGHETTI ITEMS
        add(FoodItem("f_my1", "Mỳ Ý Sốt Cà Tươi & Bò Băm Organic", "Sợi mỳ Ý Semolina dai ngon rưới sốt cà chua tươi & thịt bò Angus băm.", 59000.0, 69000.0, 4.9, 870, 12, 410, "noodles", "🍝", true, true, listOf("Mỳ Ý", "Spaghetti"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🥩 14. STEAK BÒ ANGUS ITEMS
        add(FoodItem("f_st1", "Steak Bò Angus Áp Chảo Bơ Tỏi", "Thịt bò Angus Mỹ mọng nước áp chảo bơ tỏi ăn kèm khoai tây & xà lách.", 129000.0, 159000.0, 5.0, 1120, 15, 480, "rice", "🥩", true, true, listOf("Steak bò", "Bò Angus"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🥣 15. CHÁO YẾN MẠCH ITEMS
        add(FoodItem("f_co1", "Cháo Yến Mạch Thịt Bằm Organic", "Cháo yến mạch ninh nhừ cùng thịt bằm hữu cơ & hành phi thơm nức.", 35000.0, 45000.0, 4.9, 720, 10, 210, "rice", "🥣", true, true, listOf("Cháo yến mạch", "Thịt bằm"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🦀 16. SÚP CUA ITEMS
        add(FoodItem("f_sc1", "Súp Cua & Nấm Bờ Đông Cà Mau", "Súp cua biển Cà Mau ninh cùng nấm tuyết nhĩ & trứng bắc thảo.", 39000.0, 48000.0, 5.0, 890, 8, 180, "rice", "🦀", true, true, listOf("Súp cua", "Nấm bờ đông"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🥟 17. BÁNH BAO ITEMS
        add(FoodItem("f_bb1", "Bánh Bao Nguyên Cám Nhân Thịt Bò", "Bánh bao vỏ nguyên cám hấp nóng nhân thịt bò Angus bằm & trứng cút.", 29000.0, 35000.0, 4.8, 650, 5, 230, "burger", "🥟", true, true, listOf("Bánh bao", "Nguyên cám"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🍳 18. CƠM CHIÊN ITEMS
        add(FoodItem("f_cc1", "Cơm Chiên Dương Châu Gạo Lứt Fit", "Cơm gạo lứt chiên giòn hạt với dăm bông chay, đậu hà lan & cà rốt.", 45000.0, 55000.0, 4.9, 910, 12, 390, "rice", "🍳", true, true, listOf("Cơm chiên", "Gạo lứt"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // 🍚 19. CƠM THỐ ITEMS
        add(FoodItem("f_ct1", "Cơm Thố Cháy Tỏi Gạo Lứt Bò Mỹ", "Cơm thố đất nóng hổi giòn đít thố rưới sốt tỏi & thịt bò Mỹ áp chảo.", 55000.0, 68000.0, 4.9, 1050, 12, 450, "rice", "🍚", true, true, listOf("Cơm thố", "Cháy tỏi"), SizePresets.foodSizes, ToppingPresets.burgerToppings))

        // Strict combinations for general menu pool
        val foodPrefixes = listOf("Cơm Lứt", "Phở Tươi", "Bún Healthy", "Burger Bơ", "Salad Hữu Cơ", "Pizza Yến Mạch", "Gà Rán No-Oil", "Bánh Mì Cám", "Lẩu Nấm", "Poke Bowl", "Gỏi Cuốn", "Súp Cua", "Hủ Tiếu", "Mỳ Ý")
        val drinkPrefixes = listOf("Smoothie", "Trà Sữa Hạt", "Cà Phê Cold-Brew", "Nước Ép Tươi", "Trà Trái Cây", "Nước Mát", "Sữa Hạt", "Chè Dưỡng Nhan")

        val foodIngredients = listOf("Ức Gà Áp Chảo", "Thịt Bò Wagyu", "Cá Hồi Nauy", "Tôm Đất Cà Mau", "Trứng Hấp Mật Ong", "Thịt Heo Tơ Nướng", "Bơ Sáp Đắk Lắk", "Nấm Đùi Gà")
        val drinkIngredients = listOf("Dâu Tây Đà Lạt", "Kale Mỹ", "Táo Nhập Khẩu", "Xoài Cát Chu", "Matcha Uji", "Nước Cốt Dừa", "Hạt Óc Chó", "Hạt Chia", "Hạnh Nhân", "Cần Tây Organic")

        val foodStyles = listOf("Sốt Bơ Tỏi", "Nướng Mật Ong", "Hấp Thảo Mộc", "Chiên Không Dầu", "Chua Cay Sài Gòn", "Trộn Sốt Mè Cảnh", "Đồng Giá Flash Deal", "Đế Nguyên Cám", "Bọc Lá Chuối")
        val drinkStyles = listOf("Dầm Hạt Chia", "Ủ Lạnh 18H", "Nguyên Chất Cold-Pressed", "Bổ Sung Vitamin")

        // Generate Food Items
        for (p in foodPrefixes) {
            for (ing in foodIngredients) {
                for (s in foodStyles) {
                    if (foodCount > 400) break

                    val isVeganItem = p.contains("Salad") || ing.contains("Nấm") || ing.contains("Bơ") || foodCount % 5 == 0

                    val (catId, emoji) = when {
                        p.contains("Mỳ Ý") -> "noodles" to "🍝"
                        isVeganItem && foodCount % 4 == 0 -> "vegan" to "🌱"
                        p.contains("Cơm") -> "rice" to "🍚"
                        p.contains("Phở") || p.contains("Bún") || p.contains("Lẩu") || p.contains("Hủ Tiếu") -> "noodles" to "🍜"
                        p.contains("Burger") || p.contains("Bánh Mì") -> "burger" to "🍔"
                        p.contains("Salad") || p.contains("Poke") || p.contains("Gỏi Cuốn") -> "salad" to "🥗"
                        p.contains("Pizza") -> "pizza" to "🍕"
                        p.contains("Gà") -> "chicken" to "🍗"
                        else -> "rice" to "🍛"
                    }

                    val basePrice = (22..98).random() * 1000.0
                    val origPrice = basePrice + (8..25).random() * 1000.0

                    add(
                        FoodItem(
                            id = "f$foodCount",
                            name = if (isVeganItem && foodCount % 3 == 0) "$p $ing $s Chay Veggie" else "$p $ing $s",
                            description = "Chế biến tươi sạch 100% từ $ing nguyên bản kết hợp $s thơm ngon bổ dưỡng.",
                            price = basePrice,
                            originalPrice = origPrice,
                            rating = (46..50).random() / 10.0,
                            reviewCount = (40..1500).random(),
                            prepTimeMinutes = (8..20).random(),
                            calories = (250..680).random(),
                            categoryId = catId,
                            emoji = emoji,
                            isPopular = foodCount % 3 == 0,
                            isFavorite = foodCount % 5 == 0,
                            tags = listOf(p, ing, "Tươi sạch", "VietGAP", if (isVeganItem) "Món Chay" else "Thơm ngon"),
                            sizes = SizePresets.foodSizes,
                            toppings = ToppingPresets.burgerToppings
                        )
                    )
                    foodCount++
                }
            }
        }

        // Generate Beverage/Drink Items
        for (p in drinkPrefixes) {
            for (ing in drinkIngredients) {
                for (s in drinkStyles) {
                    if (foodCount > 620) break

                    val (catId, emoji) = when {
                        p.contains("Cà Phê") -> "coffee" to "☕"
                        p.contains("Trà Sữa") || p.contains("Matcha") -> "milktea" to "🧋"
                        p.contains("Sữa Hạt") -> "milktea" to "🥛"
                        p.contains("Smoothie") || p.contains("Nước Ép") || p.contains("Trà Trái Cây") || p.contains("Chè") -> "drinks" to "🥤"
                        else -> "drinks" to "🍹"
                    }

                    val basePrice = (15..48).random() * 1000.0
                    val origPrice = basePrice + (5..15).random() * 1000.0

                    add(
                        FoodItem(
                            id = "f$foodCount",
                            name = "$p $ing $s",
                            description = "Pha chế 100% tươi nguyên chất từ $ing kết hợp $s giải nhiệt thanh mát.",
                            price = basePrice,
                            originalPrice = origPrice,
                            rating = (47..50).random() / 10.0,
                            reviewCount = (50..1200).random(),
                            prepTimeMinutes = (5..12).random(),
                            calories = (40..180).random(),
                            categoryId = catId,
                            emoji = emoji,
                            isPopular = foodCount % 2 == 0,
                            isFavorite = foodCount % 4 == 0,
                            tags = listOf(p, ing, "Tươi mát", "Cold-Pressed", if (basePrice <= 15000) "Deal 9K" else "Thanh nhiệt"),
                            sizes = SizePresets.foodSizes,
                            toppings = ToppingPresets.burgerToppings
                        )
                    )
                    foodCount++
                }
            }
        }
    }

    val initialOrders = listOf<Order>()
}

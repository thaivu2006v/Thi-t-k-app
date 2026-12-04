package com.example.greenfood.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenfood.data.model.FoodCategory
import com.example.greenfood.ui.components.RestaurantCard
import com.example.greenfood.data.model.FoodItem
import com.example.greenfood.data.model.Order
import com.example.greenfood.data.model.PromoBanner
import com.example.greenfood.data.model.RestaurantAd
import com.example.greenfood.ui.components.FoodCard
import com.example.greenfood.ui.theme.GreenContainer
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent
import com.example.greenfood.ui.theme.RedAccent
import kotlinx.coroutines.delay
import java.text.DecimalFormat

@Composable
fun HomeScreen(
    categories: List<FoodCategory>,
    selectedCategoryId: String,
    promoBanners: List<PromoBanner>,
    restaurantAds: List<RestaurantAd>,
    foodItems: List<FoodItem>,
    orders: List<Order>,
    favoriteIds: Set<String>,
    favoriteRestaurantIds: Set<String> = emptySet(),
    selectedStoreType: String = "ALL_STORES",
    selectedItemType: String = "ALL_ITEMS",
    selectedMinRating: Double = 0.0,
    selectedSort: String = "POPULAR",
    selectedPriceRange: String = "ALL",
    deliveryAddress: String,
    onCategorySelect: (String) -> Unit,
    onFoodClick: (FoodItem) -> Unit,
    onFavoriteToggle: (String) -> Unit,
    onRestaurantFavoriteToggle: (String) -> Unit = {},
    onQuickAdd: (FoodItem) -> Unit,
    onSearchClick: () -> Unit,
    onNotificationClick: () -> Unit = {},
    onOpenFilterClick: () -> Unit = {},
    onApplyPromo: (String) -> Unit = {},
    onDealCategoryClick: (dealTag: String, dealTitle: String, voucherCode: String?) -> Unit = { _, _, _ -> },
    onRestaurantClick: (RestaurantAd) -> Unit = {}
) {
    // Extract unique previously ordered food items
    val previouslyOrderedFoods = remember(orders) {
        orders.flatMap { it.items }.map { it.foodItem }.distinctBy { it.id }
    }

    val filteredRestaurants = remember(
        selectedCategoryId,
        restaurantAds,
        selectedStoreType,
        selectedItemType,
        selectedMinRating,
        selectedSort,
        selectedPriceRange
    ) {
        var list = restaurantAds.filter { rest ->
            val restName = rest.name.lowercase()

            // 1. Home Screen Category Chip Filter
            val matchesCategory = when (selectedCategoryId) {
                "all" -> true
                "pho" -> restName.contains("phở") && !restName.contains("bún")
                "bun" -> restName.contains("bún") && !restName.contains("phở")
                "rice" -> restName.contains("cơm") || rest.emoji == "🍚" || rest.emoji == "🍛"
                "burger" -> restName.contains("burger") || restName.contains("bánh mì") || rest.emoji == "🍔" || rest.emoji == "🥖"
                "salad" -> restName.contains("salad") || restName.contains("poke") || rest.emoji == "🥗"
                "pizza" -> restName.contains("pizza") || rest.emoji == "🍕"
                "chicken" -> restName.contains("gà") || rest.emoji == "🍗"
                "vegan" -> restName.contains("chay") || restName.contains("vegan") || rest.emoji == "🌱"
                "milktea" -> restName.contains("trà sữa") || restName.contains("trà trái cây") || rest.emoji == "🧋"
                "coffee" -> restName.contains("coffee") || restName.contains("cà phê") || restName.contains("brew") || rest.emoji == "☕"
                "drinks" -> restName.contains("juice") || restName.contains("smoothie") || restName.contains("nước ép") || restName.contains("detox") || rest.emoji == "🥤" || rest.emoji == "🍓"
                "water" -> restName.contains("nước suối") || restName.contains("khoáng") || rest.emoji == "💧"
                else -> true
            }

            // 2. Filter Sheet Store Type Filter (Lọc theo Loại Hình Quán)
            val matchesStoreType = when (selectedStoreType) {
                "RICE_STORE" -> restName.contains("cơm") || rest.emoji == "🍚" || rest.emoji == "🍛"
                "NOODLE_STORE" -> restName.contains("phở") || restName.contains("bún") || restName.contains("mỳ") || restName.contains("hủ tiếu") || rest.emoji == "🍜" || rest.emoji == "🍲"
                "BURGER_STORE" -> restName.contains("burger") || restName.contains("bánh mì") || rest.emoji == "🍔" || rest.emoji == "🥖"
                "SALAD_STORE" -> restName.contains("salad") || restName.contains("poke") || rest.emoji == "🥗"
                "PIZZA_STORE" -> restName.contains("pizza") || rest.emoji == "🍕"
                "DRINK_STORE" -> restName.contains("trà sữa") || restName.contains("cà phê") || restName.contains("coffee") || restName.contains("nước ép") || restName.contains("smoothie") || rest.emoji == "🧋" || rest.emoji == "☕" || rest.emoji == "🥤" || rest.emoji == "🍓"
                else -> true
            }

            // 3. Filter Sheet Min Rating Filter
            val matchesRating = if (selectedMinRating > 0.0) {
                rest.rating >= selectedMinRating
            } else true

            matchesCategory && matchesStoreType && matchesRating
        }

        // 4. Apply Sorting Order
        list = when (selectedSort) {
            "RATING_HIGH" -> list.sortedByDescending { it.rating }
            "PRICE_LOW" -> list.sortedBy { it.rating }
            "PRICE_HIGH" -> list.sortedByDescending { it.rating }
            else -> list
        }

        list
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        // 1. Header Location & App Title Bar
        item(span = { GridItemSpan(2) }) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "🌱 GreenFood",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp,
                            color = GreenPrimary
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = GreenPrimary,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = deliveryAddress,
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                IconButton(
                    onClick = onNotificationClick,
                    modifier = Modifier
                        .background(GreenContainer, CircleShape)
                        .size(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Thông báo",
                        tint = GreenPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        // 2. Search Bar Trigger
        item(span = { GridItemSpan(2) }) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSearchClick() },
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Tìm kiếm",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Tìm Burger, Salad, Nước ép...",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 14.sp
                    )
                }
            }
        }

        // 3. Top Flash Deals Bar (9K • 15K • Bữa trưa 39K)
        item(span = { GridItemSpan(2) }) {
            Column(modifier = Modifier.padding(vertical = 2.dp)) {
                Text(
                    text = "⚡ DEALS SẬP SÀN (Áp dụng đơn từ 39K)",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 15.sp,
                    color = RedAccent
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 2.dp)
                ) {
                    val dealChips = listOf(
                        Triple("⚡ Deal 9K", "Deal 9K", "DEAL9K"),
                        Triple("🔥 Deal 15K", "Deal 15K", "DEAL15K"),
                        Triple("🍱 Bữa Trưa 39K", "Bữa trưa", "TRUA39K"),
                        Triple("🛵 Đơn từ 39K", "Đơn từ 39k", "DON39K")
                    )

                    items(dealChips) { (label, tag, code) ->
                        Surface(
                            modifier = Modifier.clickable {
                                onDealCategoryClick(tag, label, code)
                            },
                            shape = RoundedCornerShape(10.dp),
                            color = OrangeAccent.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = label,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = OrangeAccent,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                textAlign = TextAlign.Center,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }

        // 4. Promo Banners List
        item(span = { GridItemSpan(2) }) {
            Column {
                Text(
                    text = "Ưu đãi đặc biệt 🔥",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    items(promoBanners) { banner ->
                        Card(
                            modifier = Modifier
                                .width(310.dp)
                                .height(115.dp)
                                .clickable {
                                    val tag = when (banner.code) {
                                        "DEAL9K" -> "Deal 9K"
                                        "TRUA39K" -> "Bữa trưa"
                                        "DON39K" -> "Đơn từ 39k"
                                        else -> "all"
                                    }
                                    onDealCategoryClick(tag, banner.title, banner.code)
                                },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color(banner.backgroundColorHex)
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Surface(
                                        color = Color.White.copy(alpha = 0.25f),
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text(
                                            text = "MÃ: ${banner.code}",
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 9.sp,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = banner.title,
                                        color = Color.White,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 14.sp,
                                        lineHeight = 18.sp,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = banner.description,
                                        color = Color.White.copy(alpha = 0.88f),
                                        fontSize = 11.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Text(
                                    text = banner.emoji,
                                    fontSize = 36.sp,
                                    modifier = Modifier.padding(start = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // 5. SECTION 1: Auto-scrolling Restaurant Ads (Quảng cáo các quán tự chuyển)
        item(span = { GridItemSpan(2) }) {
            AutoScrollingRestaurantAds(
                restaurantAds = restaurantAds,
                onAdClick = onRestaurantClick
            )
        }

        // 6. SECTION 2: Previously Ordered Foods (Món bạn đã từng đặt)
        if (previouslyOrderedFoods.isNotEmpty()) {
            item(span = { GridItemSpan(2) }) {
                RecentlyOrderedSection(
                    orderedFoods = previouslyOrderedFoods,
                    onFoodClick = onFoodClick,
                    onQuickAdd = onQuickAdd
                )
            }
        }

        // 8. Interactive Filter Trigger Card & Recommended Foods Header
        item(span = { GridItemSpan(2) }) {
            Column(modifier = Modifier.padding(top = 8.dp)) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenFilterClick() },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "🔍 ", fontSize = 16.sp)
                            Text(
                                text = "Bộ Lọc Nâng Cao (Giá, Rating)",
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = GreenPrimary
                            )
                        }

                        Surface(
                            color = GreenPrimary,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "Lọc quán >",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "✨ Danh Sách Các Quán Ăn",
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp
                )
            }
        }

        // 9. Restaurant Grid (Bấm vào Quán để vào Menu chọn món!)
        items(filteredRestaurants) { restaurant ->
            RestaurantCard(
                restaurant = restaurant,
                isFavorite = favoriteRestaurantIds.contains(restaurant.id),
                onRestaurantClick = onRestaurantClick,
                onFavoriteToggle = onRestaurantFavoriteToggle
            )
        }
    }
}

@Composable
fun AutoScrollingRestaurantAds(
    restaurantAds: List<RestaurantAd>,
    onAdClick: (RestaurantAd) -> Unit
) {
    val listState = rememberLazyListState()

    // Auto-scroll loop every 3.5 seconds
    LaunchedEffect(restaurantAds) {
        if (restaurantAds.isEmpty()) return@LaunchedEffect
        while (true) {
            delay(3500)
            val nextIndex = (listState.firstVisibleItemIndex + 1) % restaurantAds.size
            listState.animateScrollToItem(nextIndex)
        }
    }

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Quán ngon đề xuất (Tự chuyển) 🏪",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Surface(
                color = RedAccent.copy(alpha = 0.12f),
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(
                    text = "⚡ Tự chuyển",
                    fontSize = 10.sp,
                    color = RedAccent,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        LazyRow(
            state = listState,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 4.dp)
        ) {
            items(restaurantAds) { ad ->
                Card(
                    modifier = Modifier
                        .width(280.dp)
                        .clickable { onAdClick(ad) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(ad.backgroundColorHex)
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = Color.White.copy(alpha = 0.25f),
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = ad.promoBadge,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }

                            Text(
                                text = ad.emoji,
                                fontSize = 32.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = ad.name,
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 16.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )

                        Text(
                            text = ad.tagline,
                            color = Color.White.copy(alpha = 0.85f),
                            fontSize = 12.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "⭐ ${ad.rating}",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                            Text(
                                text = "•  🛵 ${ad.deliveryTime}",
                                color = Color.White.copy(alpha = 0.9f),
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RecentlyOrderedSection(
    orderedFoods: List<FoodItem>,
    onFoodClick: (FoodItem) -> Unit,
    onQuickAdd: (FoodItem) -> Unit
) {
    val formatter = DecimalFormat("#,###đ")

    Column {
        Text(
            text = "Món bạn đã từng đặt 🔄",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.padding(vertical = 4.dp)
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 4.dp)
        ) {
            items(orderedFoods) { food ->
                Card(
                    modifier = Modifier
                        .width(150.dp)
                        .clickable { onFoodClick(food) },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(70.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = food.emoji, fontSize = 36.sp)
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = food.name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )

                        Text(
                            text = formatter.format(food.price),
                            fontSize = 11.sp,
                            color = GreenPrimary,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Button(
                            onClick = { onQuickAdd(food) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(32.dp),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(0.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                        ) {
                            Text(text = "🔄 Đặt lại", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

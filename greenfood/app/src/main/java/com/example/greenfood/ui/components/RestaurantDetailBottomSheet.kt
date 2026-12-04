package com.example.greenfood.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenfood.data.model.FoodItem
import com.example.greenfood.data.model.RestaurantAd
import com.example.greenfood.ui.theme.GreenContainer
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent
import java.text.DecimalFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RestaurantDetailBottomSheet(
    restaurant: RestaurantAd,
    menuItems: List<FoodItem>,
    onFoodClick: (FoodItem) -> Unit,
    onQuickAdd: (FoodItem) -> Unit,
    onViewCartClick: () -> Unit,
    onDismiss: () -> Unit
) {
    val formatter = DecimalFormat("#,###đ")
    var addedNotice by remember { mutableStateOf<String?>(null) }
    var selectedFilterTab by remember { mutableStateOf("Tất cả") }

    val filterTabs = listOf("Tất cả", "Bán chạy 🔥", "Món chính 🍱", "Đồ uống 🥤")

    val filteredMenu = remember(selectedFilterTab, menuItems) {
        when (selectedFilterTab) {
            "Bán chạy 🔥" -> menuItems.filter { it.isPopular }
            "Món chính 🍱" -> menuItems.filter { it.categoryId == "rice" || it.categoryId == "noodles" || it.categoryId == "burger" || it.categoryId == "salad" || it.categoryId == "pizza" || it.categoryId == "chicken" || it.categoryId == "combo" }
            "Đồ uống 🥤" -> menuItems.filter { it.categoryId == "drinks" || it.categoryId == "water" || it.categoryId == "milktea" || it.categoryId == "coffee" }
            else -> menuItems
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            // Header Row: Restaurant Info
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(GreenContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = restaurant.emoji, fontSize = 32.sp)
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = restaurant.name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1
                        )
                        Text(
                            text = restaurant.tagline,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = OrangeAccent, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(text = "${restaurant.rating}", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = OrangeAccent)
                            Text(text = " • 🛵 ${restaurant.deliveryTime}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }

                IconButton(onClick = onDismiss) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Đóng")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Promo Badge Banner
            Surface(
                color = OrangeAccent.copy(alpha = 0.15f),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.LocalOffer, contentDescription = null, tint = OrangeAccent, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = restaurant.promoBadge.ifBlank { "🔥 Ưu đãi giảm 30k cho đơn từ 70k" },
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = OrangeAccent
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Store Rating & Review Card
            var isRatingFormOpen by remember { mutableStateOf(false) }
            var userRatingStar by remember { mutableIntStateOf(5) }
            var userRatingComment by remember { mutableStateOf("") }
            var userRatingSubmittedNotice by remember { mutableStateOf<String?>(null) }

            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isRatingFormOpen = !isRatingFormOpen }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = OrangeAccent, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${restaurant.rating} (420+ đánh giá)",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = OrangeAccent
                        )
                    }

                    Text(
                        text = if (isRatingFormOpen) "Đóng đánh giá ▲" else "⭐ Đánh giá quán >",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary
                    )
                }
            }

            // Interactive Rating Form
            if (isRatingFormOpen) {
                Spacer(modifier = Modifier.height(6.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = GreenContainer.copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(text = "Đánh giá chất lượng món ăn & thái độ quán:", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(6.dp))

                        // Star selector row
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            (1..5).forEach { star ->
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null,
                                    tint = if (star <= userRatingStar) OrangeAccent else Color.Gray,
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clickable { userRatingStar = star }
                                )
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = "$userRatingStar/5 Sao", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = OrangeAccent)
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = userRatingComment,
                            onValueChange = { userRatingComment = it },
                            placeholder = { Text("Viết cảm nhận của bạn về món ăn...") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            maxLines = 2
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {
                                userRatingSubmittedNotice = "🎉 Cảm ơn bạn đã gửi đánh giá $userRatingStar sao cho ${restaurant.name}!"
                                isRatingFormOpen = false
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                            contentPadding = PaddingValues(vertical = 4.dp)
                        ) {
                            Text("⭐ Gửi Đánh Giá Quán", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            userRatingSubmittedNotice?.let { notice ->
                Spacer(modifier = Modifier.height(6.dp))
                Text(text = notice, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = GreenPrimary)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Filter Tabs Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filterTabs.forEach { tabLabel ->
                    val isSelected = selectedFilterTab == tabLabel
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedFilterTab = tabLabel },
                        label = { Text(tabLabel, fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = GreenPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Inline Cart Addition Notice
            addedNotice?.let { notice ->
                Surface(
                    color = GreenContainer,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = notice,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = GreenPrimary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            Text(
                text = "Thực đơn tiệm (${filteredMenu.size} món)",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Food Items List for this restaurant
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 360.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredMenu) { food ->
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onFoodClick(food) }
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(52.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(MaterialTheme.colorScheme.primaryContainer),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = food.emoji, fontSize = 28.sp)
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column {
                                    Text(
                                        text = food.name,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp
                                    )
                                    Text(
                                        text = food.description,
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = formatter.format(food.price),
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                            color = GreenPrimary
                                        )
                                        food.originalPrice?.let { orig ->
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = formatter.format(orig),
                                                fontSize = 11.sp,
                                                color = Color.Gray,
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough
                                                )
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            // Quick Add Button
                            Surface(
                                color = GreenPrimary,
                                shape = CircleShape,
                                modifier = Modifier
                                    .size(38.dp)
                                    .clickable {
                                        onQuickAdd(food)
                                        addedNotice = "🌱 Đã thêm 1x ${food.name} vào giỏ hàng!"
                                    }
                            ) {
                                Box(
                                    modifier = Modifier.fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "Thêm món",
                                        tint = Color.White,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    onDismiss()
                    onViewCartClick()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
            ) {
                Text("🛒 Xem Giỏ Hàng & Thanh Toán", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
        }
    }
}

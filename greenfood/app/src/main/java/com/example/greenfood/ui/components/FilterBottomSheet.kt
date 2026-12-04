package com.example.greenfood.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenfood.ui.theme.GreenPrimary
import com.example.greenfood.ui.theme.OrangeAccent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterBottomSheet(
    selectedSort: String,
    selectedPriceRange: String,
    selectedMinRating: Double,
    selectedStoreType: String = "ALL_STORES",
    selectedItemType: String = "ALL_ITEMS",
    onApplyFilter: (sort: String, priceRange: String, minRating: Double, storeType: String, itemType: String) -> Unit,
    onResetFilter: () -> Unit,
    onDismiss: () -> Unit
) {
    var tempSort by remember { mutableStateOf(selectedSort) }
    var tempPriceRange by remember { mutableStateOf(selectedPriceRange) }
    var tempMinRating by remember { mutableDoubleStateOf(selectedMinRating) }
    var tempStoreType by remember { mutableStateOf(selectedStoreType) }
    var tempItemType by remember { mutableStateOf(selectedItemType) }

    val sortOptions = listOf(
        "POPULAR" to "🔥 Phổ biến nhất",
        "RATING_HIGH" to "⭐ Đánh giá cao nhất",
        "PRICE_LOW" to "💲 Giá: Thấp đến Cao",
        "PRICE_HIGH" to "💲 Giá: Cao đến Thấp"
    )

    val storeTypes = listOf(
        "ALL_STORES" to "🏪 Tất cả tiệm",
        "RICE_STORE" to "🍚 Quán Cơm Clean",
        "NOODLE_STORE" to "🍜 Quán Phở & Bún",
        "BURGER_STORE" to "🍔 Quán Burger",
        "SALAD_STORE" to "🥗 Quán Salad",
        "PIZZA_STORE" to "🍕 Tiệm Pizza",
        "DRINK_STORE" to "🧋 Trà Sữa & Cà Phê"
    )

    val priceRanges = listOf(
        "ALL" to "Tất cả giá",
        "UNDER_30K" to "Dưới 30K",
        "30K_70K" to "30K - 70K",
        "OVER_70K" to "Trên 70K"
    )

    val ratingOptions = listOf(
        0.0 to "Tất cả rating",
        4.0 to "⭐ 4.0+",
        4.5 to "⭐ 4.5+",
        4.8 to "⭐ 4.8+"
    )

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
                    Icon(imageVector = Icons.Default.FilterList, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Bộ Lọc Nâng Cao Đồ Ăn & Quán",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = GreenPrimary
                    )
                }

                IconButton(onClick = onDismiss) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Đóng")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(12.dp))

            // 1. Loại Hình Quán / Tiệm
            Text("🏪 Lọc theo Loại Hình Quán / Tiệm:", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = GreenPrimary)
            Spacer(modifier = Modifier.height(6.dp))

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                storeTypes.chunked(2).forEach { row ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        row.forEach { (key, label) ->
                            val isSelected = tempStoreType == key
                            FilterChip(
                                selected = isSelected,
                                onClick = { tempStoreType = key },
                                label = { Text(label, fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = GreenPrimary,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 3. Sắp xếp theo
            Text("📊 Sắp xếp theo:", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = GreenPrimary)
            Spacer(modifier = Modifier.height(6.dp))

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                sortOptions.chunked(2).forEach { row ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        row.forEach { (key, label) ->
                            val isSelected = tempSort == key
                            FilterChip(
                                selected = isSelected,
                                onClick = { tempSort = key },
                                label = { Text(label, fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = GreenPrimary,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 4. Khoảng Giá
            Text("💵 Khoảng giá món ăn:", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = GreenPrimary)
            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                priceRanges.forEach { (key, label) ->
                    val isSelected = tempPriceRange == key
                    FilterChip(
                        selected = isSelected,
                        onClick = { tempPriceRange = key },
                        label = { Text(label, fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = GreenPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 5. Đánh Giá Rating Min
            Text("⭐ Điểm đánh giá tối thiểu:", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = GreenPrimary)
            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                ratingOptions.forEach { (rating, label) ->
                    val isSelected = tempMinRating == rating
                    FilterChip(
                        selected = isSelected,
                        onClick = { tempMinRating = rating },
                        label = { Text(label, fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = OrangeAccent,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        tempSort = "POPULAR"
                        tempPriceRange = "ALL"
                        tempMinRating = 0.0
                        tempStoreType = "ALL_STORES"
                        tempItemType = "ALL_ITEMS"
                        onResetFilter()
                    },
                    modifier = Modifier.weight(1f).height(48.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("↺ Đặt lại", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = {
                        onApplyFilter(tempSort, tempPriceRange, tempMinRating, tempStoreType, tempItemType)
                        onDismiss()
                    },
                    modifier = Modifier.weight(1.5f).height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                ) {
                    Text("🚀 Áp Dụng Bộ Lọc", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

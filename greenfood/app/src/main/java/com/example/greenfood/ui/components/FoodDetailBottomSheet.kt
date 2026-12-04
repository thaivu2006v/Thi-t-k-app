package com.example.greenfood.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenfood.data.model.FoodItem
import com.example.greenfood.data.model.FoodSize
import com.example.greenfood.data.model.FoodTopping
import com.example.greenfood.data.model.SizePresets
import com.example.greenfood.ui.theme.GreenPrimary
import java.text.DecimalFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodDetailBottomSheet(
    foodItem: FoodItem,
    initialQuantity: Int = 1,
    initialSize: FoodSize? = null,
    initialToppings: List<FoodTopping> = emptyList(),
    initialNote: String = "",
    isEditMode: Boolean = false,
    onDismiss: () -> Unit,
    onAddToCart: (quantity: Int, size: FoodSize, toppings: List<FoodTopping>, note: String) -> Unit
) {
    val formatter = DecimalFormat("#,###đ")

    val isPlainWater = foodItem.categoryId == "water" ||
            foodItem.tags.contains("Nước lọc") ||
            foodItem.name.contains("Nước Suối", ignoreCase = true) ||
            foodItem.name.contains("Nước Khoáng", ignoreCase = true) ||
            foodItem.name.contains("Nước Lọc", ignoreCase = true) ||
            foodItem.name.contains("Aquafina", ignoreCase = true) ||
            foodItem.name.contains("Dasani", ignoreCase = true) ||
            foodItem.name.contains("GreenWater", ignoreCase = true)

    val isBeverage = isPlainWater ||
            foodItem.categoryId == "drinks" ||
            foodItem.categoryId == "milktea" ||
            foodItem.categoryId == "coffee" ||
            foodItem.name.contains("Trà", ignoreCase = true) ||
            foodItem.name.contains("Smoothie", ignoreCase = true) ||
            foodItem.name.contains("Coffee", ignoreCase = true) ||
            foodItem.name.contains("Cà Phê", ignoreCase = true)

    val effectiveSizes = remember(foodItem) {
        if (foodItem.sizes.size >= 3) {
            foodItem.sizes
        } else if (isPlainWater) {
            SizePresets.waterSizes
        } else if (isBeverage) {
            SizePresets.drinkSizes
        } else {
            SizePresets.foodSizes
        }
    }

    var quantity by remember { mutableIntStateOf(initialQuantity) }
    var selectedSize by remember { mutableStateOf(initialSize ?: effectiveSizes.first()) }
    var selectedToppings by remember { mutableStateOf(initialToppings.toSet()) }
    var noteText by rememberSaveable(stateSaver = TextFieldValue.Saver) {
        mutableStateOf(TextFieldValue(initialNote, TextRange(initialNote.length)))
    }

    val currentUnitPrice = foodItem.price + selectedSize.extraPrice + selectedToppings.sumOf { it.extraPrice }
    val totalPrice = currentUnitPrice * quantity

    val availableToppings = if (isPlainWater) {
        emptyList()
    } else if (isBeverage) {
        foodItem.toppings.filterNot { topping ->
            topping.name.contains("rau", ignoreCase = true) ||
            topping.name.contains("hành", ignoreCase = true) ||
            topping.name.contains("thịt", ignoreCase = true) ||
            topping.name.contains("bò", ignoreCase = true) ||
            topping.name.contains("ốp la", ignoreCase = true) ||
            topping.name.contains("trứng", ignoreCase = true) ||
            topping.name.contains("dưa leo", ignoreCase = true) ||
            topping.name.contains("sốt bơ", ignoreCase = true) ||
            topping.name.contains("ức gà", ignoreCase = true)
        }
    } else {
        foodItem.toppings
    }

    val isDrinkOrTea = isBeverage && !isPlainWater && availableToppings.isNotEmpty()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Header Image Box & Close button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = foodItem.emoji,
                    fontSize = 90.sp
                )

                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Đóng",
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Food Name & Rating
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = foodItem.name,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .background(Color(0xFFFFF8E1), RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFB300),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${foodItem.rating}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Info Chips (Time, Calories)
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Timer,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "${foodItem.prepTimeMinutes} phút chế biến", fontSize = 12.sp)
                    }
                }

                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "🔥 ${foodItem.calories} kcal",
                        fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Description
            Text(
                text = foodItem.description,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(12.dp))

            // Size Selector Section
            Text(
                text = "Chọn kích cỡ",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                effectiveSizes.forEach { size ->
                    val isSelected = selectedSize.name == size.name
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedSize = size },
                        label = {
                            Text(
                                text = if (size.extraPrice > 0)
                                    "${size.name} (+${formatter.format(size.extraPrice)})"
                                else size.name,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 13.sp
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = GreenPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(12.dp))

            // Ice Options for Drinks/Teas (Ví dụ: Đá riêng, Không đá, Đá chung)
            if (isDrinkOrTea && availableToppings.isNotEmpty()) {
                Text(
                    text = "Tùy chọn Đá cho đồ uống",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))

                var selectedIceOption by remember { mutableStateOf("🧊 Đá chung") }
                val iceOptions = listOf("🧊 Đá riêng", "🚫 Không đá", "🧊 Đá chung")

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    iceOptions.forEach { option ->
                        val isSelected = selectedIceOption == option
                        FilterChip(
                            selected = isSelected,
                            onClick = {
                                selectedIceOption = option
                                val currentNote = noteText.text.trim()
                                val updatedNote = if (currentNote.isBlank()) option
                                else if (!currentNote.contains("Đá") && !currentNote.contains("đá")) "$currentNote, $option"
                                else currentNote
                                noteText = TextFieldValue(updatedNote, TextRange(updatedNote.length))
                            },
                            label = { Text(option, fontSize = 12.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = GreenPrimary,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Toppings Section (Không giới hạn số lượng chọn, tick chọn + hiển thị giá)
            if (availableToppings.isNotEmpty()) {
                Text(
                    text = "Thêm topping tùy chọn (Tick chọn không giới hạn)",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                availableToppings.forEach { topping ->
                    val isChecked = selectedToppings.contains(topping)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                selectedToppings = if (isChecked) {
                                    selectedToppings - topping
                                } else {
                                    selectedToppings + topping
                                }
                            }
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = isChecked,
                                onCheckedChange = { checked ->
                                    selectedToppings = if (checked) {
                                        selectedToppings + topping
                                    } else {
                                        selectedToppings - topping
                                    }
                                },
                                colors = CheckboxDefaults.colors(checkedColor = GreenPrimary)
                            )
                            Text(text = topping.name, fontSize = 14.sp)
                        }
                        Text(
                            text = "+${formatter.format(topping.extraPrice)}",
                            fontSize = 13.sp,
                            color = GreenPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            } else {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "💧 Sản phẩm đóng chai nguyên bản (Không có topping bổ sung)",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(10.dp)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Note TextField at the bottom (Ghi chú phía dưới cùng)
            val quickNotes = when {
                isPlainWater -> listOf("🧊 Thêm đá", "🚫 Không đá", "🧊 Đá riêng")
                isBeverage -> listOf("🧊 Thêm đá", "🚫 Không đá", "🧊 Đá riêng", "🍯 Ít ngọt", "🚫 Không đường")
                foodItem.categoryId == "salad" -> listOf("🚫 Không hành tây", "🥣 Sốt để riêng", "🥑 Không bơ", "🥜 Không hạt điều")
                else -> listOf("🚫 Không hành", "🥬 Không rau", "🌶️ Không cay", "🥣 Sốt để riêng", "🧀 Ít phô mai")
            }

            val notePlaceholder = when {
                isPlainWater -> "Ghi chú cho nước (vd: Thêm đá, không đá, đá riêng...)"
                isBeverage -> "Ghi chú cho đồ uống (vd: Thêm đá, không đá, đá riêng...)"
                foodItem.categoryId == "salad" -> "Ghi chú cho bếp (vd: Sốt để riêng, không hành tây...)"
                else -> "Ghi chú cho bếp (vd: Không hành, không rau, ít cay...)"
            }

            Text(
                text = "Ghi chú cho món ăn",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = noteText,
                onValueChange = { noteText = it },
                placeholder = { Text(notePlaceholder) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Quick Note Suggestion Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                quickNotes.take(3).forEach { note ->
                    SuggestionChip(
                        onClick = {
                            val current = noteText.text.trim()
                            val updated = if (current.isBlank()) note else "$current, $note"
                            noteText = TextFieldValue(updated, TextRange(updated.length))
                        },
                        label = { Text(note, fontSize = 11.sp) },
                        shape = RoundedCornerShape(8.dp)
                    )
                }
            }
            if (quickNotes.size > 3) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    quickNotes.drop(3).forEach { note ->
                        SuggestionChip(
                            onClick = {
                                val current = noteText.text.trim()
                                val updated = if (current.isBlank()) note else "$current, $note"
                                noteText = TextFieldValue(updated, TextRange(updated.length))
                            },
                            label = { Text(note, fontSize = 11.sp) },
                            shape = RoundedCornerShape(8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Bottom Quantity & Add to Cart Action Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Quantity Counter
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(12.dp))
                        .padding(4.dp)
                ) {
                    IconButton(
                        onClick = { if (quantity > 1) quantity-- },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Remove, contentDescription = "Giảm số lượng")
                    }
                    Text(
                        text = "$quantity",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )
                    IconButton(
                        onClick = { quantity++ },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "Tăng số lượng")
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Add / Update Cart Button
                Button(
                    onClick = {
                        onAddToCart(quantity, selectedSize, selectedToppings.toList(), noteText.text)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                ) {
                    Text(
                        text = if (isEditMode) "Cập Nhật Món • ${formatter.format(totalPrice)}" else "Thêm • ${formatter.format(totalPrice)}",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

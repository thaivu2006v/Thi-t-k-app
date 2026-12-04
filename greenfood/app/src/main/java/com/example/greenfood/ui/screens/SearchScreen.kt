package com.example.greenfood.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greenfood.data.model.FoodCategory
import com.example.greenfood.data.model.FoodItem
import com.example.greenfood.ui.components.FoodCard
import com.example.greenfood.ui.theme.GreenPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    categories: List<FoodCategory>,
    selectedCategoryId: String,
    onCategorySelect: (String) -> Unit,
    filteredFoods: List<FoodItem>,
    favoriteIds: Set<String>,
    onFoodClick: (FoodItem) -> Unit,
    onFavoriteToggle: (String) -> Unit,
    onQuickAdd: (FoodItem) -> Unit
) {
    val suggestedTags = listOf("Bán chạy", "Healthy", "Giảm cân", "Chiên không dầu", "Detox", "Superfood")

    // Use rememberSaveable with TextFieldValue.Saver as the single source of truth for the input
    var textFieldValue by rememberSaveable(stateSaver = TextFieldValue.Saver) {
        mutableStateOf(TextFieldValue(searchQuery, TextRange(searchQuery.length)))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 8.dp)
    ) {
        // Search TextField: Direct synchronous state update without side-effect LaunchedEffects
        OutlinedTextField(
            value = textFieldValue,
            onValueChange = { newValue ->
                textFieldValue = newValue
                onSearchQueryChange(newValue.text)
            },
            placeholder = { Text("Tìm món ăn, calories, nguyên liệu...") },
            leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = null, tint = GreenPrimary) },
            trailingIcon = {
                if (textFieldValue.text.isNotEmpty()) {
                    IconButton(onClick = {
                        textFieldValue = TextFieldValue("")
                        onSearchQueryChange("")
                    }) {
                        Icon(imageVector = Icons.Default.Clear, contentDescription = "Xóa")
                    }
                }
            },
            keyboardOptions = KeyboardOptions(
                autoCorrectEnabled = false
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = GreenPrimary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Categories & Suggested Tags horizontal scroll
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { category ->
                val isSelected = selectedCategoryId == category.id
                FilterChip(
                    selected = isSelected,
                    onClick = { onCategorySelect(category.id) },
                    label = { Text("${category.emoji} ${category.name}") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = GreenPrimary,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Quick Tag Suggestions
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(suggestedTags) { tag ->
                SuggestionChip(
                    onClick = {
                        textFieldValue = TextFieldValue(tag, TextRange(tag.length))
                        onSearchQueryChange(tag)
                    },
                    label = { Text("#$tag", fontSize = 12.sp) },
                    shape = RoundedCornerShape(8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Results Count Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Kết quả (${filteredFoods.size})",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
            if (textFieldValue.text.isNotEmpty() || selectedCategoryId != "all") {
                Text(
                    text = "Xóa lọc",
                    fontSize = 13.sp,
                    color = GreenPrimary,
                    modifier = Modifier.clickable {
                        textFieldValue = TextFieldValue("")
                        onSearchQueryChange("")
                        onCategorySelect("all")
                    }
                )
            }
        }

        if (filteredFoods.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "🔍", fontSize = 64.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Không tìm thấy món ăn phù hợp",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Hãy thử tìm bằng từ khóa khác hoặc bỏ bộ lọc",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredFoods) { food ->
                    FoodCard(
                        foodItem = food,
                        isFavorite = favoriteIds.contains(food.id),
                        onFoodClick = { onFoodClick(food) },
                        onFavoriteToggle = { onFavoriteToggle(food.id) },
                        onQuickAdd = { onQuickAdd(food) }
                    )
                }
            }
        }
    }
}

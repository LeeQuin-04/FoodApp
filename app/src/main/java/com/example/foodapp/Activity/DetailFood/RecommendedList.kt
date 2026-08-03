package com.example.foodapp.Activity.DetailFood

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items // Import đúng items cho LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.foodapp.Domain.FoodModel
import com.example.foodapp.ViewModel.MainViewModel

@Composable
fun RecommendedList(
    viewModel: MainViewModel = viewModel() // 1. Inject ViewModel chuẩn Compose
) {
    // 2. Lắng nghe StateFlow từ ViewModel
    val foods by viewModel.bestFoods.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // 3. Tải dữ liệu khi Composable được đưa vào Composition
    LaunchedEffect(Unit) {
        viewModel.fetchBestFoods()
    }

    // 4. Logic Loading dựa trên dữ liệu thực tế
    if (foods.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp), // Tăng nhẹ chiều cao để không bị che indicator
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(modifier = Modifier.size(30.dp))
        }
    } else {
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp), // Khoảng cách hợp lý hơn
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // 5. Sử dụng hàm items chuyên dụng cho List
            items(foods) { food ->
                AsyncImage(
                    model = food.ImagePath,
                    contentDescription = "Recommended Food",
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(12.dp)) // Bo góc mượt hơn
                        .clickable {
                            val intent = Intent(context, DetailEachFoodActivity::class.java).apply {
                                putExtra("object", food)
                            }
                            context.startActivity(intent)
                        },
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}
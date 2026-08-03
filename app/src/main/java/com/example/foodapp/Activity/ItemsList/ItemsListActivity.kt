package com.example.foodapp.Activity.ItemsList

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.lifecycle.compose.collectAsStateWithLifecycle // Import này rất quan trọng
import androidx.lifecycle.viewmodel.compose.viewModel // Sửa lỗi Unresolved viewModel
import com.example.foodapp.R
import com.example.foodapp.ViewModel.MainViewModel

class ItemsListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Lấy dữ liệu từ Intent
        val id = intent.getStringExtra("id") ?: ""
        val title = intent.getStringExtra("title") ?: ""

        setContent {
            // Sử dụng hàm viewModel() chuẩn của Compose
            ItemListScreen(
                id = id,
                title = title,
                onBackClick = { finish() }
            )
        }
    }
}

@Composable
private fun ItemListScreen(
    id: String,
    title: String,
    onBackClick: () -> Unit,
    viewModel: MainViewModel = viewModel() // Khởi tạo ViewModel chuẩn Compose
) {
    LaunchedEffect(id) {
        if (id.isNotEmpty()) {
            viewModel.loadFilteredFoods(id)
        }
    }
    // Nếu bạn đã chuyển sang StateFlow trong ViewModel:
    val items by viewModel.filteredFoods.collectAsStateWithLifecycle()


    // Logic Loading: Nếu danh sách trống thì hiện loading
    val isLoading = items.isEmpty()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(R.color.lightGrey))
    ) {
        ConstraintLayout(
            modifier = Modifier
                .padding(top = 48.dp, start = 16.dp, end = 16.dp)
                .fillMaxWidth()
        ) {
            val (backBtn, cartTxt) = createRefs()

            Text(
                modifier = Modifier.constrainAs(cartTxt) {
                    centerTo(parent)
                },
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                fontSize = 25.sp,
                text = title
            )

            Image(
                painter = painterResource(R.drawable.back),
                contentDescription = null,
                modifier = Modifier
                    .clickable { onBackClick() }
                    .constrainAs(backBtn) {
                        top.linkTo(parent.top)
                        bottom.linkTo(parent.bottom)
                        start.linkTo(parent.start)
                    }
            )
        }

        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            // Hiển thị danh sách món ăn
            ItemList(items)
        }
    }
}
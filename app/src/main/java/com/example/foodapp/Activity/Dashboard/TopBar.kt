package com.example.foodapp.Activity.Dashboard

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.foodapp.R
import com.example.foodapp.ViewModel.MainViewModel


@Composable
@Preview
fun TopBar(viewModel: MainViewModel = viewModel()) {
    val context = LocalContext.current
    Row(
        modifier = Modifier
            .padding(top = 48.dp)
//            .padding(horizontal = 16.dp)
            .fillMaxWidth(),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically // Căn giữa các thành phần trong Row theo chiều dọc
    ) {
        Image(
            painter = painterResource(R.drawable.profile),
            contentDescription = null,
            modifier = Modifier
                .size(50.dp) // Bạn nên giới hạn kích thước avatar nếu cần
                .clickable {
                    Toast.makeText(context, "Avatar Clicked", Toast.LENGTH_SHORT).show()
                }
        )

        var text by rememberSaveable { mutableStateOf("") }

        TextField(
            value = text,
            onValueChange = { text = it
                viewModel.onSearchQueryChanged(it)},

            label = {
                Text(
                    text = "What would you like to eat?",
                    fontSize = 13.sp,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.DarkGray
                )
            },
            trailingIcon = {
                Image(
                    painter = painterResource(R.drawable.search),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            },
            shape = RoundedCornerShape(25.dp), // Bo góc cho cả khung hình
            colors = TextFieldDefaults.textFieldColors( // Dùng textFieldColors đồng bộ với TextField
                backgroundColor = colorResource(R.color.white),
                focusedIndicatorColor = Color.Transparent,   // Ẩn đường gạch chân khi focus
                unfocusedIndicatorColor = Color.Transparent, // Ẩn đường gạch chân khi chưa focus
                disabledIndicatorColor = Color.Transparent,
                textColor = Color.DarkGray
            ),
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 12.dp)
                .height(50.dp) // Chiều cao 50dp-55dp kết hợp placeholder sẽ tự động căn giữa
        )

        Image(
            painter = painterResource(R.drawable.bell_icon),
            contentDescription = null,
            modifier = Modifier
                .size(50.dp) // Định kích thước tương đương với avatar để cân đối
                .clickable {}
        )
    }
}
package com.example.foodapp.Activity.Dashboard

import android.content.Intent
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.BottomAppBar
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.foodapp.Activity.Cart.CartActivity
import com.example.foodapp.R

@Composable
@Preview
fun MyBottomBar(){
    val bottomMenuItemList = prepareBottomMenu()
    val context = LocalContext.current // đối tượng chứa thông tin về môi trường ứng dụng hiện tại
    var selectedItem by remember {mutableStateOf("Home")}//biến nhớ state, khi giá trị biến này thay dổi thì compose tự cập nhật theo giá trị mới
    BottomAppBar(
        backgroundColor = colorResource(R.color.white),
        elevation = 3.dp
    ) {
        bottomMenuItemList.forEach { bottomMenuItem ->
            BottomNavigationItem(
                selected = (selectedItem == bottomMenuItem.lable),
                onClick = {
                    selectedItem = bottomMenuItem.lable
                    when (bottomMenuItem.lable) {
                        "Home" -> context.startActivity(Intent(context, MainActivity::class.java))
                        "Cart" -> context.startActivity(Intent(context, CartActivity::class.java))
                    }
                }, icon = {
                    Icon(
                        painter = bottomMenuItem.icon,
                        contentDescription = null,
                        modifier = Modifier
                            .padding(top=8.dp)
                            .size(20.dp)
                    )
                }
            )
        }
    }
}

data class  BottomMenuItem(
    val lable : String,
    val icon : Painter
)
@Composable
fun prepareBottomMenu(): List<BottomMenuItem> {
    val bottomMenuItemList = arrayListOf<BottomMenuItem>()
    bottomMenuItemList.add(BottomMenuItem(lable = "Home", icon = painterResource(R.drawable.btn_1)))
    bottomMenuItemList.add(BottomMenuItem(lable = "Cart", icon = painterResource(R.drawable.btn_2)))
    bottomMenuItemList.add(
        BottomMenuItem(
            lable = "Favorite",
            icon = painterResource(R.drawable.btn_3)
        )
    )
    bottomMenuItemList.add(
        BottomMenuItem(
            lable = "Order",
            icon = painterResource(R.drawable.btn_4)
        )
    )
    bottomMenuItemList.add(
        BottomMenuItem(
            lable = "Profile",
            icon = painterResource(R.drawable.btn_5)
        )
    )
    return bottomMenuItemList
}
package com.example.foodapp.Activity.Cart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.foodapp.Helper.ManagmentCart
import com.example.foodapp.Activity.Dashboard.MyBottomBar
import com.example.foodapp.Domain.FoodModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class CartActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val managementCart = ManagmentCart(this)
        setContent {
            CartScreen(managementCart, onBack = { finish() })
        }
    }
}

@Composable
fun CartScreen(managementCart: ManagmentCart, onBack: () -> Unit) {
    val cartItems by managementCart.getListCart().collectAsStateWithLifecycle(initialValue = arrayListOf())
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        bottomBar = { MyBottomBar() } // Tái sử dụng BottomBar
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            Text("My Cart", style = MaterialTheme.typography.headlineMedium)

            if (cartItems.isEmpty()) {
                Text("Your cart is empty", modifier = Modifier.padding(top = 32.dp))
            } else {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    itemsIndexed(cartItems) { index, item ->
                        CartItemRow(
                            item = item,
                            onPlus = { coroutineScope.launch { managementCart.plusItem(cartItems, index) } },
                            onMinus = { coroutineScope.launch { managementCart.minusItem(cartItems, index) } }
                        )
                    }
                }

                // Tính toán tiền
                val subtotal = managementCart.getTotalFee(cartItems)
                CartSummary(subtotal)
            }
        }
    }
}

@Composable
fun CartItemRow(item: FoodModel, onPlus: () -> Job, onMinus: () -> Job) {
    TODO("Not yet implemented")
}

@Composable
fun CartSummary(subtotal: Double) {
    Column(modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text("Subtotal:")
            Text("$${String.format("%.2f", subtotal)}")
        }
        Button(onClick = { /* Checkout logic */ }, modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
            Text("Checkout")
        }
    }
}
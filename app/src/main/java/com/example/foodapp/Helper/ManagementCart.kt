package com.example.foodapp.Helper

import android.content.Context
import android.widget.Toast
import com.example.foodapp.Domain.FoodModel
import kotlinx.coroutines.flow.first

class ManagmentCart(val context: Context) {

    private val cartDataStore = CartDataStore(context)

    suspend fun insertItem(item: FoodModel) {
        val listFood = cartDataStore.cartFlow.first()
        val existAlready = listFood.any { it.Title == item.Title }
        val index = listFood.indexOfFirst { it.Title == item.Title }

        if (existAlready) {
            listFood[index].numberInCart = item.numberInCart
        } else {
            listFood.add(item)
        }

        cartDataStore.saveCart(listFood)
        Toast.makeText(context, "Added to your Cart", Toast.LENGTH_SHORT).show()
    }

    fun getListCart() = cartDataStore.cartFlow

    // --- SỬA Ở ĐÂY: Bỏ tham số listener ---
    suspend fun minusItem(listFood: ArrayList<FoodModel>, position: Int) {
        if (position < 0 || position >= listFood.size) return
        if (listFood[position].numberInCart <= 1) {
            listFood.removeAt(position)
        } else {
            listFood[position].numberInCart--
        }
        cartDataStore.saveCart(listFood)
    }

    // --- SỬA Ở ĐÂY: Bỏ tham số listener ---
    suspend fun plusItem(listFood: ArrayList<FoodModel>, position: Int) {
        if (position < 0 || position >= listFood.size) return
        listFood[position].numberInCart++
        cartDataStore.saveCart(listFood)
        // Không cần listener.onChanged() nữa
    }

    fun getTotalFee(listFood: List<FoodModel>): Double {
        var fee = 0.0
        for (item in listFood) {
            fee += item.Price * item.numberInCart
        }
        return fee
    }
}
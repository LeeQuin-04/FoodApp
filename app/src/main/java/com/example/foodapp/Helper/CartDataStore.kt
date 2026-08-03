package com.example.foodapp.Helper

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.foodapp.Domain.FoodModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "cart_prefs")

class CartDataStore(private val context: Context) {
    private val gson = Gson()
    private val CART_KEY = stringPreferencesKey("cart_list")

    val cartFlow: Flow<ArrayList<FoodModel>> = context.dataStore.data
        .map { preferences ->
            val json = preferences[CART_KEY] ?: ""
            if (json.isEmpty()) arrayListOf()
            else {
                val type = object : TypeToken<ArrayList<FoodModel>>() {}.type
                gson.fromJson(json, type)
            }
        }

    suspend fun saveCart(foodList: ArrayList<FoodModel>) {
        val json = gson.toJson(foodList)
        context.dataStore.edit { it[CART_KEY] = json }
    }
}
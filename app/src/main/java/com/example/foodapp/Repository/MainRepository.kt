package com.example.foodapp.Repository

import com.example.foodapp.Domain.CategoryModel
import com.example.foodapp.Domain.FoodModel
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

// MainRepository.kt
class MainRepository {
    private val firebaseDatabase = FirebaseDatabase.getInstance()

    suspend fun loadCategory(): List<CategoryModel> {
        return try {
            val snapshot = firebaseDatabase.getReference("Category").get().await()
            snapshot.children.mapNotNull { it.getValue(CategoryModel::class.java) }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun loadBestFood(): List<FoodModel> {
        return try {
            val ref = firebaseDatabase.getReference("Foods")
            val snapshot = ref.orderByChild("BestFood").equalTo(true).get().await()
            snapshot.children.mapNotNull { it.getValue(FoodModel::class.java) }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun loadFiltered(id: String): List<FoodModel> {
        return try {
            val ref = firebaseDatabase.getReference("Foods")
            val snapshot = ref.orderByChild("CategoryId").equalTo(id).get().await()
            snapshot.children.mapNotNull { it.getValue(FoodModel::class.java) }
        } catch (e: Exception) {
            emptyList()
        }
    }
}
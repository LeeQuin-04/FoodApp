package com.example.foodapp.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodapp.Domain.CategoryModel
import com.example.foodapp.Domain.FoodModel
import com.example.foodapp.Repository.MainRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val repository = MainRepository()

    // Danh mục
    private val _categories = MutableStateFlow<List<CategoryModel>>(emptyList())
    val categories: StateFlow<List<CategoryModel>> = _categories

    // Món ăn nổi bật
    private val _bestFoods = MutableStateFlow<List<FoodModel>>(emptyList())
    val bestFoods: StateFlow<List<FoodModel>> = _bestFoods

    // Món ăn đã lọc theo Category
    private val _filteredFoods = MutableStateFlow<List<FoodModel>>(emptyList())
    val filteredFoods: StateFlow<List<FoodModel>> = _filteredFoods

    fun fetchCategories() {
        viewModelScope.launch {
            _categories.value = repository.loadCategory()
        }
    }

    fun fetchBestFoods() {
        viewModelScope.launch {
            _bestFoods.value = repository.loadBestFood()
        }
    }

    fun loadFilteredFoods(id: String) {
        viewModelScope.launch {
            _filteredFoods.value = repository.loadFiltered(id)
        }
    }
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    // Hàm để Filter danh sách dựa trên từ khóa tìm kiếm
    val filteredBestFoods = combine(_bestFoods, _searchQuery) { foods, query ->
        if (query.isEmpty()) foods
        else foods.filter { it.Title.contains(query, ignoreCase = true) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun onSearchQueryChanged(newQuery: String) {
        _searchQuery.value = newQuery
    }
}
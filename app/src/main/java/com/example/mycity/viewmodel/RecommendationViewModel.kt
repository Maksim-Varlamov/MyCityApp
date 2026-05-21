package com.example.mycity.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.mycity.data.RecommendationRepository
import com.example.mycity.model.Recommendation

class RecommendationViewModel : ViewModel() {
    private val repository = RecommendationRepository()

    private val _selectedCategory = mutableStateOf("")
    val selectedCategory: State<String> = _selectedCategory

    fun setCategory(category: String) {
        _selectedCategory.value = category
    }

    fun getRecommendationsForCategory(category: String): List<Recommendation> {
        return repository.getRecommendationsForCategory(category)
    }

    fun getRecommendationById(id: Int): Recommendation? {
        return repository.getRecommendationById(id)
    }
}
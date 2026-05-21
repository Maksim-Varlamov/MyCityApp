package com.example.mycity.data

import com.example.mycity.model.Category
import com.example.mycity.model.Recommendation

class RecommendationRepository {
    fun getCategories(): List<Category> {
        return ShanghaiData.categories
    }

    fun getRecommendationsForCategory(category: String): List<Recommendation> {
        return ShanghaiData.recommendations.filter { it.category == category }
    }

    fun getRecommendationById(id: Int): Recommendation? {
        return ShanghaiData.recommendations.find { it.id == id }
    }
}
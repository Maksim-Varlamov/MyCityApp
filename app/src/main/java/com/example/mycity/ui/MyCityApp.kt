package com.example.mycity.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycity.model.Category
import com.example.mycity.model.Recommendation
import com.example.mycity.ui.screens.CategoryListScreen
import com.example.mycity.ui.screens.RecommendationDetailScreen
import com.example.mycity.ui.screens.RecommendationListScreen
import com.example.mycity.viewmodel.RecommendationViewModel

@Composable
fun MyCityApp() {
    val navController = rememberNavController()
    MyCityNavHost(navController = navController)
}

@Composable
fun MyCityNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "categoryList") {
        composable("categoryList") {
            CategoryListScreen(
                onCategoryClick = { category: Category ->
                    navController.navigate("recommendationList/${category.name}")
                }
            )
        }
        composable("recommendationList/{categoryName}") { backStackEntry ->
            val categoryName = backStackEntry.arguments?.getString("categoryName") ?: ""
            val viewModel: RecommendationViewModel = viewModel()
            RecommendationListScreen(
                categoryName = categoryName,
                viewModel = viewModel,
                onRecommendationClick = { recommendation: Recommendation ->
                    navController.navigate("recommendationDetail/${recommendation.id}")
                },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("recommendationDetail/{recommendationId}") { backStackEntry ->
            val recommendationId = backStackEntry.arguments?.getString("recommendationId")?.toInt() ?: 0
            val viewModel: RecommendationViewModel = viewModel()
            RecommendationDetailScreen(
                recommendationId = recommendationId,
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
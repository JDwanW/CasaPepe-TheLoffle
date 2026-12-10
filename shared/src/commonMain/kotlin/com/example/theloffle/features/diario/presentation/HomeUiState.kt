package com.example.theloffle.features.diario.presentation

import com.example.theloffle.features.diario.domain.model.FoodPages
import com.example.theloffle.features.recetas.domain.model.Recipe

data class HomeUiState(
    val selectedMeal: FoodPages = FoodPages.NONE,
    val registeredMeals: Map<FoodPages, Int> = emptyMap(),
    val feedRecipes: List<Recipe> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
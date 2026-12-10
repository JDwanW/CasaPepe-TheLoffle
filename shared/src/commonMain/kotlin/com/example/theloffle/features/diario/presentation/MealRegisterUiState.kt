package com.example.theloffle.features.diario.presentation

import com.example.theloffle.features.diario.domain.model.FoodPages

data class MealRegisterUiState(
    val selectedMealType: FoodPages = FoodPages.NONE,
    val savedRecipeId: Int?= null,
    val name: String = "",
    val author: String = "",
    val ingredients: List<String> = emptyList(),
    val availableIngredients: List<String> = emptyList(),
    val selectedTags: List<String> = emptyList(),
    val chosenTags: List<String> = emptyList(),
    val description: String = "",
    val published: Boolean? = false,
    val rating: Double = 0.0,
    val imageUri: String? = null,
    val selectedImageBytes: ByteArray? = null,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)
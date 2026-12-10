package com.example.theloffle.features.recetas.presentation

import com.example.theloffle.features.recetas.domain.model.File
import com.example.theloffle.features.recetas.domain.model.Recipe

data class RecipeUiState(
    val recipes: List<Recipe> = emptyList(),
    val filters: List<String> = emptyList(),
    val selectedFilters: Set<String> = emptySet(),
    val openedFile: File? = null,
    val isLoading: Boolean = false,
    val selectedCollection: Int = 0, // = Mis recetas, 1 Publicadas, 2 Guardadas
    val collectionRecipes: List<Recipe> = emptyList()
)

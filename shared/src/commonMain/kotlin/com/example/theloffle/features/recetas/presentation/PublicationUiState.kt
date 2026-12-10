package com.example.theloffle.features.recetas.presentation

import com.example.theloffle.features.recetas.domain.model.Recipe

data class PublicationUiState(
    val recipe: Recipe? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSaved: Boolean = false,
    val isOwnRecipe: Boolean = false // Para ver si la receta es del usuario o no
)

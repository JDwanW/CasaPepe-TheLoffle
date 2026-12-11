package com.example.theloffle.features.perfil.presentation

import com.example.theloffle.features.recetas.domain.model.Recipe

data class ProfileUiState(
    val username: String = "Usuario",
    val profileImageUrl: String? = null,
    val publishedRecipes: List<Recipe> = emptyList(),
    val isOwnProfile: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
) {
    // Propiedad calculada automáticamente a partir de la lista
    val publishedCount: Int
        get() = publishedRecipes.size
}
package com.example.theloffle.features.buscador.presentation

import com.example.theloffle.features.recetas.domain.model.Recipe

data class SearchUiState(
    val searchQuery: String = "",
    val filters: List<String> = emptyList(),
    val selectedFilters: Set<String> = emptySet(),
    val recipes: List<Recipe> = emptyList(),
    val isLoading: Boolean = false
)
package com.example.theloffle.features.buscador.presentation

sealed interface SearchAction {
    data class OnSearchQueryChange(val query: String) : SearchAction
    data class OnToggleFilter(val filter: String) : SearchAction
    data object OnClearFilters : SearchAction
    data class OnRecipeClick(val recipeId: Int) : SearchAction
    data object OnNavigateToHome : SearchAction
}
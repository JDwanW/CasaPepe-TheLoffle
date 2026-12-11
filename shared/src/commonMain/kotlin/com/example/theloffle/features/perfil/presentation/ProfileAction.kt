package com.example.theloffle.features.perfil.presentation

sealed interface ProfileAction {
    data object OnRefreshProfile : ProfileAction
    data class OnRecipeClick(val recipeId: Int) : ProfileAction
    data object OnSettingsClick : ProfileAction
    data object OnNavigateToHome : ProfileAction
}
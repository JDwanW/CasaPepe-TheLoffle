package com.example.theloffle.features.recetas.presentation

sealed interface PublicationAction {
    data class OnLoadRecipe(val recipeId: Int) : PublicationAction
    data object OnToggleSaved : PublicationAction
    data object OnClosePublication : PublicationAction
    data object OnNavigateBack : PublicationAction
}
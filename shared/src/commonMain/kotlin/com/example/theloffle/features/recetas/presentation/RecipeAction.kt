package com.example.theloffle.features.recetas.presentation

import com.example.theloffle.features.recetas.domain.model.File

sealed interface RecipeAction {
    data class OnToggleFilter(val filter: String) : RecipeAction
    data class OnSelectFile(val file: File) : RecipeAction
    data object OnCloseFile : RecipeAction
    data class OnLoadRecipeById(val id: Int) : RecipeAction
    data class OnSelectCollection(val index: Int) : RecipeAction
    data class OnRecipeClick(val recipeId: Int) : RecipeAction
    data class OnConfirmSelection(val recipeId: Int) : RecipeAction
    data object OnNavigateBack : RecipeAction
}
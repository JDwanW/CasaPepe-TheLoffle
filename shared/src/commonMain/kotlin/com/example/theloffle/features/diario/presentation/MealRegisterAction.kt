package com.example.theloffle.features.diario.presentation

import com.example.theloffle.features.diario.domain.model.FoodPages
import com.example.theloffle.features.recetas.domain.model.Recipe

sealed interface MealRegisterAction {
    data class OnInitMealType(val mealType: FoodPages) : MealRegisterAction
    data class OnTitleChanged(val newName: String) : MealRegisterAction
    data class OnDescriptionChanged(val newDescription: String) : MealRegisterAction
    data class OnAddIngredient(val ingredient: String) : MealRegisterAction
    data class OnRemoveIngredient(val ingredient: String) : MealRegisterAction
    data class OnAddTag(val tag: String) : MealRegisterAction
    data class OnRemoveTag(val tag: String) : MealRegisterAction
    data class OnSaveExistingRecipe(val recipe: Recipe) : MealRegisterAction
    data class OnSaveRecipe(val imageBytes: ByteArray?, val isPublished: Boolean) : MealRegisterAction
    data object OnResetSuccessState : MealRegisterAction
    data object OnNavigateBack : MealRegisterAction
}
package com.example.theloffle

import com.example.theloffle.features.diario.domain.model.FoodPages
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route {

    @Serializable
    data object SettingsScreen : Route
    @Serializable
    data object AboutScreen : Route
    @Serializable
    data object PersonalDataScreen : Route
    @Serializable
    data object ChangePasswordScreen : Route
    @Serializable
    data object LogInScreen : Route
    @Serializable
    data object RegisterScreen : Route

    @Serializable
    data object HomeScreen: Route
    @Serializable
    data class CreateRecipeScreen (val mealId: String): Route
    @Serializable
    data object SearchScreen: Route
    @Serializable
    data class RecipeScreen (val isSelectionMode: Boolean = false, val mealId: String = FoodPages.NONE.name): Route
    @Serializable
    data class PublicationScreen (val recipeId: Int): Route
    @Serializable
    data class ProfileScreen (val username: String? = null): Route
}


package com.example.theloffle.features.diario.presentation

import com.example.theloffle.features.diario.domain.model.FoodPages

sealed interface HomeAction {
    data class OnMealSelected(val meal: FoodPages) : HomeAction
    data class OnRegisterMealRecipe(val meal: FoodPages, val recipeId: Int) : HomeAction
    data object OnRefreshFeed : HomeAction
    data class OnNavigateToSelectRecipe(val meal: FoodPages) : HomeAction
    data class OnNavigateToCreateRecipe(val meal: FoodPages) : HomeAction
    data class OnPublicationClick(val recipeId: Int) : HomeAction
    data class OnUserClick(val username: String) : HomeAction
}
package com.example.theloffle.features.diario.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.theloffle.features.diario.domain.model.FoodPages
import com.example.theloffle.features.diario.domain.repository.MealRegisterRepo
import com.example.theloffle.features.recetas.domain.repository.RecipeRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: RecipeRepo,
    private val mealRepository: MealRegisterRepo
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    // Cargamos la feed y los registros diarios hechos
    init {
        loadFeed()
        loadRegisteredMeals()
    }

    fun onAction(action: HomeAction) {
        when (action) {
            is HomeAction.OnMealSelected -> onMealSelected(action.meal)
            is HomeAction.OnRegisterMealRecipe -> registerMealRecipe(action.meal, action.recipeId)
            HomeAction.OnRefreshFeed -> {
                loadFeed()
                loadRegisteredMeals()
            }
            else -> Unit // Las acciones de navegación las gestiona HomeScreenRoot
        }
    }

    fun loadFeed() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                // TODO: we gonna do a random select for this loadFeed
                val recipes = repository.getRecipesByFilters(listOf("Pizza"))
                _uiState.update {
                    it.copy(feedRecipes = recipes, isLoading = false)
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(errorMessage = e.message, isLoading = false)
                }
            }
        }

    }

    fun loadRegisteredMeals() {
        viewModelScope.launch {
            val meals = mealRepository.todayMeals()
            _uiState.update { it.copy(registeredMeals = meals) }
        }
    }

    fun onMealSelected(meal: FoodPages) {
        _uiState.update { it.copy(selectedMeal = meal) }
    }

    // Registra la receta en la comida elegida (Desayuno, Cena, etc) y recarga lo guardado hoy
    fun registerMealRecipe(meal: FoodPages, recipeId: Int) {
        if (meal == FoodPages.NONE) return
        viewModelScope.launch {
            mealRepository.registerMeal(recipeId, meal)
                .onSuccess { loadRegisteredMeals() }
                .onFailure { error -> _uiState.update { it.copy(errorMessage = error.message) } }
        }
    }
}
package com.example.theloffle.di

import com.example.theloffle.core.UI_System.theme.ThemeMode
import com.example.theloffle.core.UserSession
import com.example.theloffle.db.TheLoffleDatabase
import com.example.theloffle.features.inicio.data.AuthRepoImp
import com.example.theloffle.features.inicio.data.datasource.AuthLocalDataSource
import com.example.theloffle.features.inicio.domain.repository.AuthRepo
//PROXY
import com.example.theloffle.features.recetas.data.datasource.RecipeLocalDataSource
//MEAL REGISTER
import com.example.theloffle.features.diario.data.repository.MealRegisterRepoImp
import com.example.theloffle.features.diario.domain.repository.MealRegisterRepo
//RECIPE
import com.example.theloffle.features.recetas.data.repository.RecipeRepoImp
import com.example.theloffle.features.recetas.domain.repository.RecipeRepo
//SEARCH
import com.example.theloffle.features.buscador.data.repository.SearchRepoImp
import com.example.theloffle.features.buscador.domain.repository.SearchRepo
import com.example.theloffle.features.diario.data.datasource.MealLogLocalDataSource
//PROFILE
import com.example.theloffle.features.perfil.data.repository.UserRepoImp
import com.example.theloffle.features.perfil.domain.repository.UserRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

interface AppContainer {
    val authRepoInstance : AuthRepo
    val sessionInstance: UserSession
    val mealRegisterRepoInstance: MealRegisterRepo
    val recipeRepoInstance: RecipeRepo
    val searchRepoInstance: SearchRepo
    val profileRepoInstance: UserRepo
    val themeMode: StateFlow<ThemeMode>
    fun setThemeMode(mode: ThemeMode)
}

class DefaultAppContainer (private val database: TheLoffleDatabase? = null): AppContainer{
    private val _themeMode = MutableStateFlow(ThemeMode.SYSTEM)
    override val themeMode: StateFlow<ThemeMode> = _themeMode.asStateFlow()

    override fun setThemeMode(mode: ThemeMode) {
        _themeMode.value = mode
    }

    override val sessionInstance: UserSession by lazy {
        UserSession()
    }

    override val authRepoInstance: AuthRepo by lazy{
        AuthRepoImp(database?.let {
            AuthLocalDataSource(it)},
            sessionInstance
        )
    }
    override val mealRegisterRepoInstance: MealRegisterRepo by lazy{
        MealRegisterRepoImp(
            recipeRepoInstance,
            sessionInstance,
            database?.let { MealLogLocalDataSource(it, RecipeLocalDataSource(it)) }
        )
    }
    override val recipeRepoInstance: RecipeRepo by lazy {
        RecipeRepoImp(database?.let { RecipeLocalDataSource(it) },
            sessionInstance)
    }
    override val searchRepoInstance: SearchRepo by lazy {
        SearchRepoImp(recipeRepoInstance)
    }
    override val profileRepoInstance: UserRepo by lazy{
        UserRepoImp()
    }
}
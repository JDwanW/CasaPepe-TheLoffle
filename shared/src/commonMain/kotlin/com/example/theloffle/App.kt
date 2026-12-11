package com.example.theloffle

import com.example.theloffle.di.DefaultAppContainer
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource

//THEME
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.foundation.isSystemInDarkTheme
//APP DATA
import com.example.theloffle.core.UI_System.theme.AppColors
import com.example.theloffle.core.UI_System.theme.AppPalettes
import com.example.theloffle.core.UI_System.theme.LocalAppColors
import com.example.theloffle.core.UI_System.theme.LocalThemeMode
import com.example.theloffle.core.UI_System.theme.ThemeMode
import com.example.theloffle.features.diario.domain.model.FoodPages

//ROUTE - NAVIGATION
import com.example.theloffle.core.UI_System.components.BottomBarItem

import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.toRoute
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
//DATA BASE
import com.example.theloffle.db.TheLoffleDatabase
//RESOURCE IMAGE
import theloffle.shared.generated.resources.Res
import theloffle.shared.generated.resources.main_filled
import theloffle.shared.generated.resources.main_unfilled
import theloffle.shared.generated.resources.profile_filled
import theloffle.shared.generated.resources.profile_unfilled
import theloffle.shared.generated.resources.recipe_filled
import theloffle.shared.generated.resources.recipe_unfilled
import theloffle.shared.generated.resources.search_filled
import theloffle.shared.generated.resources.search_unfilled
//APP CONTAINER
import com.example.theloffle.di.AppContainer
//VIEW MODEL
import androidx.lifecycle.viewmodel.compose.viewModel
//LOG-IN SCREEN
import com.example.theloffle.features.inicio.presentation.model.LogInViewModel
import com.example.theloffle.features.inicio.presentation.ui.LogInScreenRoot
//REGISTER SCREEN
import com.example.theloffle.features.inicio.presentation.model.RegisterViewModel
import com.example.theloffle.features.inicio.presentation.ui.RegisterScreenRoot
//HOME SCREEN
import com.example.theloffle.features.diario.ui.HomeScreenRoot
import com.example.theloffle.features.diario.presentation.HomeViewModel
import com.example.theloffle.features.diario.presentation.HomeAction
import com.example.theloffle.features.diario.presentation.MealRegisterAction
//MEAL REGISTER
import com.example.theloffle.features.diario.presentation.MealRegisterViewModel
//RECIPE SCREEN
import com.example.theloffle.features.recetas.ui.RecipeScreenRoot
import com.example.theloffle.features.recetas.ui.RecipeListDetailScreen
import com.example.theloffle.features.recetas.presentation.RecipeViewModel
//CREATE RECIPE SCREEN
import com.example.theloffle.features.recetas.ui.CreateRecipeScreenRoot
//SEARCH SCREEN
import com.example.theloffle.features.buscador.ui.SearchScreenRoot
import com.example.theloffle.features.buscador.presentation.SearchViewModel
//PROFILE SCREEN
import com.example.theloffle.features.configuración.presentation.ui.ChangePasswordScreenRoot
import com.example.theloffle.features.perfil.ui.ProfileScreenRoot
import com.example.theloffle.features.perfil.presentation.ProfileViewModel
//OTHER'S SCREEN
import com.example.theloffle.features.configuración.presentation.ui.AboutScreen
import com.example.theloffle.features.configuración.presentation.ui.PersonalDataScreenRoot
//SETTINGS SCREEN
import com.example.theloffle.features.configuración.presentation.ui.SettingsScreenRoot
import com.example.theloffle.features.configuración.presentation.model.SettingsViewModel
//PUBLICATION SCREEN
import com.example.theloffle.features.recetas.ui.PublicationScreenRoot
import com.example.theloffle.features.recetas.presentation.PublicationViewModel
@Composable
@Preview
// Pasamos el database como parametro
fun App(
    database: TheLoffleDatabase? = null,
    toScreen: Route? = null,
    onLanguageClick: (String) -> Unit = {},
    appContainer: AppContainer? = null,
    showBackButton: Boolean = false
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    // Pasamos la database al container
    val containerRepo = remember(appContainer, database) {
        appContainer ?: DefaultAppContainer(database)
    }
    /*
    * Guardamos una instancia de si el usuario esta logeado y que username tiene este usuario
    * en isLoggedIn y currentUsername
    * */
    val isLoggedIn by containerRepo.authRepoInstance
        .isLoggedIn
        .collectAsState()
    val currentUsername by containerRepo.authRepoInstance
        .currentUsername
        .collectAsState()
    // Val para comprobar si estamos en selecion de recetas para quitar el bottombar
    val isRecipeInSelectionMode = if (currentDestination?.hasRoute<Route.RecipeScreen>() == true) {
        backStackEntry?.toRoute<Route.RecipeScreen>()?.isSelectionMode == true
    } else {
        false
    }
    // Val para comprobar si estamos en perfil ajeno, para el bottombar
    val isViewingOtherProfile = if (currentDestination?.hasRoute<Route.ProfileScreen>() == true) {
        val routeUsername = backStackEntry?.toRoute<Route.ProfileScreen>()?.username
        val loggedUser = currentUsername
        routeUsername != null &&
                !routeUsername.removePrefix("@")
                    .equals(loggedUser?.removePrefix("@"), ignoreCase = true)
    } else {
        false
    }
    /*
    * Creamos una lista de los botones que va a tener nuestro bottomBar/navigationBar con sus respectivos nombres e iconos
    * Posteriormente llevaremos una variable showBottomBar para mostrar o no mostrar este bar dependiendo de si estas en que pantallas,
    * no se muestra cuando estas en algunas de las que se ven abajo(es una negacion !)
    * */
    val bottomItems = listOf(
        BottomBarItem(
            Route.HomeScreen,
            "Inicio",
            Res.drawable.main_filled,
            Res.drawable.main_unfilled
        ),
        BottomBarItem(
            Route.RecipeScreen(),
            "Recetas",
            Res.drawable.recipe_filled,
            Res.drawable.recipe_unfilled
        ),
        BottomBarItem(
            Route.SearchScreen,
            "Buscar",
            Res.drawable.search_filled,
            Res.drawable.search_unfilled
        ),
        BottomBarItem(
            Route.ProfileScreen(),
            "Perfil",
            Res.drawable.profile_filled,
            Res.drawable.profile_unfilled
        )
    )
    val showBottomBar = !(
            currentDestination?.hasRoute<Route.PublicationScreen>() == true ||
                    currentDestination?.hasRoute<Route.CreateRecipeScreen>() == true ||
                    currentDestination?.hasRoute<Route.LogInScreen>() == true ||
                    currentDestination?.hasRoute<Route.RegisterScreen>() == true ||
                    currentDestination?.hasRoute<Route.SettingsScreen>() == true ||
                    currentDestination?.hasRoute<Route.AboutScreen>() == true ||
                    isRecipeInSelectionMode ||
                    isViewingOtherProfile
            )

    LaunchedEffect(toScreen) {
        toScreen?.let {
            navController.navigate(it) {
                launchSingleTop = true
            }
        }
    }
    /*
    * Aqui controlamos el theme que esta usando la aplicacion en este momento
    * */
    val themeMode by containerRepo.themeMode.collectAsState()
    val systemDark = isSystemInDarkTheme()
    val palette = AppPalettes.forMode(themeMode, systemDark)
    val darkTheme = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.DALTONIC -> false
        ThemeMode.SYSTEM -> systemDark
    }

    CompositionLocalProvider(
        LocalAppColors provides palette,
        LocalThemeMode provides themeMode
    ) {
        MaterialTheme(
            colorScheme = if (darkTheme) darkColorScheme() else lightColorScheme()
        ) {
            val itemColors = NavigationSuiteDefaults.itemColors(
                navigationBarItemColors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AppColors.textPrimary,
                    selectedTextColor = AppColors.textPrimary,
                    indicatorColor = AppColors.buttonPrimary,
                    unselectedIconColor = AppColors.textPrimary.copy(alpha = 0.65f),
                    unselectedTextColor = AppColors.textPrimary.copy(alpha = 0.65f)
                ),
                navigationRailItemColors = NavigationRailItemDefaults.colors(
                    selectedIconColor = AppColors.textPrimary,
                    selectedTextColor = AppColors.textPrimary,
                    indicatorColor = AppColors.buttonPrimary,
                    unselectedIconColor = AppColors.textPrimary.copy(alpha = 0.65f),
                    unselectedTextColor = AppColors.textPrimary.copy(alpha = 0.65f)
                ),
                navigationDrawerItemColors = NavigationDrawerItemDefaults.colors(
                    selectedIconColor = AppColors.textPrimary,
                    selectedTextColor = AppColors.textPrimary,
                    selectedContainerColor = AppColors.buttonPrimary,
                    unselectedIconColor = AppColors.textPrimary.copy(alpha = 0.65f),
                    unselectedTextColor = AppColors.textPrimary.copy(alpha = 0.65f)
                )
            )
            Surface(
                color = AppColors.background,
                modifier = Modifier.fillMaxSize()
            ) {
                if (showBottomBar) {
                    NavigationSuiteScaffold(
                        containerColor = AppColors.background,
                        navigationSuiteColors = NavigationSuiteDefaults.colors(
                            navigationBarContainerColor = AppColors.background,
                            navigationRailContainerColor = AppColors.background,
                            navigationDrawerContainerColor = AppColors.background
                        ),
                        navigationSuiteItems = {
                            bottomItems.forEach { item ->
                                val selected = when {
                                    isViewingOtherProfile && item.route is Route.ProfileScreen -> false
                                    else -> currentDestination?.hasRoute(item.route::class) == true
                                }
                                item(
                                    selected = selected,
                                    onClick = {
                                        navController.navigate(item.route) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = {
                                        Icon(
                                            painter = painterResource(
                                                if (selected) item.iconSelected else item.iconUnselected
                                            ),
                                            contentDescription = item.label,
                                            tint = Color.Unspecified,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    },
                                    label = { Text(item.label) },
                                    colors = itemColors
                                )
                            }
                        }
                    ) {
                        AppNavHost(
                            navController = navController,
                            isLoggedIn = isLoggedIn,
                            currentUsername = currentUsername,
                            containerRepo = containerRepo,
                            themeMode = themeMode,
                            onLanguageClick = onLanguageClick,
                            showBackButton = showBackButton
                        )
                    }
                } else {
                    AppNavHost(
                        navController = navController,
                        isLoggedIn = isLoggedIn,
                        currentUsername = currentUsername,
                        containerRepo = containerRepo,
                        themeMode = themeMode,
                        onLanguageClick = onLanguageClick,
                        showBackButton = showBackButton
                    )
                }
            }
        }
    }
}
/*
* Aqui controlamos la navegacion/route de la app
* Cada Screen tiene su propia Route con sus respetivas llamadas xRoot en la que pasamos
* sus respectivos viewModels y sus Actions
* */
@Composable
private fun AppNavHost(
    navController: NavHostController,
    isLoggedIn: Boolean,
    currentUsername: String?,
    containerRepo: AppContainer,
    themeMode: ThemeMode,
    onLanguageClick: (String) -> Unit,
    showBackButton: Boolean
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        NavHost(
            navController = navController,
            startDestination = if (isLoggedIn) Route.HomeScreen else Route.LogInScreen,
            modifier = Modifier.fillMaxSize()
        ) {
            composable<Route.LogInScreen> {
                val viewModel: LogInViewModel = viewModel {
                    LogInViewModel(repository = containerRepo.authRepoInstance)
                }
                LogInScreenRoot(
                    viewModel = viewModel,
                    backClick = { navController.popBackStack() },
                    onLoginSuccess = {
                        navController.navigate(Route.HomeScreen) {
                            popUpTo<Route.LogInScreen> { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onRegisterClick = { navController.navigate(Route.RegisterScreen) }
                )
            }

            composable<Route.RegisterScreen> {
                val viewModel: RegisterViewModel = viewModel {
                    RegisterViewModel(repository = containerRepo.authRepoInstance)
                }
                RegisterScreenRoot(
                    viewModel = viewModel,
                    backClick = { navController.popBackStack() },
                    onRegisterSuccess = {
                        navController.navigate(Route.HomeScreen) {
                            popUpTo<Route.RegisterScreen> { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable<Route.HomeScreen> { homeBackStackEntry ->
                val viewModel: HomeViewModel = viewModel {
                    HomeViewModel(
                        repository = containerRepo.recipeRepoInstance,
                        mealRepository = containerRepo.mealRegisterRepoInstance
                    )
                }

                val savedStateHandle = homeBackStackEntry.savedStateHandle
                val mealName = savedStateHandle.get<String>("registered_meal")
                val recipeId = savedStateHandle.get<Int>("registered_recipe_id")

                LaunchedEffect(mealName, recipeId) {
                    if (mealName != null && recipeId != null) {
                        viewModel.onAction(HomeAction.OnRegisterMealRecipe(FoodPages.valueOf(mealName), recipeId))
                        savedStateHandle.remove<String>("registered_meal")
                        savedStateHandle.remove<Int>("registered_recipe_id")
                    }
                }
                HomeScreenRoot(
                    viewModel = viewModel,
                    onNavigateToSelectRecipe = { foodPage ->
                        navController.navigate(Route.RecipeScreen(isSelectionMode = true, mealId = foodPage.name))
                    },
                    onNavigateToCreateRecipe = { foodPage ->
                        navController.navigate(Route.CreateRecipeScreen(mealId = foodPage.name))
                    },
                    onPublicationClick = { id ->
                        navController.navigate(Route.PublicationScreen(recipeId = id))
                    },
                    onUserClick = { username ->
                        navController.navigate(Route.ProfileScreen(username = username))
                    }
                )
            }

            composable<Route.RecipeScreen> { backStackEntry ->
                val routeData = backStackEntry.toRoute<Route.RecipeScreen>()
                val viewModel: RecipeViewModel = viewModel {
                    RecipeViewModel(repository = containerRepo.recipeRepoInstance)
                }
                if (routeData.isSelectionMode) {
                    val mealRegisterViewModel: MealRegisterViewModel = viewModel {
                        MealRegisterViewModel(repository = containerRepo.mealRegisterRepoInstance)
                    }
                    LaunchedEffect(routeData.mealId) {
                        mealRegisterViewModel.initMealType(FoodPages.valueOf(routeData.mealId))
                    }
                    var selectedIdToReturn by remember { mutableStateOf<Int?>(null) }
                    LaunchedEffect(mealRegisterViewModel.uiState.isSuccess) {
                        if (mealRegisterViewModel.uiState.isSuccess) {
                            mealRegisterViewModel.onAction(MealRegisterAction.OnResetSuccessState)
                            selectedIdToReturn?.let { id ->
                                navController.previousBackStackEntry?.savedStateHandle?.apply {
                                    set("registered_meal", routeData.mealId)
                                    set("registered_recipe_id", id)
                                }
                            }
                            navController.popBackStack()
                        }
                    }
                    RecipeScreenRoot(
                        viewModel = viewModel,
                        isSelectionMode = true,
                        onConfirmSelection = { selectedRecipeId ->
                            selectedIdToReturn = selectedRecipeId
                            val selectedRecipe = viewModel.uiState.value.recipes.find { it.id == selectedRecipeId }
                            if (selectedRecipe != null) {
                                mealRegisterViewModel.onAction(MealRegisterAction.OnSaveExistingRecipe(selectedRecipe))
                            }
                        },
                        onNavigateBack = { navController.popBackStack() }
                    )
                } else {
                    RecipeListDetailScreen(
                        recipeViewModel = viewModel,
                        recipeRepository = containerRepo.recipeRepoInstance,
                        session = containerRepo.sessionInstance,
                        onNavigateToCreateRecipe = {
                            navController.navigate(Route.CreateRecipeScreen(mealId = FoodPages.NONE.name))
                        },
                        onNavigateToHome = {
                            navController.navigate(Route.HomeScreen) {
                                popUpTo<Route.HomeScreen> { inclusive = true }
                            }
                        }
                    )
                }
            }

            composable<Route.CreateRecipeScreen> { backStackEntry ->
                val routeData = backStackEntry.toRoute<Route.CreateRecipeScreen>()
                val foodPage = FoodPages.valueOf(routeData.mealId)

                val viewModel: MealRegisterViewModel = viewModel {
                    MealRegisterViewModel(repository = containerRepo.mealRegisterRepoInstance)
                }

                LaunchedEffect(foodPage) {
                    viewModel.initMealType(foodPage)
                }

                LaunchedEffect(viewModel.uiState.isSuccess) {
                    if (viewModel.uiState.isSuccess) {
                        viewModel.onAction(MealRegisterAction.OnResetSuccessState)
                        if (foodPage != FoodPages.NONE) {
                            navController.previousBackStackEntry?.savedStateHandle?.apply {
                                set("registered_meal", foodPage.name)
                                set("registered_recipe_id", viewModel.uiState.savedRecipeId ?: 0)
                            }
                        }
                        navController.popBackStack()
                    }
                }
                CreateRecipeScreenRoot(
                    foodPage = foodPage,
                    viewModel = viewModel,
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable<Route.SearchScreen> {
                val viewModel: SearchViewModel = viewModel {
                    SearchViewModel(repository = containerRepo.searchRepoInstance)
                }
                SearchScreenRoot(
                    viewModel = viewModel,
                    onRecipeClick = { recipeId ->
                        navController.navigate(Route.PublicationScreen(recipeId = recipeId))
                    },
                    onNavigateToHome = {
                        navController.navigate(Route.HomeScreen) {
                            popUpTo<Route.HomeScreen> { inclusive = true }
                        }
                    }
                )
            }

            composable<Route.PublicationScreen> { backStackEntry ->
                val routeData = backStackEntry.toRoute<Route.PublicationScreen>()
                val recipeId = routeData.recipeId

                val viewModel: PublicationViewModel = viewModel {
                    PublicationViewModel(
                        recipeRepository = containerRepo.recipeRepoInstance,
                        session = containerRepo.sessionInstance
                    )
                }

                PublicationScreenRoot(
                    recipeId = recipeId,
                    viewModel = viewModel,
                    onNavigateToHome = {
                        navController.navigate(Route.HomeScreen) {
                            popUpTo<Route.HomeScreen> { inclusive = true }
                        }
                    },
                    showBackButton = showBackButton,
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable<Route.ProfileScreen> { backStackEntry ->
                val routeData = backStackEntry.toRoute<Route.ProfileScreen>()
                val targetUsername = routeData.username ?: currentUsername ?: ""

                val viewModel: ProfileViewModel = viewModel(key = "profile_$targetUsername") {
                    ProfileViewModel(
                        targetUsername = targetUsername,
                        currentUsername = currentUsername,
                        userRepository = containerRepo.profileRepoInstance,
                        recipeRepository = containerRepo.recipeRepoInstance
                    )
                }

                ProfileScreenRoot(
                    viewModel = viewModel,
                    onRecipeClick = { recipeId ->
                        navController.navigate(Route.PublicationScreen(recipeId = recipeId))
                    },
                    onSettingsClick = {
                        navController.navigate(Route.SettingsScreen) {
                            launchSingleTop = true
                        }
                    },
                    onNavigateToHome = {
                        navController.navigate(Route.HomeScreen) {
                            popUpTo<Route.HomeScreen> { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable<Route.SettingsScreen> {
                val viewModel: SettingsViewModel = viewModel {
                    SettingsViewModel(authRepo = containerRepo.authRepoInstance)
                }
                SettingsScreenRoot(
                    viewModel = viewModel,
                    onNavigateToPersonalData = { navController.navigate(Route.PersonalDataScreen) },
                    onBackClick = { navController.popBackStack() },
                    onLanguageClick = onLanguageClick,
                    selectedThemeMode = themeMode,
                    onThemeModeChange = { containerRepo.setThemeMode(it) },
                    onAboutClick = { navController.navigate(Route.AboutScreen) },
                    changePasswordClick = { navController.navigate(Route.ChangePasswordScreen) }
                )
            }

            composable<Route.PersonalDataScreen> {
                val viewModel: SettingsViewModel = viewModel {
                    SettingsViewModel(authRepo = containerRepo.authRepoInstance)
                }
                PersonalDataScreenRoot(
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable<Route.AboutScreen> {
                AboutScreen(onBackClick = { navController.popBackStack() })
            }

            composable<Route.ChangePasswordScreen> {
                val viewModel: SettingsViewModel = viewModel {
                    SettingsViewModel(
                        authRepo = containerRepo.authRepoInstance
                    )
                }
                ChangePasswordScreenRoot(
                    viewModel = viewModel,
                    backClick = { navController.popBackStack() }
                )
            }
        }
    }
}
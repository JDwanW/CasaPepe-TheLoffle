package com.example.theloffle.features.recetas.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffold
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.backhandler.BackHandler
import com.example.theloffle.core.UserSession
import com.example.theloffle.features.recetas.domain.repository.RecipeRepo
import com.example.theloffle.features.recetas.presentation.PublicationViewModel
import com.example.theloffle.features.recetas.presentation.RecipeViewModel
import kotlinx.coroutines.launch

/*
* Esta es la pantalla dividida de recetas de la app en la que queremos mostrar los siguientes elementos:
* Aqui lo que buscamos es:
*   Tener dividida la pantalla en dos apartados:
*   1ra mitad para la pantalla de RecipeScreen
*   2da mitad para la pantalla de PublicationScreen
* */
@OptIn(ExperimentalMaterial3AdaptiveApi::class, ExperimentalComposeUiApi::class)
@Composable
fun RecipeListDetailScreen(
    recipeViewModel: RecipeViewModel,
    recipeRepository: RecipeRepo,
    session: UserSession,
    onNavigateToCreateRecipe: () -> Unit,
    onNavigateToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val navigator = rememberListDetailPaneScaffoldNavigator<Int>()
    val scope = rememberCoroutineScope()

    BackHandler(enabled = navigator.canNavigateBack()) {
        scope.launch {
            navigator.navigateBack()
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val halfWidth = maxWidth / 2

        ListDetailPaneScaffold(
            directive = navigator.scaffoldDirective,
            value = navigator.scaffoldValue,
            modifier = Modifier.fillMaxSize(),
            listPane = {
                AnimatedPane(
                    modifier = Modifier.preferredWidth(halfWidth)
                ) {
                    RecipeScreenRoot(
                        viewModel = recipeViewModel,
                        isSelectionMode = false,
                        onRecipeClick = { recipeId ->
                            scope.launch {
                                navigator.navigateTo(ListDetailPaneScaffoldRole.Detail, recipeId)
                            }
                        },
                        onNavigateToCreateRecipe = onNavigateToCreateRecipe,
                        onNavigateToHome = onNavigateToHome
                    )
                }
            },
            detailPane = {
                AnimatedPane {
                    val selectedRecipeId = navigator.currentDestination?.contentKey
                    if (selectedRecipeId != null) {
                        val detailViewModel = remember(selectedRecipeId) {
                            PublicationViewModel(
                                recipeRepository = recipeRepository,
                                session = session
                            )
                        }

                        PublicationScreenRoot(
                            recipeId = selectedRecipeId,
                            viewModel = detailViewModel,
                            onNavigateToHome = onNavigateToHome,
                            showBackButton = navigator.canNavigateBack(),
                            onNavigateBack = {
                                scope.launch {
                                    navigator.navigateBack()
                                }
                            }
                        )
                    } else {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Selecciona una receta para ver los detalles",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        )
    }
}
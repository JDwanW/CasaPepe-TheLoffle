package com.example.theloffle.features.recetas.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.theloffle.core.UI_System.theme.AppColors
import com.example.theloffle.features.recetas.presentation.PublicationViewModel
import com.example.theloffle.features.recetas.presentation.PublicationAction
import com.example.theloffle.features.recetas.ui.components.RecipeDetailLayout
import com.example.theloffle.features.recetas.ui.components.rememberImage

/*
* Esta es la pantalla de la publicacion(recetas) de la app en la que queremos mostrar los siguientes elementos:
* 1. Llamamos a RecipeDetailLayout
* */
@Composable
fun PublicationScreenRoot(
    recipeId: Int,
    viewModel: PublicationViewModel,
    onNavigateToHome: () -> Unit = {},
    modifier: Modifier = Modifier,
    showBackButton: Boolean = false,
    onNavigateBack: () -> Unit = {},
) {
    val uiState = viewModel.uiState

    LaunchedEffect(recipeId) {
        viewModel.onAction(PublicationAction.OnLoadRecipe(recipeId))
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when {
            uiState.isLoading -> CircularProgressIndicator()
            uiState.errorMessage != null -> Text(
                text = uiState.errorMessage,
                color = MaterialTheme.colorScheme.error
            )
            uiState.recipe != null -> {
                val recipe = uiState.recipe
                RecipeDetailLayout(
                    isEditable = false,
                    name = recipe.name,
                    imageModel = rememberImage(recipe.imageUrl),
                    author = recipe.author,
                    published = recipe.published,
                    rating = recipe.rating ?: 0.0,
                    tags = recipe.tags,
                    description = recipe.description.orEmpty(),
                    ingredients = recipe.ingredients,
                    onHomeClick = onNavigateToHome,
                    // Ponemos visible boton de guardar solo si la receta no es del usuario
                    // que ha iniciado sesion
                    bottomActions = {
                        if (!uiState.isOwnRecipe) {
                            Button(
                                onClick = {viewModel.onAction(PublicationAction.OnToggleSaved)},
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = AppColors.buttonPrimary,
                                    contentColor = AppColors.textPrimary
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                // Cambiamos el texto en funcion de si esta guardada la receta o no
                                Text(
                                    if (uiState.isSaved) "Quitar de guardados"
                                    else "Guardar receta"
                                )
                            }
                        }
                        // Boton para volver atras
                        if (showBackButton) {
                            OutlinedButton(
                                onClick = {
                                    viewModel.onAction(PublicationAction.OnClosePublication)
                                    onNavigateBack()
                                },
                                modifier = Modifier.fillMaxWidth()
                            ){
                                Text("Volver")
                            }
                        }
                    }
                )
            }
        }
    }
}
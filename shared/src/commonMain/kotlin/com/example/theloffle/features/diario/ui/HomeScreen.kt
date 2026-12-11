package com.example.theloffle.features.diario.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.theloffle.core.UI_System.components.Header
import com.example.theloffle.core.UI_System.theme.AppColors
import com.example.theloffle.features.diario.domain.model.FoodPages
import com.example.theloffle.features.diario.presentation.HomeAction
import com.example.theloffle.features.diario.presentation.HomeUiState
import com.example.theloffle.features.diario.presentation.HomeViewModel
import com.example.theloffle.features.diario.presentation.components.RegisterBlock
import com.example.theloffle.features.diario.presentation.components.ScrollBlock
import org.jetbrains.compose.resources.stringResource
import theloffle.shared.generated.resources.Res
import theloffle.shared.generated.resources.meal_register_create_recipe
import theloffle.shared.generated.resources.meal_register_from_lists
import theloffle.shared.generated.resources.meal_register_title
import theloffle.shared.generated.resources.settings_about

@Composable
fun HomeScreenRoot(
    viewModel: HomeViewModel,
    onNavigateToSelectRecipe: (FoodPages) -> Unit = {},
    onNavigateToCreateRecipe: (FoodPages) -> Unit = {},
    onPublicationClick: (Int) -> Unit = {},                     //Lo mismo que Recipe pero como recipe.publish = true
    onUserClick: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    HomeScreen(
        uiState = uiState,
        onAction = { action ->
            when (action) {
                is HomeAction.OnNavigateToSelectRecipe -> onNavigateToSelectRecipe(action.meal)
                is HomeAction.OnNavigateToCreateRecipe -> onNavigateToCreateRecipe(action.meal)
                is HomeAction.OnPublicationClick -> onPublicationClick(action.recipeId)
                is HomeAction.OnUserClick -> onUserClick(action.username)
                else -> viewModel.onAction(action)
            }
        },
        modifier = modifier
    )
}
/*
* Esta es la pantalla principal de la app en la que queremos mostrar los siguientes elementos:
* 1. Logo de la App sin action para volver a HomeScreen
* 2. RegisterBlock: aqui es donde podremos crear o escoger una receta para una comida
* 3. ScrollBlock: aqui mostraremos las publicaciones mas recientes y recomendados para el usuario
* 4. NavigationBar: se vera este bar en esta pantalla como esta definido en App.kt
* 5. mealForBottomSheet: esta es la mini-pantalla que saldria en caso de que se le de a alguno de los registerBlock
* */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreen(
    uiState: HomeUiState,
    onAction: (HomeAction) -> Unit,
    modifier: Modifier = Modifier
) {
    var mealForBottomSheet by remember { mutableStateOf<FoodPages?>(null) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            /*
            * Dependiendo del widht del dispositivo mostraremos el logo y el registerblock en una unica fila o en distintas
            * El if seria para pantallas de portatil/pc
            * El else ya seria para dispositivos con un width mas reducido -> moviles/tablets...
            * En ambos se muestra la misma informacion pero con una diferencia
            *       - If: unica fila : row + registerBlock
            *       - Else: dos filas: row y registerBlock
            * y luego el scrollBlock
            */
            if (maxWidth >= 600.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Header()
                    }
                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        RegisterBlock(
                            registeredMeals = uiState.registeredMeals,
                            onRegisterMealClick = { foodPage ->
                                mealForBottomSheet = foodPage
                                onAction(HomeAction.OnMealSelected(foodPage))
                            },
                            onRegisteredMealClick = { recipeId ->
                                onAction(HomeAction.OnPublicationClick(recipeId))
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Header()
                    RegisterBlock(
                        registeredMeals = uiState.registeredMeals,
                        onRegisterMealClick = { foodPage ->
                            mealForBottomSheet = foodPage
                            onAction(HomeAction.OnMealSelected(foodPage))
                        },
                        onRegisteredMealClick = { recipeId ->
                            onAction(HomeAction.OnPublicationClick(recipeId))
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
        ScrollBlock(
            recipes = uiState.feedRecipes,
            onPublicationClick = { recipeId -> onAction(HomeAction.OnPublicationClick(recipeId)) },
            onUserClick = { username -> onAction(HomeAction.OnUserClick(username)) },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        )
    }

    mealForBottomSheet?.let { selectedFoodPage ->
        ModalBottomSheet(
            onDismissRequest = { mealForBottomSheet = null },
            containerColor = AppColors.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = stringResource(Res.string.meal_register_title),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.textPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Button(
                    onClick = {
                        mealForBottomSheet = null
                        onAction(HomeAction.OnNavigateToSelectRecipe(selectedFoodPage))
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppColors.buttonPrimary,
                        contentColor = AppColors.textPrimary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text(stringResource(Res.string.meal_register_from_lists), fontWeight = FontWeight.SemiBold)
                }
                OutlinedButton(
                    onClick = {
                        mealForBottomSheet = null
                        onAction(HomeAction.OnNavigateToCreateRecipe(selectedFoodPage))
                    },
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = AppColors.textPrimary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text(stringResource(Res.string.meal_register_create_recipe), fontWeight = FontWeight.SemiBold)
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

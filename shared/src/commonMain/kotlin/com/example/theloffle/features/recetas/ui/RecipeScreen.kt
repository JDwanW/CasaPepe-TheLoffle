package com.example.theloffle.features.recetas.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.theloffle.core.UI_System.components.Header
import com.example.theloffle.core.UI_System.theme.AppColors
import com.example.theloffle.features.recetas.domain.model.File
import com.example.theloffle.features.recetas.ui.components.rememberImage
import com.example.theloffle.features.recetas.presentation.RecipeAction
import com.example.theloffle.features.recetas.presentation.RecipeUiState
import com.example.theloffle.features.recetas.presentation.RecipeViewModel
import org.jetbrains.compose.resources.stringResource
import theloffle.shared.generated.resources.Res
import theloffle.shared.generated.resources.recipe_add_to_log
import theloffle.shared.generated.resources.recipe_cancel_logging
import theloffle.shared.generated.resources.recipe_category_empty
import theloffle.shared.generated.resources.recipe_no_image
import theloffle.shared.generated.resources.recipe_select_category
import theloffle.shared.generated.resources.recipe_tab_create
import theloffle.shared.generated.resources.recipe_tab_my_recipes
import theloffle.shared.generated.resources.recipe_tab_published
import theloffle.shared.generated.resources.recipe_tab_saved
import theloffle.shared.generated.resources.settings_about


@Composable
fun RecipeScreenRoot(
    viewModel: RecipeViewModel,
    isSelectionMode: Boolean = false,
    onRecipeClick: (Int) -> Unit = {},
    onConfirmSelection: (Int) -> Unit = {},
    onNavigateToCreateRecipe: () -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    RecipeScreen(
        uiState = uiState,
        isSelectionMode = isSelectionMode,
        onAction = { action ->
            when (action) {
                is RecipeAction.OnRecipeClick -> onRecipeClick(action.recipeId)
                is RecipeAction.OnConfirmSelection -> onConfirmSelection(action.recipeId)
                RecipeAction.OnNavigateBack -> onNavigateBack()
                else -> viewModel.onAction(action)
            }
        },
        onNavigateToCreateRecipe = onNavigateToCreateRecipe,
        onNavigateToHome = onNavigateToHome,
        modifier = modifier
    )
}
/*
* Esta es la pantalla del listado de recetas de la app en la que queremos mostrar los siguientes elementos:
* 1. Logo de la App con action para volver a HomeScreen
* 2. Opciones: tipos de recetas visibles y creacion de recetas
* 3. Filtros: aqui mostraremos todos los filtros que tiene la aplicacion
* 4. Recetas: aqui se mostraran:
*       - No hay filtro: se motraran recetas random
*       - Si hay filtro: se mostraran las recetas que tengan como minimos todos los filtros selecionados
* */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RecipeScreen(
    uiState: RecipeUiState,
    isSelectionMode: Boolean,
    onAction: (RecipeAction) -> Unit,
    onNavigateToCreateRecipe: () -> Unit,
    onNavigateToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Aqui asignamos las opciones que tiene receta
    val collections = remember(isSelectionMode) {
        if (isSelectionMode) {
            listOf(Res.string.recipe_tab_my_recipes,Res.string.recipe_tab_published,Res.string.recipe_tab_saved)
        } else {
            listOf(Res.string.recipe_tab_my_recipes,Res.string.recipe_tab_published,Res.string.recipe_tab_saved,Res.string.recipe_tab_create)
        }
    }
    var selectedCollectionIndex by remember { mutableStateOf(0) }
    var selectedRecipeId by remember { mutableStateOf<Int?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        // Si estamos seleccionando para registrar comida, bloqueamos el clic al Home
        Header(
            onHomeClick = if (isSelectionMode) null else onNavigateToHome
        )
        /*
        * Aqui se muestra en una unica row todas las opciones que tiene esta pantalla:
        * Tipos: Mis Recetas, Publicadas, Guardadas y Crear Receta
        * */
        SecondaryTabRow(
            selectedTabIndex = selectedCollectionIndex,
            modifier = Modifier.fillMaxWidth()
        ) {
            collections.forEachIndexed { index, title ->
                Tab(
                    selected = selectedCollectionIndex == index,
                    onClick = {
                        // Si es Crear Receta
                        if (!isSelectionMode && index == 3) {
                            onNavigateToCreateRecipe()
                        } else if (selectedCollectionIndex != index) {
                            selectedCollectionIndex = index
                            selectedRecipeId = null
                            onAction(RecipeAction.OnSelectCollection(index))
                        }
                    },
                    selectedContentColor = AppColors.textPrimary,
                    unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    text = { Text(text = stringResource(title), fontSize = 12.sp, fontWeight = FontWeight.SemiBold) }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        /*
        * Aqui se muestra el listado de filtros que proporcionamos al usuario
        *  */
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 4.dp)
        ) {
            items(uiState.filters) { filterName ->
                val thisFile = remember(filterName) { File(name = filterName, filter = setOf(filterName)) }
                val isSelected = filterName in uiState.selectedFilters
                FilterChip(
                    selected = isSelected,
                    enabled = !isSelected,
                    onClick = {
                        onAction(RecipeAction.OnToggleFilter(filterName))
                        onAction(RecipeAction.OnSelectFile(thisFile))
                    },
                    label = { Text(filterName) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        /*
        * Aqui se muestra el listado de recetas:
        * Nada si no tienes ninguna receta en esa opcion(Mis Recetas, Publicadas o Guardadas)
        *  */
        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            uiState.recipes.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (uiState.selectedFilters.isNotEmpty()) stringResource(Res.string.recipe_category_empty)
                        else stringResource(Res.string.recipe_select_category),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
            else -> {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 180.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(
                        items = uiState.recipes,
                        key = { recipe -> recipe.id }
                    ) { recipe ->
                        val isCardSelected = isSelectionMode && selectedRecipeId == recipe.id

                        Card(
                            modifier = Modifier
                                .height(140.dp)
                                .clickable {
                                    if (isSelectionMode) {
                                        selectedRecipeId = if (selectedRecipeId == recipe.id) null else recipe.id
                                    } else {
                                        onAction(RecipeAction.OnRecipeClick(recipe.id))
                                    }
                                },
                            border = if (isCardSelected) BorderStroke(3.dp, AppColors.buttonPrimary) else null,
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                        ) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                if (!recipe.imageUrl.isNullOrEmpty()) {
                                    AsyncImage(
                                        model = rememberImage(recipe.imageUrl),
                                        contentDescription = recipe.name,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                } else {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .background(MaterialTheme.colorScheme.primaryContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = stringResource(Res.string.recipe_no_image),
                                            textAlign = TextAlign.Center,
                                            autoSize = TextAutoSize.StepBased(
                                                minFontSize = 10.sp,
                                                maxFontSize = 24.sp
                                            )
                                        )
                                    }
                                }

                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.verticalGradient(
                                                colors = listOf(
                                                    Color.Transparent,
                                                    Color.Black.copy(alpha = 0.75f)
                                                )
                                            )
                                        )
                                )

                                Text(
                                    text = recipe.name,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .padding(10.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Botones inferiores exclusivos del modo selección (MealRegister)
        if (isSelectionMode) {
            Spacer(modifier = Modifier.height(12.dp))
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { selectedRecipeId?.let {onAction(RecipeAction.OnConfirmSelection(it))} },
                    enabled = selectedRecipeId != null,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppColors.buttonPrimary,
                        contentColor = AppColors.textPrimary
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(Res.string.recipe_add_to_log))
                }

                OutlinedButton(
                    onClick = {onAction(RecipeAction.OnNavigateBack)},
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(Res.string.recipe_cancel_logging))
                }
            }
        }
    }
}
package com.example.theloffle.features.buscador.ui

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import com.example.theloffle.features.recetas.ui.components.rememberImage
import com.example.theloffle.features.buscador.presentation.SearchAction
import com.example.theloffle.features.buscador.presentation.SearchUiState
import com.example.theloffle.features.buscador.presentation.SearchViewModel
import org.jetbrains.compose.resources.stringResource
import theloffle.shared.generated.resources.Res
import theloffle.shared.generated.resources.search_no_image
import theloffle.shared.generated.resources.search_no_recipes
import theloffle.shared.generated.resources.search_no_results
import theloffle.shared.generated.resources.search_username_placeholder


/*
* Aqui creamos
* */
@Composable
fun SearchScreenRoot(
    viewModel: SearchViewModel,
    onRecipeClick: (Int) -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    SearchScreen(
        uiState = uiState,
        onAction = { action ->
            when (action) {
                is SearchAction.OnRecipeClick -> onRecipeClick(action.recipeId)
                SearchAction.OnNavigateToHome -> onNavigateToHome()
                else -> viewModel.onAction(action)
            }
        },
        modifier = modifier
    )
}
/*
* Esta es la pantalla del buscador de la app en la que queremos mostrar los siguientes elementos:
* 1. Logo de la App con action para volver a HomeScreen
* 2. Buscador: aqui es donde podremos hacer una busqueda segun el texto que pongamos
* 3. Filtros: aqui mostraremos todos los filtros que tiene la aplicacion
* 4. Recetas: aqui se mostraran:
*       - No hay filtro: se motraran recetas random
*       - Si hay filtro: se mostraran las recetas que tengan como minimos todos los filtros selecionados
* */
@Composable
private fun SearchScreen(
    uiState: SearchUiState,
    onAction: (SearchAction) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        // Se le pasa onHomeClick permitiendole el onClick para usar el logo como route a HomeScreen
        Header(
            onHomeClick = { onAction(SearchAction.OnNavigateToHome) }
        )
        // Se crea aqui la barra del buscador
        OutlinedTextField(
            value = uiState.searchQuery,
            onValueChange = { onAction(SearchAction.OnSearchQueryChange(it)) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(Res.string.search_username_placeholder)) },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface
            )
        )
        // Se crea aqui el scrollBar para los filtros
        Spacer(modifier = Modifier.height(12.dp))
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 4.dp)
        ) {
            items(uiState.filters) { filterName ->
                val isSelected = filterName in uiState.selectedFilters
                FilterChip(
                    selected = isSelected,
                    // TODO: se debe modificar la funcion en RecipeViewModel para que la busqueda sea por
                    //  nota de valoracion de la publicacion.
                    //  Creo que idealmente seria crear una nueva funcion para mantener esta
                    onClick = { onAction(SearchAction.OnToggleFilter(filterName)) },
                    label = { Text(filterName) }
                )
            }
        }
        // Se muestra aqui los resultados de la busqueda
        Spacer(modifier = Modifier.height(16.dp))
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
                        text = stringResource(
                            if (uiState.searchQuery.isNotEmpty() || uiState.selectedFilters.isNotEmpty()) {
                                Res.string.search_no_results
                            } else {
                                Res.string.search_no_recipes
                            }
                        ),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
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
                        Card(
                            modifier = Modifier
                                .height(140.dp)
                                .clickable { onAction(SearchAction.OnRecipeClick(recipe.id)) },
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
                                            .background(MaterialTheme.colorScheme.primaryContainer)
                                    ){
                                        Text(
                                            text = stringResource(Res.string.search_no_image),
                                            textAlign = TextAlign.Center,
                                            autoSize = TextAutoSize.StepBased(
                                                minFontSize = 10.sp,
                                                maxFontSize = 24.sp
                                            )
                                        )
                                    }
                                }
                                // Overlay degradado para mejorar lectura del texto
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
    }
}
package com.example.theloffle.features.recetas.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.theloffle.core.UI_System.components.Header
import com.example.theloffle.core.UI_System.theme.AppColors
import org.jetbrains.compose.resources.stringResource
import theloffle.shared.generated.resources.Res
import theloffle.shared.generated.resources.recipe_add_category
import theloffle.shared.generated.resources.recipe_add_photo
import theloffle.shared.generated.resources.recipe_author_label
import theloffle.shared.generated.resources.recipe_author_unknown
import theloffle.shared.generated.resources.recipe_author_you
import theloffle.shared.generated.resources.recipe_description_hint
import theloffle.shared.generated.resources.recipe_description_title
import theloffle.shared.generated.resources.recipe_ingredients_hint
import theloffle.shared.generated.resources.recipe_ingredients_title
import theloffle.shared.generated.resources.recipe_name_hint
import theloffle.shared.generated.resources.recipe_no_description
import theloffle.shared.generated.resources.recipe_no_image
import theloffle.shared.generated.resources.recipe_no_ingredients
import theloffle.shared.generated.resources.recipe_no_more_filters
import theloffle.shared.generated.resources.recipe_no_more_ingredients
import theloffle.shared.generated.resources.recipe_select_ingredient
import theloffle.shared.generated.resources.recipe_status_draft
import theloffle.shared.generated.resources.recipe_status_unpublished
import theloffle.shared.generated.resources.settings_about

/*
* Esta es la pantalla compartida tanto para publicacion como creacion de recetas de la app en la que queremos mostrar los siguientes elementos:
* 1. Logo de la App con action para volver a HomeScreen
* 2. Contenido: aqui depende si entramos como readers o writers:
*   Readers/Publicacion: se mostraria la informacion de la receta
*   Writers/Creacion: se daria las opciones de rellenar la informacion de la receta
* Informacion de la receta:
* 1. Nombre de la receta
* 2. Foto de la receta
* 3. Autor de la receta y su valoracion(publicacion)
* 4. Filtros de la receta
* 5. Descripcion de la receta
* 6. Ingredientes de la receta
* */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun RecipeDetailLayout(
    // boolean para saber si es publicationScreen o createRecipeScreen
    isEditable: Boolean,
    name: String,
    imageModel: Any?, // Puede ser String (imageUrl) o ByteArray (selectedImageBytes)
    author: String?,
    published: Boolean,
    rating: Double,
    tags: List<String>,
    description: String,
    ingredients: List<String>,
    // Callbacks exclusivos para create Recipe
    onNameChange: (String) -> Unit = {},
    onPickImageClick: () -> Unit = {},
    availableTags: List<String> = emptyList(),
    onAddTag: (String) -> Unit = {},
    onRemoveTag: (String) -> Unit = {},
    availableIngredients: List<String> = emptyList(),
    onAddIngredient: (String) -> Unit = {},
    onRemoveIngredient: (String) -> Unit = {},
    onDescriptionChange: (String) -> Unit = {},
    onHomeClick: (() -> Unit)? = null,
    bottomActions: (@Composable () -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var filtersExpanded by remember { mutableStateOf(false) }
    var ingredientsExpanded by remember { mutableStateOf(false) }

    val remainingTags = remember(availableTags, tags) {
        availableTags.filter { it !in tags }
    }
    val remainingIngredients = remember(availableIngredients, ingredients) {
        availableIngredients.filter { it !in ingredients }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Header(onHomeClick = onHomeClick)

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 1. TÍTULO DE LA RECETA
            if (isEditable) {
                OutlinedTextField(
                    value = name,
                    onValueChange = onNameChange,
                    placeholder = {
                        Text(
                            stringResource(Res.string.recipe_name_hint),
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                    },
                    textStyle = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = AppColors.textPrimary
                    ),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AppColors.textPrimary,
                        unfocusedBorderColor = AppColors.buttonPrimary
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                Text(
                    text = name,
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = AppColors.textPrimary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // 2. IMAGEN DE LA RECETA
            Box(
                modifier = Modifier
                    .width(450.dp)
                    .height(220.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        if (isEditable) AppColors.buttonPrimary.copy(alpha = 0.45f)
                        else MaterialTheme.colorScheme.primaryContainer
                    )
                    .then(if (isEditable) Modifier.clickable { onPickImageClick() } else Modifier),
                contentAlignment = Alignment.Center
            ) {
                if (imageModel != null && imageModel.toString().isNotEmpty()) {
                    AsyncImage(
                        model = imageModel,
                        contentDescription = name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Text(
                        text = if (isEditable) stringResource(Res.string.recipe_add_photo) else stringResource(Res.string.recipe_no_image),
                        color = AppColors.textPrimary,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center,
                        autoSize = TextAutoSize.StepBased(minFontSize = 12.sp, maxFontSize = 20.sp),
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            // 3. AUTOR Y ESTADO / VALORACIÓN
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(
                        Res.string.recipe_author_label,
                        author?.ifBlank { stringResource(Res.string.recipe_author_you) }
                            ?: stringResource(Res.string.recipe_author_unknown)
                    ),
                    style = MaterialTheme.typography.titleMedium,
                    color = AppColors.textPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = when {
                        isEditable -> stringResource(Res.string.recipe_status_draft)
                        published -> "★ $rating"
                        else -> stringResource(Res.string.recipe_status_unpublished)
                    },
                    modifier = Modifier
                        .background(color = AppColors.buttonPrimary, shape = RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    color = AppColors.textPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }

            // 4. FILTROS / ETIQUETAS
            if (isEditable) {
                ExposedDropdownMenuBox(
                    expanded = filtersExpanded,
                    onExpandedChange = { filtersExpanded = !filtersExpanded },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = "",
                        onValueChange = {},
                        readOnly = true,
                        label = { stringResource(Res.string.recipe_add_category) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = filtersExpanded) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = filtersExpanded,
                        onDismissRequest = { filtersExpanded = false }
                    ) {
                        if (remainingTags.isEmpty()) {
                            DropdownMenuItem(
                                text = { stringResource(Res.string.recipe_no_more_filters) },
                                onClick = { filtersExpanded = false }
                            )
                        } else {
                            remainingTags.forEach { filter ->
                                DropdownMenuItem(
                                    text = { Text(filter) },
                                    onClick = {
                                        onAddTag(filter)
                                        filtersExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }

            if (tags.isNotEmpty()) {
                if (isEditable) {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        tags.forEach { tag ->
                            InputChip(
                                selected = true,
                                onClick = { onRemoveTag(tag) },
                                label = { Text("#$tag  ✕", fontWeight = FontWeight.SemiBold) },
                                colors = InputChipDefaults.inputChipColors(
                                    selectedContainerColor = AppColors.buttonPrimary,
                                    selectedLabelColor = AppColors.textPrimary
                                ),
                                border = null
                            )
                        }
                    }
                } else {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        items(tags) { tag ->
                            Box(
                                modifier = Modifier
                                    .background(color = AppColors.buttonPrimary, shape = RoundedCornerShape(16.dp))
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = "#$tag",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = AppColors.textPrimary
                                )
                            }
                        }
                    }
                }
            }

            // 5. TARJETA VERDE DE DESCRIPCIÓN (misma estética que PublicationScreen)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppColors.buttonPrimary)
                    .padding(14.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = stringResource(Res.string.recipe_description_title),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.textPrimary,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                    if (isEditable) {
                        BasicTextField(
                            value = description,
                            onValueChange = onDescriptionChange,
                            textStyle = MaterialTheme.typography.bodyMedium.copy(
                                color = AppColors.textPrimary,
                                lineHeight = 18.sp
                            ),
                            modifier = Modifier.fillMaxWidth(),
                            decorationBox = { innerTextField ->
                                if (description.isEmpty()) {
                                    Text(
                                        text = stringResource(Res.string.recipe_description_hint),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = AppColors.textPrimary.copy(alpha = 0.6f)
                                    )
                                }
                                innerTextField()
                            }
                        )
                    } else {
                        Text(
                            text = description.takeIf { it.isNotBlank() } ?: stringResource(Res.string.recipe_no_description),
                            style = MaterialTheme.typography.bodyMedium,
                            color = AppColors.textPrimary,
                            lineHeight = 18.sp
                        )
                    }
                }
            }

            // 6. TARJETA VERDE DE INGREDIENTES (misma estética que PublicationScreen)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppColors.buttonPrimary)
                    .padding(14.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(Res.string.recipe_ingredients_title),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.textPrimary
                    )

                    if (isEditable) {
                        ExposedDropdownMenuBox(
                            expanded = ingredientsExpanded,
                            onExpandedChange = { ingredientsExpanded = !ingredientsExpanded },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            OutlinedTextField(
                                value = "",
                                onValueChange = {},
                                readOnly = true,
                                placeholder = { stringResource(Res.string.recipe_select_ingredient) },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = ingredientsExpanded) },
                                shape = RoundedCornerShape(10.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    unfocusedContainerColor = Color.White.copy(alpha = 0.65f),
                                    focusedContainerColor = Color.White.copy(alpha = 0.85f)
                                ),
                                modifier = Modifier
                                    .menuAnchor()
                                    .fillMaxWidth()
                            )
                            ExposedDropdownMenu(
                                expanded = ingredientsExpanded,
                                onDismissRequest = { ingredientsExpanded = false }
                            ) {
                                if (remainingIngredients.isEmpty()) {
                                    DropdownMenuItem(
                                        text = { stringResource(Res.string.recipe_no_more_ingredients) },
                                        onClick = { ingredientsExpanded = false }
                                    )
                                } else {
                                    remainingIngredients.forEach { ingredient ->
                                        DropdownMenuItem(
                                            text = { Text(ingredient) },
                                            onClick = {
                                                onAddIngredient(ingredient)
                                                ingredientsExpanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (ingredients.isEmpty()) {
                        Text(
                            text = if (isEditable) stringResource(Res.string.recipe_ingredients_hint) else stringResource(Res.string.recipe_no_ingredients),
                            style = MaterialTheme.typography.bodySmall,
                            color = AppColors.textPrimary.copy(alpha = 0.75f)
                        )
                    } else {
                        ingredients.forEach { ingredient ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "• $ingredient",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = AppColors.textPrimary,
                                    modifier = Modifier.weight(1f)
                                )
                                if (isEditable) {
                                    Text(
                                        text = "✕",
                                        color = MaterialTheme.colorScheme.error,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier
                                            .clickable { onRemoveIngredient(ingredient) }
                                            .padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 7. BOTONES INFERIORES (solo en CreateRecipeScreen)
        bottomActions?.invoke()
    }
}
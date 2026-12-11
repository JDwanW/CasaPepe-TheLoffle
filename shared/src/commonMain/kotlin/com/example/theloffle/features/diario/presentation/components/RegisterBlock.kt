package com.example.theloffle.features.diario.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.example.theloffle.core.UI_System.theme.AppColors
import com.example.theloffle.features.diario.domain.model.FoodPages
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import theloffle.shared.generated.resources.Res
import theloffle.shared.generated.resources.breakfast
import theloffle.shared.generated.resources.dinner
import theloffle.shared.generated.resources.lunch
import theloffle.shared.generated.resources.snack

/*
* Aqui creamos el RegisterBlock:
* Lo que hacemos es crear X botones donde X lo determina la variable val meals,
* depende de cuantas comidas metamos en esa lista
* */
@Composable
fun RegisterBlock(
    registeredMeals: Map<FoodPages, Int>,
    onRegisterMealClick: (FoodPages) -> Unit,
    onRegisteredMealClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val meals = listOf(
        Triple(FoodPages.BREAKFAST, "Desayuno", Res.drawable.breakfast),
        Triple(FoodPages.SNACK1, "Merienda 1", Res.drawable.snack),
        Triple(FoodPages.LUNCH, "Comida", Res.drawable.lunch),
        Triple(FoodPages.SNACK2, "Merienda 2", Res.drawable.snack),
        Triple(FoodPages.DINNER, "Cena", Res.drawable.dinner)
    )
    BoxWithConstraints(
        modifier = modifier
            .background(Color.Transparent, RoundedCornerShape(10.dp))
            .navigationBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        val spacing = 10.dp
        val totalSpacing = spacing * (meals.size - 1)
        val buttonSize = ((maxWidth - totalSpacing) / meals.size).coerceIn(44.dp, 60.dp)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(spacing, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            meals.forEach { (typeMeal, text, image) ->
                val registeredRecipeId = registeredMeals[typeMeal]
                val isDone = registeredRecipeId != null

                CreateRegisterButton(
                    modifier = Modifier.size(buttonSize),
                    text = text,
                    image = image,
                    isDone = isDone,
                    onClick = {
                        if (registeredRecipeId != null) {
                            onRegisteredMealClick(registeredRecipeId)
                        } else {
                            onRegisterMealClick(typeMeal)
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun CreateRegisterButton(
    modifier: Modifier = Modifier,
    text: String,
    image: DrawableResource,
    isDone: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isDone) AppColors.foodDone else AppColors.foodMissed
        )
    ) {
        Image(
            painter = painterResource(image),
            contentDescription = text,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        )
    }
}
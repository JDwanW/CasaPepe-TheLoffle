package com.example.theloffle.features.configuración.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.theloffle.core.UI_System.theme.AppColors
import org.jetbrains.compose.resources.painterResource
import theloffle.shared.generated.resources.Res
import theloffle.shared.generated.resources.arrow_back





@Composable
fun AboutScreen(
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
    ) {

        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(Res.drawable.arrow_back),
                contentDescription = "Volver",
                modifier = Modifier
                    .size(40.dp)
                    .clickable { onBackClick() },
                tint = Color.Black
            )

            Spacer(modifier = Modifier.width(20.dp))

            Text(
                text = "Acerca de TheLöffel",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        // App-Name
        Text(
            text = "TheLöffel",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.buttonSecondary
        )

        Text(
            text = "Versión 1.0",
            fontSize = 13.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Geschichte
        Text(
            text = "Nuestra historia",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "TheLöffel nació con una idea sencilla: " +
                    "hacer que cocinar sea más fácil, divertido " +
                    "y accesible para todos.",
            fontSize = 15.sp,
            lineHeight = 24.sp,
            color = AppColors.settingsGray
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Queremos ayudarte a descubrir nuevas " +
                    "recetas, encontrar inspiración en la cocina " +
                    "y disfrutar preparando tus platos favoritos.",
            fontSize = 15.sp,
            lineHeight = 24.sp,
            color = AppColors.settingsGray
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Abschlusstext
        Text(
            text = "Hecho con ♥ y pasión por la cocina.",
            fontSize = 13.sp,
            color = AppColors.settingsGray
        )
    }
}

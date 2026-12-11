package com.example.theloffle.features.configuración.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import org.jetbrains.compose.resources.stringResource
import theloffle.shared.generated.resources.Res
import theloffle.shared.generated.resources.about_app_name
import theloffle.shared.generated.resources.about_footer
import theloffle.shared.generated.resources.about_history_text_1
import theloffle.shared.generated.resources.about_history_text_2
import theloffle.shared.generated.resources.about_history_title
import theloffle.shared.generated.resources.about_title
import theloffle.shared.generated.resources.about_version
import theloffle.shared.generated.resources.arrow_back
import theloffle.shared.generated.resources.settings_about
import theloffle.shared.generated.resources.settings_change_password
import theloffle.shared.generated.resources.settings_title


@Composable
fun AboutScreen(
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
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
                tint = AppColors.settingsGray
            )

            Spacer(modifier = Modifier.width(20.dp))

            Text(
                text = stringResource(Res.string.about_title),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        // App-Name
        Text(
            text = stringResource(Res.string.about_app_name),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.buttonSecondary
        )

        Text(
            text = stringResource(Res.string.about_version),
            fontSize = 13.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(40.dp))

        // historia de TheLöffel
        Text(
            text = stringResource(Res.string.about_history_title),
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(14.dp))

        // historia de theLöffel texto1
        Text(
            text = stringResource(Res.string.about_history_text_1),
            fontSize = 15.sp,
            lineHeight = 24.sp,
            color = AppColors.settingsGray
        )

        Spacer(modifier = Modifier.height(20.dp))

        // historia de theLöffel texto2
        Text(
            text = stringResource(Res.string.about_history_text_2),
            fontSize = 15.sp,
            lineHeight = 24.sp,
            color = AppColors.settingsGray
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Abschlusstext
        Text(
            text = stringResource(Res.string.about_footer),
            fontSize = 13.sp,
            color = AppColors.settingsGray
        )
    }
}

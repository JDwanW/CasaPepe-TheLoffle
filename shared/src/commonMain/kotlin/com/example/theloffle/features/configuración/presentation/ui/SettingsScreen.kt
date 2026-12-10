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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.theloffle.core.UI_System.theme.AppColors
import com.example.theloffle.core.UI_System.theme.ThemeMode
//for the icons
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import theloffle.shared.generated.resources.Res
import theloffle.shared.generated.resources.arrow_back
import theloffle.shared.generated.resources.arrow_right
import theloffle.shared.generated.resources.profile_unfilled
//String for the text
import org.jetbrains.compose.resources.stringResource
import theloffle.shared.generated.resources.icon_appearance
import theloffle.shared.generated.resources.icon_delete
import theloffle.shared.generated.resources.icon_end_session
import theloffle.shared.generated.resources.icon_info
import theloffle.shared.generated.resources.icon_language
import theloffle.shared.generated.resources.icon_notification
import theloffle.shared.generated.resources.icon_password
import theloffle.shared.generated.resources.icon_privacy
import theloffle.shared.generated.resources.icon_show_data
import theloffle.shared.generated.resources.settings_about
import theloffle.shared.generated.resources.settings_about_subtitle
import theloffle.shared.generated.resources.settings_account_section
import theloffle.shared.generated.resources.settings_appearance
import theloffle.shared.generated.resources.settings_appearance_subtitle
import theloffle.shared.generated.resources.settings_back
import theloffle.shared.generated.resources.settings_change_password
import theloffle.shared.generated.resources.settings_change_password_subtitle
import theloffle.shared.generated.resources.settings_delete_account
import theloffle.shared.generated.resources.settings_information_section
import theloffle.shared.generated.resources.settings_language
import theloffle.shared.generated.resources.settings_language_subtitle
import theloffle.shared.generated.resources.settings_logout
import theloffle.shared.generated.resources.settings_notifications
import theloffle.shared.generated.resources.settings_notifications_subtitle
import theloffle.shared.generated.resources.settings_personal_data
import theloffle.shared.generated.resources.settings_personal_data_subtitle
import theloffle.shared.generated.resources.settings_preferences_section
import theloffle.shared.generated.resources.settings_privacy
import theloffle.shared.generated.resources.settings_privacy_subtitle
import theloffle.shared.generated.resources.settings_title
import theloffle.shared.generated.resources.settings_version


@Composable
fun SettingsScreen(
    backClick : () -> Unit,
    onLogoutClick: () -> Unit,
    showDataPersonal : () -> Unit,
    changePassword : () -> Unit,
    onLanguageClick: (String) -> Unit,
    selectedThemeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit,
    onAboutClick: () -> Unit
) {

    var showLanguageDialog by remember {
        mutableStateOf(false)
    }
    var showAppearanceDialog by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
        .fillMaxSize()
        .statusBarsPadding()
        .padding(horizontal = 16.dp)
    )

    {
        //para el Icono a lado del la funcionalidad
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .padding(bottom = 20.dp),
        ) {
            Icon(
                painter = painterResource(Res.drawable.arrow_back),
                //no es visible, sin embargo lo traducimos para ser consistente
                contentDescription = stringResource(Res.string.settings_back),
                modifier = Modifier
                    .size(50.dp)
                    .clickable { backClick() },
                tint = AppColors.textPrimary
            )

            Spacer(Modifier.width(16.dp))

            Text(
                text = stringResource(Res.string.settings_title),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.textPrimary,
                modifier = Modifier.align(Alignment.Center)
            )

        }

        //aqui empieza la account section
        SettingsSection(stringResource(Res.string.settings_account_section))

        //para ver los datos personales
        SettingsItem(
            title = stringResource(Res.string.settings_personal_data),
            subtitle = stringResource(Res.string.settings_personal_data_subtitle),
            icon = Res.drawable.icon_show_data,
            onClick = { showDataPersonal() }
        )

        //para cambiar la contrasena
        SettingsItem(
            title = stringResource(Res.string.settings_change_password),
            subtitle = stringResource(Res.string.settings_change_password_subtitle),
            icon = Res.drawable.icon_password,
            onClick = { changePassword() }

            )

        //para ver settings de privacidad / private/public account
        SettingsItem(
            title = stringResource(Res.string.settings_privacy),
            subtitle = stringResource(Res.string.settings_privacy_subtitle),
            icon = Res.drawable.icon_privacy,
            onClick = { }
        )

        Spacer(Modifier.height(22.dp))

        //aqui empieza la section de preferencias
        SettingsSection(stringResource(Res.string.settings_preferences_section))

        //para cambiar la apariencia de la app
        SettingsItem(
            title = stringResource(Res.string.settings_appearance),
            subtitle = stringResource(Res.string.settings_appearance_subtitle),
            icon = Res.drawable.icon_appearance,
            onClick = { showAppearanceDialog = true }
        )

        if (showAppearanceDialog) {
            AppearanceDialog(
                selectedMode = selectedThemeMode,
                onDismiss = { showAppearanceDialog = false },
                onModeSelected = { mode ->
                    onThemeModeChange(mode)
                    showAppearanceDialog = false
                }
            )
        }

        //para cambiar el idioma de la applicación
        SettingsItem(
            title = stringResource(Res.string.settings_language),
            subtitle = stringResource(Res.string.settings_language_subtitle),
            icon = Res.drawable.icon_language,
            onClick = {
                showLanguageDialog = true
            }
        )

        if (showLanguageDialog) {
            LanguageDialog(
                onDismiss = {
                    showLanguageDialog = false
                },
                onLanguageSelected = { language ->
                    onLanguageClick(language)
                    showLanguageDialog = false
                }
            )
        }

        //para turn on/turn of notificaciónes
        SettingsItem(
            title = stringResource(Res.string.settings_notifications),
            subtitle = stringResource(Res.string.settings_notifications_subtitle),
            icon = Res.drawable.icon_notification,
            onClick = { }
        )

        Spacer(Modifier.height(22.dp))

        //aqui empizea la section de información sobre TheLöffel
        SettingsSection(stringResource(Res.string.settings_information_section))

        SettingsItem(
            title = stringResource(Res.string.settings_about),
            subtitle = stringResource(Res.string.settings_about_subtitle),
            icon = Res.drawable.icon_info,
            onClick = {onAboutClick()}
        )

        Spacer(Modifier.height(22.dp))
        HorizontalDivider(color = AppColors.settingsGray)
        Spacer(Modifier.height(12.dp))

        //Aqui vienen los botones para LogOut y delete account

        //Botón LotOut
        SettingsItem(
            title = stringResource(Res.string.settings_logout),
            icon = Res.drawable.icon_end_session,
            isDanger = true,
            showArrow = false,
            onClick = onLogoutClick
        )

        //Botón delete account
        SettingsItem(
            title = stringResource(Res.string.settings_delete_account),
            icon = Res.drawable.icon_delete,
            isDanger = true,
            showArrow = false,
            onClick = { }
        )

        Spacer(Modifier.height(28.dp))

        //para mostrar la versión de TheLoeffel
        Text(
            text = stringResource(Res.string.settings_version),
            color = Color.Gray,
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(24.dp))
    }

}


@Composable
fun SettingsSection(title: String) {
    Text(
        text = title,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = AppColors.textPrimary
    )
}


@Composable
private fun SettingsItem(
    title: String,
    icon: DrawableResource,
    onClick: () -> Unit,
    subtitle: String? = null,
    isDanger: Boolean = false,
    showArrow: Boolean = true
) {
    val foreground = if (isDanger) AppColors.settingsRed else AppColors.textPrimary

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .background(
                    if (isDanger) AppColors.settingsRedBackground
                    else AppColors.buttonPrimary,
                    RoundedCornerShape(12.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = foreground,
                modifier = Modifier.size(21.dp)
            )
        }

        Spacer(Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = foreground
            )

            subtitle?.let {
                Spacer(Modifier.height(3.dp))
                Text(
                    text = it,
                    fontSize = 12.sp,
                    color = AppColors.settingsGray
                )
            }
        }

        if (showArrow) {
            Icon(
                painter = painterResource(Res.drawable.arrow_right),
                contentDescription = null,
                tint = AppColors.settingsGray,
                modifier = Modifier.size(20.dp)
            )

        }
    }
}@Composable
private fun AppearanceDialog(
    selectedMode: ThemeMode,
    onDismiss: () -> Unit,
    onModeSelected: (ThemeMode) -> Unit
) {
    val options = listOf(
        ThemeMode.SYSTEM to "Sistema",
        ThemeMode.LIGHT to "Modo claro",
        ThemeMode.DARK to "Modo oscuro",
        ThemeMode.DALTONIC to "Modo daltónico (Okabe-Ito)"
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = "Apariencia") },
        text = {
            Column {
                options.forEach { (mode, label) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onModeSelected(mode) }
                            .padding(vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selectedMode == mode,
                            onClick = { onModeSelected(mode) }
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(text = label, color = AppColors.textPrimary)
                    }
                }
            }
        },
        confirmButton = {},
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cerrar")
            }
        }
    )
}

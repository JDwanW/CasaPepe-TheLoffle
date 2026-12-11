package com.example.theloffle.features.configuración.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.theloffle.core.UI_System.theme.ThemeMode
import com.example.theloffle.features.configuración.presentation.model.SettingsViewModel

@Composable
fun SettingsScreenRoot(
    viewModel: SettingsViewModel,
    onBackClick: () -> Unit,
    onNavigateToPersonalData: () -> Unit,
    onLanguageClick: (String) -> Unit,
    changePasswordClick: () -> Unit,
    selectedThemeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit,
    onAboutClick: () -> Unit,
) {
    SettingsScreen(
        backClick = onBackClick,
        onLogoutClick = {
            viewModel.logout()
        },
        showDataPersonal = onNavigateToPersonalData,
        changePassword = changePasswordClick,
        onLanguageClick = onLanguageClick,
        selectedThemeMode = selectedThemeMode,
        onThemeModeChange = onThemeModeChange,
        onAboutClick = onAboutClick
    )
}

@Composable
fun PersonalDataScreenRoot(
    viewModel: SettingsViewModel,
    onBackClick: () -> Unit
) {
    val uiState by viewModel.personalDataUiState.collectAsState()

    LaunchedEffect(viewModel) {
        viewModel.loadPersonalData()
    }

    PersonalDataScreen(
        uiState = uiState,
        onBackClick = onBackClick
    )
}
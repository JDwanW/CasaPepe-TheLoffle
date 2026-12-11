package com.example.theloffle.core.UI_System.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK,
    DALTONIC
}

data class AppPalette(
    val foodDone: Color,
    val foodMissed: Color,
    val buttonPrimary: Color,
    val buttonSecondary: Color,
    val background: Color,
    val textPrimary: Color,
    val settingsRed: Color,
    val settingsGray: Color,
    val settingsRedBackground: Color,
    val settingsGrayBackground: Color,
)

object AppPalettes {
    val Light = AppPalette(
        foodDone = Color(0xFF7FC97F),
        foodMissed = Color(0xFFC97F8A),
        buttonPrimary = Color(0xFFB8E6A3),
        buttonSecondary = Color(0xFF3F7C59),
        background = Color.White,
        textPrimary = Color(0xFF234132),
        settingsRed = Color(0xFFD32F2F),
        settingsGray = Color.Gray,
        settingsRedBackground = Color(0xFFFFEBEE),
        settingsGrayBackground = Color(0xFFEEEEEE),
    )

    val Dark = AppPalette(
        foodDone = Color(0xFF66E06A),
        foodMissed = Color(0xFFFF5C6B),
        buttonPrimary = Color(0xFF7CFF4F),
        buttonSecondary = Color(0xFF2FA84F),
        background = Color(0xFF121212),
        textPrimary = Color(0xFFF5F5F5),
        settingsRed = Color(0xFFFF4D5A),
        settingsGray = Color(0xFFB3B3B3),
        settingsRedBackground = Color(0xFF3A1C20),
        settingsGrayBackground = Color(0xFF242424),
    )

    // Paleta accesible para daltonismo basada en Okabe-Ito (evita la confusión rojo/verde)
    val Daltonic = AppPalette(
        foodDone = Color(0xFF009E73),       // bluish green
        foodMissed = Color(0xFFD55E00),     // vermilion
        buttonPrimary = Color(0xFF56B4E9),  // sky blue
        buttonSecondary = Color(0xFFE69F00),// orange
        background = Color(0xFFFFFFFF),
        textPrimary = Color(0xFF1A1A1A),
        settingsRed = Color(0xFFD55E00),    // vermilion
        settingsGray = Color(0xFF7A7A7A),
        settingsRedBackground = Color(0xFFFBEADF),
        settingsGrayBackground = Color(0xFFF0F0F0),
    )

    fun forMode(mode: ThemeMode, isSystemDark: Boolean): AppPalette = when (mode) {
        ThemeMode.SYSTEM -> if (isSystemDark) Dark else Light
        ThemeMode.LIGHT -> Light
        ThemeMode.DARK -> Dark
        ThemeMode.DALTONIC -> Daltonic
    }
}

val LocalAppColors = staticCompositionLocalOf { AppPalettes.Light }
val LocalThemeMode = staticCompositionLocalOf { ThemeMode.SYSTEM }

object AppColors {
    val foodDone: Color @Composable get() = LocalAppColors.current.foodDone
    val foodMissed: Color @Composable get() = LocalAppColors.current.foodMissed
    val buttonPrimary: Color @Composable get() = LocalAppColors.current.buttonPrimary
    val buttonSecondary: Color @Composable get() = LocalAppColors.current.buttonSecondary
    val background: Color @Composable get() = LocalAppColors.current.background
    val textPrimary: Color @Composable get() = LocalAppColors.current.textPrimary
    val settingsRed: Color @Composable get() = LocalAppColors.current.settingsRed
    val settingsGray: Color @Composable get() = LocalAppColors.current.settingsGray
    val settingsRedBackground: Color @Composable get() = LocalAppColors.current.settingsRedBackground
    val settingsGrayBackground: Color @Composable get() = LocalAppColors.current.settingsGrayBackground
}

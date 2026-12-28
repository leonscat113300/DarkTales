package com.darktales.app.ui.theme

import androidx.compose.ui.graphics.Color

val Background = Color(0xFF0B0A0F)
val SurfaceDark = Color(0xFF15121C)
val CardDark = Color(0xFF1C1826)
val SecondaryBg = Color(0xFF12101A)
val TextPrimary = Color(0xFFE8E2F2)
val TextSecondary = Color(0xFF9C94AE)
val Accent = Color(0xFFB03A48)        // deep crimson
val AccentBright = Color(0xFFD96A6F)  // bright crimson
val Gold = Color(0xFFC9A86A)          // aged gold

data class DarkTalesPalette(
    val bg: Color = Background,
    val surface: Color = SurfaceDark,
    val card: Color = CardDark,
    val textPrimary: Color = TextPrimary,
    val textSecondary: Color = TextSecondary,
    val accent: Color = Accent,
    val accentBright: Color = AccentBright,
    val gold: Color = Gold,
    val detailScrim: Color = Color(0xAA0B0A0F)
)

val LightPalette = DarkTalesPalette(
    bg = Color(0xFFF4F1EA),
    surface = Color(0xFFEAE6DC),
    card = Color(0xFFE2DCCC),
    textPrimary = Color(0xFF26222E),
    textSecondary = Color(0xFF6B6377),
    accent = Color(0xFF8E2F3A),
    accentBright = Color(0xFFB04A50),
    gold = Color(0xFF9A7B3F),
    detailScrim = Color(0x55F4F1EA)
)

val LocalDarkTales = androidx.compose.runtime.staticCompositionLocalOf { DarkTalesPalette() }

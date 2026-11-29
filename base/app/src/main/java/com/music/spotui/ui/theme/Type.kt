package com.music.spotui.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import app.myspoti.engine.R

/**
 * UI typeface: SpotifyMix, the font supplied with Spotlight Music. Static cuts are
 * bundled for the weights the interface uses, and the same family is used by both
 * looks so one font is the app-wide default.
 */
private val ownSans = FontFamily(
    Font(R.font.spotify_mix_regular, FontWeight(400)),
    Font(R.font.spotify_mix_medium, FontWeight(500)),
    Font(R.font.spotify_mix_medium, FontWeight(600)),
    Font(R.font.spotify_mix_bold, FontWeight(700)),
    Font(R.font.spotify_mix_black, FontWeight(800)),
    Font(R.font.spotify_mix_black, FontWeight(900)),
)

/** The app's font: SpotifyMix, or the phone's system font when chosen in the settings (AppFontPref). */
val AppSans: FontFamily get() = if (com.music.spotui.data.preferences.AppFontPref.system) FontFamily.Default else ownSans

// Kept as an alias so existing references (Theme.kt etc.) don't break.
val Montserrat: FontFamily get() = AppSans

private fun typography(family: FontFamily): Typography {
    val base = TextStyle(fontFamily = family)
    val title = TextStyle(fontFamily = family, fontWeight = FontWeight.Bold)
    return Typography(
        displayLarge = title, displayMedium = title, displaySmall = title,
        headlineLarge = title, headlineMedium = title, headlineSmall = title,
        titleLarge = base.copy(fontWeight = FontWeight.Bold),
        titleMedium = base.copy(fontWeight = FontWeight.Bold),
        titleSmall = base.copy(fontWeight = FontWeight.Bold),
        bodyLarge = base.copy(fontSize = 16.sp, lineHeight = 24.sp),
        bodyMedium = base, bodySmall = base,
        labelLarge = base, labelMedium = base, labelSmall = base,
    )
}

private val ownTypography by lazy { typography(ownSans) }
private val systemTypography by lazy { typography(FontFamily.Default) }

val Typography: Typography get() = if (com.music.spotui.data.preferences.AppFontPref.system) systemTypography else ownTypography

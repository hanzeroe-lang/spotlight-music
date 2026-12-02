package com.music.spotui.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import app.myspoti.engine.R

/**
 * SpotifyMix is the font of the whole app. Every cut from the supplied font is
 * bundled, and each one is filed under the weight it was designed for so a
 * Light, Medium, Bold or Black request picks the right file instead of a
 * synthesized face. Italic cuts are registered for the weights that have them.
 */
val SpotifyMixFonts: FontFamily = FontFamily(
    Font(R.font.spotifymix_thin, FontWeight(100)),
    Font(R.font.spotifymix_thin, FontWeight(200)),
    Font(R.font.spotifymix_light, FontWeight(300)),
    Font(R.font.spotifymix_regular, FontWeight(400)),
    Font(R.font.spotifymix_medium, FontWeight(500)),
    Font(R.font.spotifymix_medium, FontWeight(600)),
    Font(R.font.spotifymix_bold, FontWeight(700)),
    Font(R.font.spotifymix_extrabold, FontWeight(800)),
    Font(R.font.spotifymix_black, FontWeight(900)),
    Font(R.font.spotifymix_thinitalic, FontWeight(100), FontStyle.Italic),
    Font(R.font.spotifymix_thinitalic, FontWeight(200), FontStyle.Italic),
    Font(R.font.spotifymix_lightitalic, FontWeight(300), FontStyle.Italic),
    Font(R.font.spotifymix_regularitalic, FontWeight(400), FontStyle.Italic),
    Font(R.font.spotifymix_mediumitalic, FontWeight(500), FontStyle.Italic),
    Font(R.font.spotifymix_mediumitalic, FontWeight(600), FontStyle.Italic),
    Font(R.font.spotifymix_bolditalic, FontWeight(700), FontStyle.Italic),
    Font(R.font.spotifymix_extrabolditalic, FontWeight(800), FontStyle.Italic),
    Font(R.font.spotifymix_blackitalic, FontWeight(900), FontStyle.Italic),
)

/** The app's font, in every look and on every screen. */
val AppSans: FontFamily get() = SpotifyMixFonts

// Kept as an alias so existing references (Theme.kt etc.) don't break.
val Montserrat: FontFamily get() = SpotifyMixFonts

private fun typography(family: FontFamily): Typography {
    val base = TextStyle(fontFamily = family)
    val title = TextStyle(fontFamily = family, fontWeight = FontWeight.Medium)
    return Typography(
        displayLarge = title, displayMedium = title, displaySmall = title,
        headlineLarge = title, headlineMedium = title, headlineSmall = title,
        titleLarge = base.copy(fontWeight = FontWeight.Medium),
        titleMedium = base.copy(fontWeight = FontWeight.Medium),
        titleSmall = base.copy(fontWeight = FontWeight.Medium),
        bodyLarge = base.copy(fontSize = 16.sp, lineHeight = 24.sp),
        bodyMedium = base, bodySmall = base,
        labelLarge = base, labelMedium = base, labelSmall = base,
    )
}

/** Material 3 typography, also on SpotifyMix, so every style carries the family. */
val Typography: Typography by lazy { typography(SpotifyMixFonts) }

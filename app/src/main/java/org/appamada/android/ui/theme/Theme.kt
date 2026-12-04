package org.appamada.android.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF2F6168),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFC4E9EE),
    onPrimaryContainer = Color(0xFF002024),
    secondary = Color(0xFF4B6267),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFCDE7EB),
    onSecondaryContainer = Color(0xFF051F23),
    tertiary = Color(0xFF5A5D7E),
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFF5FAFB),
    onBackground = Color(0xFF171D1E),
    surface = Color(0xFFF5FAFB),
    onSurface = Color(0xFF171D1E),
    surfaceVariant = Color(0xFFDAE4E6),
    onSurfaceVariant = Color(0xFF3F484A),
    outline = Color(0xFF6F797B),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFA5CDD3),
    onPrimary = Color(0xFF05363C),
    primaryContainer = Color(0xFF1F4D54),
    onPrimaryContainer = Color(0xFFC1E9EF),
    secondary = Color(0xFFB4CBD0),
    onSecondary = Color(0xFF1F3439),
    secondaryContainer = Color(0xFF354A4F),
    onSecondaryContainer = Color(0xFFD0E7EC),
    tertiary = Color(0xFFC4C4E9),
    onTertiary = Color(0xFF2D2F4D),
    background = Color(0xFF0E1415),
    onBackground = Color(0xFFDEE3E4),
    surface = Color(0xFF0E1415),
    onSurface = Color(0xFFDEE3E4),
    surfaceVariant = Color(0xFF3F484A),
    onSurfaceVariant = Color(0xFFBFC8CA),
    outline = Color(0xFF899295),
)

@Composable
fun AppamadaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}

package local.ak.mytodoapp.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

val DarkBackground = Color(0xFF121212)
val LightText = Color(0xFFEFEFEF)
val FabBlue = Color(0xFF30B5E2)

val backgroundColor = Color(0xFF282828)
val textColor = Color(0xFFEFEFEF)
val fabColor = Color(0xFF30B5E2)

private val DarkColorPalette = darkColorScheme(
    primary = Color(0xFF90CAF9),              // Light blue for headings
    onPrimary = Color(0xFF0D47A1),
    primaryContainer = Color(0xFF1C1C1E),     // Top app bar, cards
    onPrimaryContainer = Color.White,

    background = Color(0xFF121212),           // Entire screen background
    onBackground = Color.White,

    surface = Color(0xFF1C1C1E),              // Cards
    onSurface = Color.White,

    secondary = Color(0xFFB0BEC5),            // Muted gray-blue
    onSecondary = Color.White
)

package local.ak.mytodoapp.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF90CAF9),              // Light blue titles
    onPrimary = Color.Black,

    secondary = Color(0xFFB0BEC5),            // Muted gray-blue
    onSecondary = Color.White,

    background = Color(0xFF121212),           // Screen background
    onBackground = Color.White,

    surface = Color(0xFF1C1C1E),              // Card background
    onSurface = Color.White,

    primaryContainer = Color(0xFF1C1C1E),     // App bar & card background
    onPrimaryContainer = Color.White,

    tertiary = Color(0xFF64B5F6),
    onTertiary = Color.Black
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF1976D2),
    onPrimary = Color.White,

    secondary = Color(0xFF90CAF9),
    onSecondary = Color.Black,

    background = Color(0xFFF1F1F1),
    onBackground = Color.Black,

    surface = Color.White,
    onSurface = Color.Black,

    primaryContainer = Color.White,
    onPrimaryContainer = Color.Black,

    tertiary = Color(0xFF64B5F6),
    onTertiary = Color.Black
)

@Composable
fun MyToDoAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // 🔁 Disable to force your custom theme
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

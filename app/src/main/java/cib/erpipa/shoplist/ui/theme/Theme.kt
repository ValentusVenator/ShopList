package cib.erpipa.shoplist.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val Win97ColorScheme = lightColorScheme(
    primary = Win97Blue,
    onPrimary = Win97White,
    primaryContainer = Win97Blue,
    onPrimaryContainer = Win97White,
    secondary = Win97DarkGray,
    onSecondary = Win97Black,
    background = Win97Gray,
    onBackground = Win97Black,
    surface = Win97Gray,
    onSurface = Win97Black,
    surfaceVariant = Win97White,
    onSurfaceVariant = Win97Black,
    error = Win97Red,
    onError = Win97White
)

private val Win97Shapes = Shapes(
    extraSmall = RoundedCornerShape(0.dp),
    small = RoundedCornerShape(0.dp),
    medium = RoundedCornerShape(0.dp),
    large = RoundedCornerShape(0.dp),
    extraLarge = RoundedCornerShape(0.dp)
)

@Composable
fun ShopListTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    @Suppress("UNUSED_VARIABLE")
    val dt = darkTheme
    @Suppress("UNUSED_VARIABLE")
    val dc = dynamicColor

    MaterialTheme(
        colorScheme = Win97ColorScheme,
        typography = Typography,
        shapes = Win97Shapes,
        content = content
    )
}

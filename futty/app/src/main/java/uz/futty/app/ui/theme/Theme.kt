package uz.futty.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Mandarin = Color(0xFFFF8A1F)
val MandarinSoft = Color(0xFFFFF1E4)
val TextPrimary = Color(0xFF1C1C1E)
val TextSecondary = Color(0xFF8E8E93)
val Divider = Color(0xFFF0F0F2)
val Background = Color(0xFFFFFFFF)

private val FuttyColors = lightColorScheme(
    primary = Mandarin,
    onPrimary = Color.White,
    primaryContainer = MandarinSoft,
    onPrimaryContainer = TextPrimary,
    background = Background,
    surface = Background,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary,
    outlineVariant = Divider
)

@Composable
fun FuttyTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = FuttyColors, content = content)
}

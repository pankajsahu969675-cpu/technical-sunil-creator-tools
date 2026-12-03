package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColorScheme =
  lightColorScheme(
    primary = RoyalBlue,
    onPrimary = PureWhite,
    primaryContainer = SkyBlueSoft,
    onPrimaryContainer = DeepRoyalBlue,
    secondary = TealAccent,
    onSecondary = PureWhite,
    secondaryContainer = TealSoft,
    onSecondaryContainer = InkDark,
    tertiary = BrightAzure,
    onTertiary = PureWhite,
    tertiaryContainer = IceBlueSurface,
    onTertiaryContainer = DeepRoyalBlue,
    background = SoftGreyBg,
    onBackground = InkDark,
    surface = PureWhite,
    onSurface = InkDark,
    surfaceVariant = CoolGreySurface,
    onSurfaceVariant = SlateBody,
    outline = SlateBorder,
    outlineVariant = SlateBorder,
    error = ErrorRed,
    onError = PureWhite,
    errorContainer = ErrorSoft,
    onErrorContainer = ErrorRed,
  )

private val DarkColorScheme =
  darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DeepRoyalBlue,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = SkyBlueSoft,
    secondary = TealAccent,
    onSecondary = PureWhite,
    secondaryContainer = DarkSurfaceVariant,
    onSecondaryContainer = TealSoft,
    background = DarkBg,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkSurfaceVariant,
    error = ErrorRed,
    onError = PureWhite,
  )

val AppShapes =
  Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp),
  )

@Composable
fun TechnicalSunilTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    shapes = AppShapes,
    content = content,
  )
}

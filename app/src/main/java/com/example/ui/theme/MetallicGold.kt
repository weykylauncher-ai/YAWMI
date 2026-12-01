package com.example.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

@Immutable
data class YawmiMetallicPalette(
  val isDark: Boolean,
  val foilStops: List<Color>,
  val inkOnFoil: Color,
  val rimStops: List<Color>,
  val sheenStops: List<Color>,
  val hairlineGold: Color,
  val foilBrush: Brush,
  val horizontalFoilBrush: Brush,
  val rimBrush: Brush,
  val sheenBrush: Brush,
) {
  fun foilBrush(layoutDirection: LayoutDirection): Brush =
    directionalLinearBrush(colors = foilStops, layoutDirection = layoutDirection)

  fun horizontalFoilBrush(layoutDirection: LayoutDirection): Brush =
    directionalHorizontalBrush(colors = foilStops, layoutDirection = layoutDirection)

  fun rimBrush(layoutDirection: LayoutDirection): Brush =
    directionalLinearBrush(colors = rimStops, layoutDirection = layoutDirection)

  fun sheenBrush(layoutDirection: LayoutDirection): Brush =
    directionalLinearBrush(colors = sheenStops, layoutDirection = layoutDirection)
}

internal val YawmiMetallicFoilStops: List<Color> =
  listOf(
    GOLD_CHAMPAGNE,
    GOLD_BRIGHT,
    GOLD_BASE,
    GOLD_DEEP,
  )

internal val YawmiDarkRimStops: List<Color> =
  listOf(
    GOLD_CHAMPAGNE.copy(alpha = 0.72f),
    GOLD_BASE.copy(alpha = 0.42f),
    GOLD_DEEP.copy(alpha = 0.60f),
  )

internal val YawmiLightRimStops: List<Color> =
  listOf(
    GOLD_BRIGHT.copy(alpha = 0.60f),
    GOLD_BASE.copy(alpha = 0.45f),
    GOLD_ANTIQUE.copy(alpha = 0.55f),
  )

internal val YawmiDarkSheenStops: List<Color> =
  listOf(
    GOLD_CHAMPAGNE.copy(alpha = 0.10f),
    GOLD_BASE.copy(alpha = 0.04f),
    Color.Transparent,
    GOLD_DEEP.copy(alpha = 0.08f),
  )

internal val YawmiLightSheenStops: List<Color> =
  listOf(
    Color.White.copy(alpha = 0.65f),
    GOLD_CHAMPAGNE.copy(alpha = 0.18f),
    Color.Transparent,
    GOLD_BASE.copy(alpha = 0.08f),
  )

val YawmiDarkMetallicPalette =
  YawmiMetallicPalette(
    isDark = true,
    foilStops = YawmiMetallicFoilStops,
    inkOnFoil = GOLD_INK,
    rimStops = YawmiDarkRimStops,
    sheenStops = YawmiDarkSheenStops,
    hairlineGold = DarkBorderGoldSubtle,
    foilBrush = directionalLinearBrush(YawmiMetallicFoilStops, LayoutDirection.Ltr),
    horizontalFoilBrush = directionalHorizontalBrush(YawmiMetallicFoilStops, LayoutDirection.Ltr),
    rimBrush = directionalLinearBrush(YawmiDarkRimStops, LayoutDirection.Ltr),
    sheenBrush = directionalLinearBrush(YawmiDarkSheenStops, LayoutDirection.Ltr),
  )

val YawmiLightMetallicPalette =
  YawmiMetallicPalette(
    isDark = false,
    foilStops = YawmiMetallicFoilStops,
    inkOnFoil = GOLD_INK,
    rimStops = YawmiLightRimStops,
    sheenStops = YawmiLightSheenStops,
    hairlineGold = LightBorderGoldSubtle,
    foilBrush = directionalLinearBrush(YawmiMetallicFoilStops, LayoutDirection.Ltr),
    horizontalFoilBrush = directionalHorizontalBrush(YawmiMetallicFoilStops, LayoutDirection.Ltr),
    rimBrush = directionalLinearBrush(YawmiLightRimStops, LayoutDirection.Ltr),
    sheenBrush = directionalLinearBrush(YawmiLightSheenStops, LayoutDirection.Ltr),
  )

val LocalYawmiMetallicPalette = staticCompositionLocalOf { YawmiDarkMetallicPalette }

@Composable
fun rememberMetallicFoilBrush(): Brush {
  val palette = LocalYawmiMetallicPalette.current
  val layoutDirection = LocalLayoutDirection.current
  return palette.foilBrush(layoutDirection)
}

@Composable
fun rememberMetallicHorizontalFoilBrush(): Brush {
  val palette = LocalYawmiMetallicPalette.current
  val layoutDirection = LocalLayoutDirection.current
  return palette.horizontalFoilBrush(layoutDirection)
}

@Composable
fun rememberMetallicRimBrush(): Brush {
  val palette = LocalYawmiMetallicPalette.current
  val layoutDirection = LocalLayoutDirection.current
  return palette.rimBrush(layoutDirection)
}

@Composable
fun rememberMetallicSheenBrush(): Brush {
  val palette = LocalYawmiMetallicPalette.current
  val layoutDirection = LocalLayoutDirection.current
  return palette.sheenBrush(layoutDirection)
}

internal fun directionalLinearBrush(
  colors: List<Color>,
  layoutDirection: LayoutDirection,
): Brush =
  when (layoutDirection) {
    LayoutDirection.Ltr ->
      Brush.linearGradient(
        colors = colors,
        start = Offset(0f, 0f),
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
      )
    LayoutDirection.Rtl ->
      Brush.linearGradient(
        colors = colors,
        start = Offset(Float.POSITIVE_INFINITY, 0f),
        end = Offset(0f, Float.POSITIVE_INFINITY),
      )
  }

internal fun directionalHorizontalBrush(
  colors: List<Color>,
  layoutDirection: LayoutDirection,
): Brush =
  when (layoutDirection) {
    LayoutDirection.Ltr ->
      Brush.linearGradient(
        colors = colors,
        start = Offset(0f, 0f),
        end = Offset(Float.POSITIVE_INFINITY, 0f),
      )
    LayoutDirection.Rtl ->
      Brush.linearGradient(
        colors = colors,
        start = Offset(Float.POSITIVE_INFINITY, 0f),
        end = Offset(0f, 0f),
      )
  }

// =============================================================================
// Centralized Gradient & Surface Stop Tokens
// =============================================================================
internal object YawmiMetallicCardGradientTokens {
  val DarkGoldAccentedStops: List<Color> =
    listOf(
      DarkCardAccentedTop,
      DarkPrimaryContainer,
      DarkCardAccentedLower,
      DarkCardAccentedBottom,
    )

  val LightGoldAccentedStops: List<Color> =
    listOf(
      LightCardAccentedTop,
      LightTertiaryContainer,
      LightPrimaryContainer,
    )

  val DarkChipSelectedStops: List<Color> =
    listOf(
      DarkCardAccentedTop,
      DarkPrimaryContainer,
      DarkChipSelectedBottom,
    )

  val LightChipSelectedStops: List<Color> = LightGoldAccentedStops
}

internal object YawmiMetallicButtonGradientTokens {
  val PressedFoilStops: List<Color> =
    listOf(
      GOLD_BRIGHT,
      GOLD_BASE,
      GOLD_BASE,
      GOLD_DEEP,
    )
}

internal object YawmiMetallicProgressGradientTokens {
  val ActiveArcStops: List<Color> =
    listOf(
      GOLD_CHAMPAGNE,
      GOLD_BRIGHT,
      GOLD_BASE,
      GOLD_DEEP,
      GOLD_BASE,
    )
}

internal object YawmiGold24kStops {
  val HeroFoilColorStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to Gold24kDeepShadow,
      0.15f to Gold24kAntique,
      0.34f to Gold24kRich,
      0.56f to Gold24kPolished,
      0.76f to Gold24kChampagne,
      1.00f to Gold24kMidShadow,
    )

  val InteractiveFoilColorStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to Gold24kFoilBaseStart,
      0.15f to GOLD_DEEP,
      0.34f to Gold24kRich,
      0.56f to Gold24kPolished,
      0.78f to Gold24kChampagne,
      1.00f to Gold24kAntique,
    )

  val FabNormalFoilColorStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to Gold24kFoilBaseStart,
      0.15f to GOLD_DEEP,
      0.35f to Gold24kRich,
      0.56f to Gold24kPolished,
      0.78f to Gold24kChampagne,
      1.00f to Gold24kAntique,
    )

  val FabPressedFoilColorStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to Gold24kDeepShadow,
      0.18f to Gold24kAntique,
      0.42f to GOLD_DEEP,
      0.68f to Gold24kRich,
      0.88f to Gold24kAmber,
      1.00f to Gold24kDeepShadow,
    )

  val CompactTextFoilColorStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to Gold24kCompactStart,
      0.16f to Gold24kCompactAntique,
      0.36f to Gold24kWarmMid,
      0.58f to Gold24kBrightMid,
      0.80f to Gold24kChampagne,
      1.00f to Gold24kCompactEnd,
    )

  val CompactPressedFoilColorStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to Gold24kPressedStart,
      0.18f to Gold24kPressedAntique,
      0.42f to Gold24kRich,
      0.68f to Gold24kWarmMid,
      0.88f to Gold24kAmber,
      1.00f to Gold24kPressedStart,
    )

  val OuterDropLipColors: List<Color> = listOf(Gold24kAntique, Gold24kDropLipBottom)

  val PrimaryRimColorStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to Gold24kPrimaryRimLight,
      0.24f to Gold24kPolished,
      0.52f to Gold24kMidShadow,
      0.78f to Gold24kRich,
      1.00f to Gold24kChampagne,
    )
}

internal object YawmiOpaqueSurfaceTokens {
  val DarkProminentBaseStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to DarkObsidianProminent0,
      0.35f to DarkObsidianProminent1,
      0.72f to DarkObsidianProminent2,
      1.00f to DarkObsidianProminent3,
    )

  val DarkStandardBaseStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to DarkObsidianStandard0,
      0.38f to DarkObsidianStandard1,
      0.75f to DarkObsidianStandard2,
      1.00f to DarkObsidianStandard3,
    )

  val DarkMetricBaseStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to DarkObsidianMetric0,
      0.42f to DarkObsidianMetric1,
      0.78f to DarkObsidianMetric2,
      1.00f to DarkObsidianMetric3,
    )

  val LightProminentBaseStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to LightIvoryProminent0,
      0.42f to LightIvoryProminent1,
      0.78f to LightIvoryProminent2,
      1.00f to LightIvoryProminent3,
    )

  val LightStandardBaseStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to LightIvoryStandard0,
      0.45f to LightIvoryStandard1,
      0.80f to LightIvoryStandard2,
      1.00f to LightIvoryStandard3,
    )

  val LightMetricBaseStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to LightIvoryMetric0,
      0.45f to LightIvoryMetric1,
      0.82f to LightIvoryMetric2,
      1.00f to LightIvoryMetric3,
    )

  val DarkOuterChamferColors: List<Color> = listOf(DarkChamferTop, DarkChamferBottom)
  val LightOuterChamferColors: List<Color> = listOf(LightChamferTop, LightChamferBottom)

  val ProminentPrimaryRimStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to ProminentRimStart,
      0.22f to Gold24kPolished,
      0.50f to Gold24kAntique,
      0.76f to GOLD_BASE,
      1.00f to ProminentRimEnd,
    )

  val StandardPrimaryRimStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to StandardRimStart,
      0.26f to StandardRimUpper,
      0.54f to StandardRimCenter,
      0.80f to StandardRimLower,
      1.00f to StandardRimEnd,
    )

  val BevelPrimaryRimStops: Array<Pair<Float, Color>> =
    arrayOf(
      0.00f to BevelRimStart,
      0.24f to Gold24kAmber,
      0.52f to BevelRimCenter,
      0.78f to BevelRimLower,
      1.00f to BevelRimEnd,
    )

  val DarkDropdownSelectedStops: List<Color> =
    listOf(DarkMenuSelected0, DarkMenuSelected1, DarkMenuSelected2)

  val LightDropdownSelectedStops: List<Color> =
    listOf(LightMenuSelected0, LightMenuSelected1, LightMenuSelected2)

  val DarkBottomBarDockColors: List<Color> = listOf(DarkBottomBarTop, DarkBottomBarBottom)
  val LightBottomBarDockColors: List<Color> = listOf(Color.White, LightBottomBarBottom)
}


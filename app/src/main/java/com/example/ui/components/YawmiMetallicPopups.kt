package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePickerColors
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Surface
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected as semanticSelected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.PopupProperties
import com.example.core.i18n.ProvideYawmiLocale
import com.example.core.preferences.AppLanguage
import com.example.feature.tasks.components.drawGoldPinpointGlint
import com.example.feature.tasks.components.yawmi24kGoldFoilSurface
import com.example.ui.theme.DarkIconBadgeBg
import com.example.ui.theme.DarkIconBadgeMutedBg
import com.example.ui.theme.DarkObsidianProminent1
import com.example.ui.theme.DarkOverdue
import com.example.ui.theme.GOLD_ANTIQUE
import com.example.ui.theme.GOLD_BASE
import com.example.ui.theme.GOLD_BRIGHT
import com.example.ui.theme.GOLD_CHAMPAGNE
import com.example.ui.theme.GOLD_DEEP
import com.example.ui.theme.GOLD_INK
import com.example.ui.theme.Gold24kGlintCore
import com.example.ui.theme.Gold24kInnerHighlight
import com.example.ui.theme.Gold24kSpecularStreak
import com.example.ui.theme.LIGHT_GOLD_TEXT
import com.example.ui.theme.LightIconBadgeBg
import com.example.ui.theme.LightIconBadgeMutedBg
import com.example.ui.theme.LightIvoryProminent0
import com.example.ui.theme.LocalYawmiMetallicPalette
import com.example.ui.theme.YawmiOpaqueSurfaceTokens
import com.example.ui.theme.directionalLinearBrush

enum class YawmiOpaqueCardTier {
  STANDARD,
  PROMINENT,
}

/**
 * Calibrated opaque Metallic Gold surface modifier matching the visual clarity and richness of
 * [ImportantPrioritiesSectionCard] in both Dark Obsidian and Light Warm Ivory themes.
 */
fun Modifier.yawmiOpaqueMetallicCardSurface(
  cornerRadius: Dp,
  isDark: Boolean,
  layoutDirection: LayoutDirection,
  tier: YawmiOpaqueCardTier = YawmiOpaqueCardTier.PROMINENT,
  isError: Boolean = false,
  errorColor: Color = DarkOverdue,
  showWave: Boolean = true,
  showGlint: Boolean = true,
  showSecondaryGlint: Boolean = false,
): Modifier =
  this.drawWithCache {
    val width = size.width.coerceAtLeast(1f)
    val height = size.height.coerceAtLeast(1f)
    val isRtl = layoutDirection == LayoutDirection.Rtl
    val startX = if (isRtl) width else 0f
    val endX = if (isRtl) 0f else width
    val cornerRadiusPx = cornerRadius.toPx().coerceAtMost(minOf(width, height) / 2f)
    val isProminent = tier == YawmiOpaqueCardTier.PROMINENT

    val cardClipPath =
      Path().apply {
        addRoundRect(
          RoundRect(
            left = 0f,
            top = 0f,
            right = width,
            bottom = height,
            cornerRadius = CornerRadius(cornerRadiusPx, cornerRadiusPx),
          )
        )
      }

    // 1. 100% opaque base gradient (alpha = 1.0f on every stop)
    val baseStops =
      if (isDark) {
        if (isProminent) YawmiOpaqueSurfaceTokens.DarkProminentBaseStops
        else YawmiOpaqueSurfaceTokens.DarkStandardBaseStops
      } else {
        if (isProminent) YawmiOpaqueSurfaceTokens.LightProminentBaseStops
        else YawmiOpaqueSurfaceTokens.LightStandardBaseStops
      }
    val baseBrush =
      Brush.linearGradient(
        colorStops = baseStops,
        start = Offset(startX, 0f),
        end = Offset(endX, height),
      )

    // 2. Soft corner radial sheen + diagonal metallic streak
    val cornerGlowCenter =
      Offset(if (isRtl) width * 0.14f else width * 0.86f, height * 0.18f)
    val cornerGlowAlpha =
      when {
        isDark && isProminent -> 0.14f
        isDark -> 0.08f
        isProminent -> 0.18f
        else -> 0.10f
      }
    val cornerGlowBrush =
      Brush.radialGradient(
        0.00f to GOLD_BRIGHT.copy(alpha = cornerGlowAlpha),
        0.48f to GOLD_BASE.copy(alpha = cornerGlowAlpha * 0.45f),
        1.00f to Color.Transparent,
        center = cornerGlowCenter,
        radius = maxOf(width, height) * 0.56f,
      )

    val streakStart = Offset(lerpCoord(startX, endX, 0.42f), height * 0.04f)
    val streakEnd = Offset(endX, height * 0.36f)
    val streakAlpha =
      when {
        isDark && isProminent -> 0.22f
        isDark -> 0.12f
        isProminent -> 0.20f
        else -> 0.11f
      }
    val streakBrush =
      Brush.linearGradient(
        0.00f to Color.Transparent,
        0.45f to Gold24kSpecularStreak.copy(alpha = streakAlpha),
        0.78f to GOLD_CHAMPAGNE.copy(alpha = streakAlpha * 0.75f),
        1.00f to Color.Transparent,
        start = streakStart,
        end = streakEnd,
      )

    // 3. Optional calm sculptural lower wave + metallic crest hairline
    val wavePath =
      Path().apply {
        moveTo(startX, height * 0.80f)
        cubicTo(
          lerpCoord(startX, endX, 0.34f),
          height * 0.62f,
          lerpCoord(startX, endX, 0.68f),
          height * 0.96f,
          endX,
          height * 0.60f,
        )
        lineTo(endX, height)
        lineTo(startX, height)
        close()
      }
    val curveStrokePath =
      Path().apply {
        moveTo(startX, height * 0.82f)
        cubicTo(
          lerpCoord(startX, endX, 0.36f),
          height * 0.61f,
          lerpCoord(startX, endX, 0.72f),
          height * 0.92f,
          endX,
          height * 0.56f,
        )
      }
    val waveFillColor =
      GOLD_BASE.copy(
        alpha =
          if (isDark) {
            if (isProminent) 0.085f else 0.045f
          } else {
            if (isProminent) 0.075f else 0.04f
          }
      )
    val curveStrokeBrush =
      Brush.linearGradient(
        0.00f to GOLD_DEEP.copy(alpha = if (isProminent) 0.22f else 0.12f),
        0.45f to GOLD_BASE.copy(alpha = if (isProminent) 0.36f else 0.20f),
        0.82f to GOLD_CHAMPAGNE.copy(alpha = if (isProminent) 0.54f else 0.30f),
        1.00f to GOLD_BRIGHT.copy(alpha = if (isProminent) 0.42f else 0.22f),
        start = Offset(startX, height * 0.82f),
        end = Offset(endX, height * 0.56f),
      )

    // 4. Multi-layered shiny metallic gold border + inner specular bevel
    val outerChamferBrush =
      Brush.verticalGradient(
        colors =
          if (isDark) {
            YawmiOpaqueSurfaceTokens.DarkOuterChamferColors
          } else {
            YawmiOpaqueSurfaceTokens.LightOuterChamferColors
          },
        startY = 0f,
        endY = height,
      )
    val primaryRimBrush =
      Brush.linearGradient(
        colorStops =
          if (isProminent) {
            YawmiOpaqueSurfaceTokens.ProminentPrimaryRimStops
          } else {
            YawmiOpaqueSurfaceTokens.StandardPrimaryRimStops
          },
        start = Offset(startX, 0f),
        end = Offset(endX, height),
      )

    val insetPx = 1.2.dp.toPx()
    val innerCornerPx = (cornerRadiusPx - insetPx).coerceAtLeast(1f)
    val innerBevelPath =
      Path().apply {
        addRoundRect(
          RoundRect(
            left = insetPx,
            top = insetPx,
            right = (width - insetPx).coerceAtLeast(insetPx + 1f),
            bottom = (height - insetPx).coerceAtLeast(insetPx + 1f),
            cornerRadius = CornerRadius(innerCornerPx, innerCornerPx),
          )
        )
      }
    val innerHighlightBrush =
      Brush.verticalGradient(
        colors =
          listOf(
            Gold24kInnerHighlight.copy(
              alpha =
                if (isDark) {
                  if (isProminent) 0.40f else 0.24f
                } else {
                  if (isProminent) 0.45f else 0.28f
                }
            ),
            GOLD_CHAMPAGNE.copy(alpha = if (isProminent) 0.12f else 0.06f),
            Color.Transparent,
          ),
        startY = 0f,
        endY = height * 0.50f,
      )

    val outerLipStroke = Stroke(width = (if (isProminent) 2.2.dp else 1.65.dp).toPx())
    val primaryRimStroke =
      Stroke(
        width =
          (if (isDark) {
            if (isProminent) 1.45.dp else 1.15.dp
          } else {
            if (isProminent) 1.35.dp else 1.05.dp
          })
            .toPx()
      )
    val innerBevelStroke = Stroke(width = 0.75.dp.toPx())
    val waveStroke = Stroke(width = (if (isProminent) 1.1.dp else 0.9.dp).toPx())

    val primaryGlintCenter =
      Offset(if (isRtl) 10.dp.toPx() else width - 10.dp.toPx(), 4.dp.toPx())
    val secondaryGlintCenter =
      Offset(if (isRtl) width - 12.dp.toPx() else 12.dp.toPx(), height - 4.dp.toPx())
    val glintColorCore = Gold24kGlintCore

    onDrawBehind {
      clipPath(cardClipPath) {
        drawRect(brush = baseBrush)
        drawRect(brush = cornerGlowBrush)
        drawLine(
          brush = streakBrush,
          start = streakStart,
          end = streakEnd,
          strokeWidth = 1.1.dp.toPx(),
          cap = StrokeCap.Round,
        )
        if (showWave) {
          drawPath(path = wavePath, color = waveFillColor)
          drawPath(path = curveStrokePath, brush = curveStrokeBrush, style = waveStroke)
        }
        drawPath(path = innerBevelPath, brush = innerHighlightBrush, style = innerBevelStroke)
      }

      if (isError) {
        drawPath(path = cardClipPath, color = errorColor, style = Stroke(width = 1.4.dp.toPx()))
      } else {
        drawPath(path = cardClipPath, brush = outerChamferBrush, style = outerLipStroke)
        drawPath(path = cardClipPath, brush = primaryRimBrush, style = primaryRimStroke)
        if (showGlint) {
          drawGoldPinpointGlint(
            center = primaryGlintCenter,
            radius = (if (isProminent) 12.dp else 10.dp).toPx(),
            coreColor = glintColorCore,
            intensity =
              if (isDark) {
                if (isProminent) 0.72f else 0.46f
              } else {
                if (isProminent) 0.56f else 0.34f
              },
            crossArmPx = (if (isProminent) 4.2.dp else 3.2.dp).toPx(),
          )
          if (showSecondaryGlint && isProminent) {
            drawGoldPinpointGlint(
              center = secondaryGlintCenter,
              radius = 9.dp.toPx(),
              coreColor = glintColorCore,
              intensity = if (isDark) 0.50f else 0.38f,
              crossArmPx = 3.dp.toPx(),
            )
          }
        }
      }
    }
  }

/** Shared 24k polished gold pill handle for bottom sheets. */
@Composable
fun YawmiMetallicSheetDragHandle(modifier: Modifier = Modifier) {
  val palette = LocalYawmiMetallicPalette.current
  val layoutDirection = LocalLayoutDirection.current
  Box(
    modifier = modifier.fillMaxWidth().padding(top = 12.dp, bottom = 4.dp),
    contentAlignment = Alignment.Center,
  ) {
    Box(
      modifier =
        Modifier.size(width = 44.dp, height = 4.5.dp)
          .clip(CircleShape)
          .yawmi24kGoldFoilSurface(
            cornerRadius = 2.5.dp,
            isDark = palette.isDark,
            layoutDirection = layoutDirection,
            compactTextFriendly = true,
            showSecondaryGlint = false,
          )
    )
  }
}

/** Shared circular metallic-tinted badge for card and dialog headers. */
@Composable
fun YawmiMetallicIconBadge(
  modifier: Modifier = Modifier,
  highlighted: Boolean = true,
  size: Dp = 32.dp,
  content: @Composable () -> Unit,
) {
  val palette = LocalYawmiMetallicPalette.current
  val bgColor =
    when {
      palette.isDark && highlighted -> DarkIconBadgeBg
      palette.isDark -> DarkIconBadgeMutedBg
      highlighted -> LightIconBadgeBg
      else -> LightIconBadgeMutedBg
    }
  val borderColor =
    when {
      highlighted && palette.isDark -> GOLD_BASE.copy(alpha = 0.58f)
      highlighted -> LIGHT_GOLD_TEXT.copy(alpha = 0.42f)
      palette.isDark -> GOLD_BASE.copy(alpha = 0.28f)
      else -> GOLD_ANTIQUE.copy(alpha = 0.25f)
    }

  Box(
    contentAlignment = Alignment.Center,
    modifier =
      modifier
        .size(size)
        .clip(CircleShape)
        .background(bgColor)
        .border(width = 0.9.dp, color = borderColor, shape = CircleShape),
  ) {
    content()
  }
}

/**
 * Shared Metallic Gold Dialog container that preserves the active Arabic/English locale inside
 * Android Dialog windows and applies the opaque beveled Metallic Gold popup surface.
 */
@Composable
fun YawmiMetallicDialogSurface(
  onDismissRequest: () -> Unit,
  modifier: Modifier = Modifier,
  cornerRadius: Dp = 24.dp,
  shape: Shape = RoundedCornerShape(cornerRadius),
  content: @Composable ColumnScope.() -> Unit,
) {
  val currentLanguage =
    if (LocalLayoutDirection.current == LayoutDirection.Rtl) AppLanguage.ARABIC
    else AppLanguage.ENGLISH

  Dialog(
    onDismissRequest = onDismissRequest,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    ProvideYawmiLocale(language = currentLanguage) {
      val palette = LocalYawmiMetallicPalette.current
      val layoutDirection = LocalLayoutDirection.current
      Surface(
        shape = shape,
        color = Color.Transparent,
        contentColor = MaterialTheme.colorScheme.onSurface,
        modifier =
          modifier
            .widthIn(min = 280.dp, max = 420.dp)
            .padding(horizontal = 16.dp)
            .shadow(elevation = if (palette.isDark) 12.dp else 8.dp, shape = shape, clip = false)
            .clip(shape)
            .yawmiOpaqueMetallicCardSurface(
              cornerRadius = cornerRadius,
              isDark = palette.isDark,
              layoutDirection = layoutDirection,
              tier = YawmiOpaqueCardTier.PROMINENT,
              showWave = true,
              showGlint = true,
              showSecondaryGlint = true,
            ),
      ) {
        Column(modifier = Modifier.fillMaxWidth(), content = content)
      }
    }
  }
}

/**
 * Unified Metallic Gold replacement for Material 3 [AlertDialog], used across confirmations and
 * structured popup editors (recurrence, reminders, snooze, delete/cancel dialogs).
 */
@Composable
fun YawmiMetallicAlertDialog(
  onDismissRequest: () -> Unit,
  title: (@Composable () -> Unit)? = null,
  icon: (@Composable () -> Unit)? = null,
  text: (@Composable () -> Unit)? = null,
  confirmButton: (@Composable () -> Unit)? = null,
  dismissButton: (@Composable () -> Unit)? = null,
  modifier: Modifier = Modifier,
) {
  YawmiMetallicDialogSurface(
    onDismissRequest = onDismissRequest,
    modifier = modifier.heightIn(max = 640.dp),
  ) {
    val palette = LocalYawmiMetallicPalette.current
    val dividerColor =
      if (palette.isDark) GOLD_BASE.copy(alpha = 0.24f) else GOLD_ANTIQUE.copy(alpha = 0.22f)
    val accentColor = if (palette.isDark) GOLD_CHAMPAGNE else LIGHT_GOLD_TEXT

    Column(
      modifier = Modifier.fillMaxWidth().padding(18.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      if (title != null || icon != null) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          if (icon != null) {
            YawmiMetallicIconBadge(highlighted = true, size = 34.dp) {
              CompositionLocalProvider(LocalContentColor provides accentColor) {
                icon()
              }
            }
          }
          if (title != null) {
            CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurface) {
              ProvideTextStyle(
                value = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
              ) {
                Box(modifier = Modifier.weight(1f)) { title() }
              }
            }
          }
        }
        HorizontalDivider(color = dividerColor)
      }

      if (text != null) {
        CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurfaceVariant) {
          ProvideTextStyle(value = MaterialTheme.typography.bodyMedium) {
            Box(modifier = Modifier.fillMaxWidth().weight(1f, fill = false)) {
              text()
            }
          }
        }
      }

      if (confirmButton != null || dismissButton != null) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(top = 2.dp),
          horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.End),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          dismissButton?.invoke()
          confirmButton?.invoke()
        }
      }
    }
  }
}

/** Metallic Gold calibrated DatePicker colors for Dark Obsidian and Light Warm Ivory themes. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun yawmiMetallicDatePickerColors(): DatePickerColors {
  val palette = LocalYawmiMetallicPalette.current
  val containerColor = if (palette.isDark) DarkObsidianProminent1 else LightIvoryProminent0
  val accentColor = if (palette.isDark) GOLD_CHAMPAGNE else LIGHT_GOLD_TEXT
  val dividerColor =
    if (palette.isDark) GOLD_BASE.copy(alpha = 0.24f) else GOLD_ANTIQUE.copy(alpha = 0.22f)

  return DatePickerDefaults.colors(
    containerColor = containerColor,
    titleContentColor = accentColor,
    headlineContentColor = MaterialTheme.colorScheme.onSurface,
    weekdayContentColor = accentColor.copy(alpha = 0.88f),
    subheadContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
    navigationContentColor = MaterialTheme.colorScheme.onSurface,
    yearContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
    currentYearContentColor = accentColor,
    selectedYearContentColor = GOLD_INK,
    selectedYearContainerColor = GOLD_BASE,
    dayContentColor = MaterialTheme.colorScheme.onSurface,
    selectedDayContentColor = GOLD_INK,
    selectedDayContainerColor = GOLD_BASE,
    todayContentColor = accentColor,
    todayDateBorderColor = if (palette.isDark) GOLD_BASE else LIGHT_GOLD_TEXT,
    dividerColor = dividerColor,
  )
}

/**
 * Unified Metallic Gold [DatePickerDialog] wrapper preserving locale, metallic rim, calibrated
 * calendar colors, and metallic gold CTA buttons.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun YawmiMetallicDatePickerDialog(
  onDismissRequest: () -> Unit,
  confirmButton: @Composable () -> Unit,
  dismissButton: @Composable () -> Unit,
  modifier: Modifier = Modifier,
  content: @Composable ColumnScope.() -> Unit,
) {
  val currentLanguage =
    if (LocalLayoutDirection.current == LayoutDirection.Rtl) AppLanguage.ARABIC
    else AppLanguage.ENGLISH
  val shape = RoundedCornerShape(24.dp)
  val colors = yawmiMetallicDatePickerColors()

  DatePickerDialog(
    onDismissRequest = onDismissRequest,
    confirmButton = {
      ProvideYawmiLocale(language = currentLanguage) {
        confirmButton()
      }
    },
    dismissButton = {
      ProvideYawmiLocale(language = currentLanguage) {
        dismissButton()
      }
    },
    shape = shape,
    tonalElevation = 0.dp,
    colors = colors,
    modifier = modifier.metallicRimBorder(shape = shape, width = 1.4.dp),
  ) {
    ProvideYawmiLocale(language = currentLanguage) {
      content()
    }
  }
}

/**
 * Compact, crisp Metallic Gold primary action button suitable for dialogs and popups.
 */
@Composable
fun YawmiMetallicDialogConfirmButton(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
  isDestructive: Boolean = false,
  content: @Composable RowScope.() -> Unit,
) {
  if (isDestructive) {
    Button(
      onClick = onClick,
      enabled = enabled,
      shape = MaterialTheme.shapes.medium,
      colors =
        ButtonDefaults.buttonColors(
          containerColor = MaterialTheme.colorScheme.error,
          contentColor = MaterialTheme.colorScheme.onError,
        ),
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.75f)),
      modifier = modifier.minimumInteractiveComponentSize(),
      content = content,
    )
  } else {
    YawmiMetallicButton(
      onClick = onClick,
      enabled = enabled,
      modifier = modifier,
      content = content,
    )
  }
}

/**
 * Unified Metallic Gold dropdown menu popup matching YAWMI's opaque obsidian / warm ivory surface,
 * multi-layered beveled metallic gold rim, gentle lower crest wave, pinpoint corner glint, and
 * active Arabic/English locale preservation inside Android Popup windows.
 */
@Composable
fun YawmiMetallicDropdownMenu(
  expanded: Boolean,
  onDismissRequest: () -> Unit,
  modifier: Modifier = Modifier,
  offset: DpOffset = DpOffset(0.dp, 0.dp),
  scrollState: ScrollState = rememberScrollState(),
  properties: PopupProperties = PopupProperties(focusable = true),
  cornerRadius: Dp = 16.dp,
  minWidth: Dp = 188.dp,
  maxWidth: Dp = 280.dp,
  content: @Composable ColumnScope.() -> Unit,
) {
  val currentLanguage =
    if (LocalLayoutDirection.current == LayoutDirection.Rtl) AppLanguage.ARABIC
    else AppLanguage.ENGLISH
  val shape = RoundedCornerShape(cornerRadius)

  DropdownMenu(
    expanded = expanded,
    onDismissRequest = onDismissRequest,
    offset = offset,
    scrollState = scrollState,
    properties = properties,
    shape = shape,
    containerColor = Color.Transparent,
    tonalElevation = 0.dp,
    shadowElevation = 0.dp,
    border = null,
  ) {
    ProvideYawmiLocale(language = currentLanguage) {
      val palette = LocalYawmiMetallicPalette.current
      val layoutDirection = LocalLayoutDirection.current
      Box(
        modifier =
          modifier
            .widthIn(min = minWidth, max = maxWidth)
            .shadow(
              elevation = if (palette.isDark) 10.dp else 6.dp,
              shape = shape,
              clip = false,
            )
            .clip(shape)
            .yawmiOpaqueMetallicCardSurface(
              cornerRadius = cornerRadius,
              isDark = palette.isDark,
              layoutDirection = layoutDirection,
              tier = YawmiOpaqueCardTier.PROMINENT,
              showWave = true,
              showGlint = true,
              showSecondaryGlint = false,
            )
      ) {
        Column(
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
          verticalArrangement = Arrangement.spacedBy(4.dp),
          content = content,
        )
      }
    }
  }
}

/**
 * Calibrated Metallic Gold menu item for [YawmiMetallicDropdownMenu]. Pass `selected = true`/`false`
 * for selectable choice items (renders a framed metallic pill and checkmark when selected), or
 * `selected = null` for action-only items.
 */
@Composable
fun YawmiMetallicDropdownMenuItem(
  text: @Composable () -> Unit,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  selected: Boolean? = null,
  enabled: Boolean = true,
  leadingIcon: (@Composable () -> Unit)? = null,
  trailingIcon: (@Composable () -> Unit)? = null,
  interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
  val palette = LocalYawmiMetallicPalette.current
  val layoutDirection = LocalLayoutDirection.current
  val isPressed by interactionSource.collectIsPressedAsState()
  val isSelected = selected == true
  val itemShape = RoundedCornerShape(11.dp)

  val selectedFillBrush =
    remember(palette, layoutDirection) {
      val stops =
        if (palette.isDark) {
          YawmiOpaqueSurfaceTokens.DarkDropdownSelectedStops
        } else {
          YawmiOpaqueSurfaceTokens.LightDropdownSelectedStops
        }
      directionalLinearBrush(colors = stops, layoutDirection = layoutDirection)
    }

  val selectedRimBrush =
    remember(palette, layoutDirection) {
      val stops =
        if (palette.isDark) {
          listOf(
            GOLD_CHAMPAGNE.copy(alpha = 0.72f),
            GOLD_BASE.copy(alpha = 0.56f),
            GOLD_DEEP.copy(alpha = 0.68f),
          )
        } else {
          listOf(
            GOLD_BASE.copy(alpha = 0.85f),
            LIGHT_GOLD_TEXT.copy(alpha = 0.65f),
            GOLD_ANTIQUE.copy(alpha = 0.75f),
          )
        }
      directionalLinearBrush(colors = stops, layoutDirection = layoutDirection)
    }

  val contentColor =
    when {
      !enabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
      isSelected && palette.isDark -> GOLD_CHAMPAGNE
      isSelected -> GOLD_INK
      else -> MaterialTheme.colorScheme.onSurface
    }
  val iconTint =
    when {
      !enabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
      isSelected && palette.isDark -> GOLD_BRIGHT
      isSelected -> LIGHT_GOLD_TEXT
      palette.isDark -> GOLD_BASE.copy(alpha = 0.90f)
      else -> LIGHT_GOLD_TEXT.copy(alpha = 0.88f)
    }
  val pressedTint =
    if (palette.isDark) GOLD_BASE.copy(alpha = 0.14f) else GOLD_BASE.copy(alpha = 0.12f)

  val backgroundModifier =
    when {
      isSelected ->
        Modifier.background(brush = selectedFillBrush, shape = itemShape)
          .border(width = 1.dp, brush = selectedRimBrush, shape = itemShape)
      isPressed && enabled ->
        Modifier.background(color = pressedTint, shape = itemShape)
          .border(
            width = 0.75.dp,
            color =
              if (palette.isDark) GOLD_BASE.copy(alpha = 0.35f)
              else GOLD_ANTIQUE.copy(alpha = 0.30f),
            shape = itemShape,
          )
      else -> Modifier
    }

  val selectionSemanticsModifier =
    if (selected != null) {
      Modifier.semantics { semanticSelected = selected }
    } else {
      Modifier
    }

  Row(
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(10.dp),
    modifier =
      modifier
        .fillMaxWidth()
        .defaultMinSize(minHeight = 48.dp)
        .minimumInteractiveComponentSize()
        .clip(itemShape)
        .then(backgroundModifier)
        .then(selectionSemanticsModifier)
        .clickable(
          interactionSource = interactionSource,
          indication = ripple(color = if (palette.isDark) GOLD_CHAMPAGNE else LIGHT_GOLD_TEXT),
          enabled = enabled,
          role = Role.Button,
          onClick = onClick,
        )
        .padding(horizontal = 12.dp, vertical = 10.dp),
  ) {
    if (leadingIcon != null) {
      CompositionLocalProvider(LocalContentColor provides iconTint) {
        Box(modifier = Modifier.size(18.dp), contentAlignment = Alignment.Center) {
          leadingIcon()
        }
      }
    }

    Box(modifier = Modifier.weight(1f)) {
      CompositionLocalProvider(LocalContentColor provides contentColor) {
        ProvideTextStyle(
          value =
            MaterialTheme.typography.labelLarge.copy(
              fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
            )
        ) {
          text()
        }
      }
    }

    if (trailingIcon != null) {
      CompositionLocalProvider(LocalContentColor provides iconTint) {
        trailingIcon()
      }
    } else if (isSelected) {
      Icon(
        imageVector = Icons.Rounded.Check,
        contentDescription = null,
        tint = iconTint,
        modifier = Modifier.size(18.dp),
      )
    }
  }
}

private fun lerpCoord(start: Float, stop: Float, fraction: Float): Float =
  start + (stop - start) * fraction

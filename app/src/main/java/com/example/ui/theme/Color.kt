package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// Core Real Metallic Gold Tokens
val GOLD_BASE = Color(0xFFD4AF37)
val GOLD_BRIGHT = Color(0xFFFFD700)
val GOLD_DEEP = Color(0xFFAA771C)
val GOLD_CHAMPAGNE = Color(0xFFF7E7A1)
val GOLD_ANTIQUE = Color(0xFF8C6420)
val GOLD_INK = Color(0xFF111111)
val LIGHT_GOLD_TEXT = Color(0xFF87601E)

// Dark Obsidian & Metallic Gold Tokens (Default)
val DarkBackground = Color(0xFF111111)
val DarkSurface = Color(0xFF1C1C1C)
val DarkSurfaceElevated = Color(0xFF262626)
val DarkSurfaceHighest = Color(0xFF303030)
val DarkSurfaceLowest = Color(0xFF0C0C0C)
val DarkBorder = Color(0xFF2E2B24)
val DarkBorderGoldSubtle = Color(0xFF473A1D)

val DarkPrimary = GOLD_BASE
val DarkOnPrimary = GOLD_INK
val DarkPrimaryContainer = Color(0xFF2C2412)
val DarkOnPrimaryContainer = GOLD_CHAMPAGNE
val DarkSecondary = Color(0xFFD4B483)
val DarkOnSecondary = GOLD_INK
val DarkTertiary = GOLD_CHAMPAGNE
val DarkOnTertiary = GOLD_INK
val DarkTertiaryContainer = Color(0xFF3A2F16)
val DarkOnTertiaryContainer = GOLD_CHAMPAGNE

val DarkTextPrimary = Color(0xFFFFFFFF)
val DarkTextSecondary = Color(0xFFBDBDBD)
val DarkSuccess = Color(0xFF4CAF7D)
val DarkOverdue = Color(0xFFE5735C)
val DarkErrorContainer = Color(0xFF4A1C16)
val DarkOnErrorContainer = Color(0xFFFFDAD2)

// Warm Ivory & Metallic Gold Tokens (Light)
val LightBackground = Color(0xFFF7F4EC)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceElevated = Color(0xFFEEE9DF)
val LightSurfaceHighest = Color(0xFFE4DDD0)
val LightBorder = Color(0xFFDDD6C7)
val LightBorderGoldSubtle = Color(0xFFCBB682)

val LightPrimary = LIGHT_GOLD_TEXT
val LightOnPrimary = Color(0xFFFFFFFF)
val LightPrimaryContainer = Color(0xFFF3E7C9)
val LightOnPrimaryContainer = Color(0xFF27231C)
val LightSecondary = Color(0xFF7D6240)
val LightOnSecondary = Color(0xFFFFFFFF)
val LightTertiary = GOLD_DEEP
val LightOnTertiary = Color(0xFFFFFFFF)
val LightTertiaryContainer = Color(0xFFF8EAC7)
val LightOnTertiaryContainer = Color(0xFF27231C)

val LightTextPrimary = Color(0xFF27231C)
val LightTextSecondary = Color(0xFF635E56)
val LightSuccess = Color(0xFF2E7D52)
val LightOverdue = Color(0xFFC44B37)
val LightErrorContainer = Color(0xFFFCE8E4)
val LightOnErrorContainer = Color(0xFF5F170E)

// Backward-compatible token aliases preserved from Stage 1
val DarkAmberPrimary = DarkPrimary
val DarkOnAmber = DarkOnPrimary
val DarkAmberContainer = DarkPrimaryContainer
val DarkOnAmberContainer = DarkOnPrimaryContainer
val DarkSecondarySand = DarkSecondary

val LightAmberPrimary = LightPrimary
val LightOnAmber = LightOnPrimary
val LightAmberContainer = LightPrimaryContainer
val LightOnAmberContainer = LightOnPrimaryContainer
val LightSecondaryBronze = LightSecondary

// =============================================================================
// Centralized Screen, Shell & Chrome Tokens
// =============================================================================
val ThemeScrim = Color(0xFF000000)

val DarkScreenBackdrop = Color(0xFF0D0B08)
val DarkNavRailSurface = Color(0xFF13100A)
val DarkBottomBarTop = Color(0xFF17130C)
val DarkBottomBarBottom = Color(0xFF0E0C08)
val LightBottomBarBottom = Color(0xFFF6F1E5)

val DarkNavInactiveIcon = Color(0xFFF3EFE6)
val DarkNavInactiveText = Color(0xFFDAD4C7)
val DarkNavDivider = Color(0xFF2D271A)

val TodayDarkDateInk = Color(0xFFCFC8B8)
val TodayDarkSubtitleInk = Color(0xFFD8D2C5)
val TodayDarkFoilBodyInk = Color(0xFF2A1E08)
val DarkLiveStatusPillBg = Color(0xFF231B0B)

// =============================================================================
// Centralized 24K Real Metallic Gold Foil, Specular & Glint Tokens
// =============================================================================
val Gold24kDeepShadow = Color(0xFF7B5412)
val Gold24kFoilBaseStart = Color(0xFF8B5F14)
val Gold24kDropLipBottom = Color(0xFF63410B)
val Gold24kMidShadow = Color(0xFF8F6216)
val Gold24kAntique = Color(0xFF9E6F1A)
val Gold24kPressedStart = Color(0xFF966818)
val Gold24kCompactStart = Color(0xFFA8771D)
val Gold24kPressedAntique = Color(0xFFB38221)
val Gold24kCompactEnd = Color(0xFFB68422)
val Gold24kCompactAntique = Color(0xFFC49229)
val Gold24kRich = Color(0xFFC9982C)
val Gold24kWarmMid = Color(0xFFDFB23B)
val Gold24kAmber = Color(0xFFEBC14A)
val Gold24kPolished = Color(0xFFF0C64C)
val Gold24kBrightMid = Color(0xFFF3CE5C)
val Gold24kChampagne = Color(0xFFF7E292)

val Gold24kPrimaryRimLight = Color(0xFFFFF4C2)
val Gold24kTopRibbon = Color(0xFFFFF4C4)
val Gold24kSweepGlow = Color(0xFFFFF4C8)
val Gold24kFoldCrestTip = Color(0xFFFFF3BE)
val Gold24kFoldCrestStroke = Color(0xFFFFF8D8)
val Gold24kSpecularStreak = Color(0xFFFFF5CC)
val Gold24kInnerHighlight = Color(0xFFFFF7D4)
val Gold24kGlintCore = Color(0xFFFFFDF0)
val Gold24kGlintCoreBright = Color(0xFFFFFDF2)

// =============================================================================
// Centralized Metallic Chamfer & Multi-Stop Rim Tokens
// =============================================================================
val DarkChamferTop = Color(0xFF8C6218)
val DarkChamferBottom = Color(0xFF47300A)
val LightChamferTop = Color(0xFFB58628)
val LightChamferBottom = Color(0xFF704D12)

val ProminentRimStart = Color(0xFFFFF6CC)
val ProminentRimEnd = Color(0xFFFFF2B8)

val StandardRimStart = Color(0xFFF8E69E)
val StandardRimUpper = Color(0xFFD8AE42)
val StandardRimCenter = Color(0xFF875E18)
val StandardRimLower = Color(0xFFC2952C)
val StandardRimEnd = Color(0xFFEDD178)

val BevelRimStart = Color(0xFFFFF5C4)
val BevelRimCenter = Color(0xFF936617)
val BevelRimLower = Color(0xFFCE9E30)
val BevelRimEnd = Color(0xFFF4DC86)

// =============================================================================
// Centralized Opaque Card, Chip & Popup Surface Tokens
// =============================================================================
val DarkCardAccentedTop = Color(0xFF332914)
val DarkCardAccentedLower = Color(0xFF221C0E)
val DarkCardAccentedBottom = Color(0xFF1A150B)
val DarkChipSelectedBottom = Color(0xFF211B0D)
val LightCardAccentedTop = Color(0xFFFCF6E6)

val DarkObsidianProminent0 = Color(0xFF231B0F)
val DarkObsidianProminent1 = Color(0xFF18130B)
val DarkObsidianProminent2 = Color(0xFF110D08)
val DarkObsidianProminent3 = Color(0xFF1C160B)

val DarkObsidianStandard0 = Color(0xFF1A150E)
val DarkObsidianStandard1 = Color(0xFF13100B)
val DarkObsidianStandard2 = DarkScreenBackdrop
val DarkObsidianStandard3 = Color(0xFF15120C)

val DarkObsidianMetric0 = Color(0xFF1F190F)
val DarkObsidianMetric1 = Color(0xFF15120B)
val DarkObsidianMetric2 = DarkBottomBarBottom
val DarkObsidianMetric3 = Color(0xFF19140C)

val LightIvoryProminent0 = Color(0xFFFCF7EB)
val LightIvoryProminent1 = Color(0xFFF5ECD7)
val LightIvoryProminent2 = Color(0xFFEDE2C7)
val LightIvoryProminent3 = Color(0xFFF7F0DF)

val LightIvoryStandard0 = Color(0xFFFCF9F2)
val LightIvoryStandard1 = LightBottomBarBottom
val LightIvoryStandard2 = Color(0xFFEEE8D9)
val LightIvoryStandard3 = Color(0xFFF8F4EA)

val LightIvoryMetric0 = Color(0xFFFCF8EE)
val LightIvoryMetric1 = Color(0xFFF6EFE0)
val LightIvoryMetric2 = Color(0xFFEEE6D4)
val LightIvoryMetric3 = Color(0xFFF8F3E7)

// =============================================================================
// Centralized Interactive Surface, Badge, Picker & Medallion Tokens
// =============================================================================
val DarkInteractiveSurface = DarkObsidianStandard0
val LightInteractiveSurface = LightIvoryMetric0
val DarkGoldSubtleFrameBorder = Color(0xFF6B5322)

val DarkIconBadgeBg = Color(0xFF2D2311)
val DarkIconBadgeMutedBg = Color(0xFF201B12)
val LightIconBadgeBg = Color(0xFFF6E7BE)
val LightIconBadgeMutedBg = Color(0xFFF3ECE0)

val DarkMenuSelected0 = Color(0xFF342710)
val DarkMenuSelected1 = Color(0xFF251C0B)
val DarkMenuSelected2 = Color(0xFF2E220E)
val LightMenuSelected0 = Color(0xFFFBF0D2)
val LightMenuSelected1 = Color(0xFFF4E1B2)
val LightMenuSelected2 = Color(0xFFF8EBC8)

val DarkDisabledFoilSurface = Color(0xFF2B2720)
val DarkDisabledFoilBorder = Color(0xFF474137)

val DarkCategoryIconBadgeBg = Color(0xFF231D12)
val LightCategoryIconBadgeBg = LightIvoryMetric1

val DarkTintedTodayCellBg = Color(0xFF282011)
val LightTintedTodayCellBg = Color(0xFFF3E4BA)
val DarkNavButtonBg = Color(0xFF1D170E)
val LightNavButtonBg = Color(0xFFFAF3E2)
val CalendarSelectedGoldOverdueDot = Color(0xFF8C1D18)
val CalendarSelectedGoldCompletedDot = Color(0xFF0F5A36)

val DarkMedallionShadowTint = Color(0xFF0A0602)
val DarkMedallionWellCenter = Color(0xFF0A0805)
val DarkMedallionWellMid = Color(0xFF1F180B)
val DarkMedallionWellEdge = Color(0xFF33240C)
val LightMedallionWellCenter = Color(0xFF231C0D)
val LightMedallionWellEdge = Color(0xFF3C3017)
val DarkMedallionBezelShadowUpper = Color(0xFF5D4112)
val MedallionBezelHighlight = Color(0xFFFFF6CA)
val DarkMedallionInnerShadow = Color(0xFF070502)
val DarkProgressArcChamferTop = Color(0xFF563B0E)
val DarkProgressArcChamferBottom = Color(0xFF281A05)
val DarkProgressArcBrightCrest = Color(0xFFFFF5C6)
val DarkProgressArcMidShadow = Color(0xFF5E3F0E)
val DarkProgressArcUpperCrest = Color(0xFFFFF6CE)
val DarkProgressArcBronzeShadow = Color(0xFF6B4811)
val ProgressArcSpecularPrimary = Color(0xFFFFFBE5)
val ProgressArcSpecularSecondary = Color(0xFFFFFAE0)
val DarkProgressArcInnerShadow = Color(0xFF2B1C05)

val DarkEditorSecondaryLabel = Color(0xFFE3DDD0)
val LightEditorSecondaryLabel = Color(0xFF4F493F)
val DarkEditorUnfocusedGold = Color(0xFFA67F2E)
val LightEditorUnfocusedGold = Color(0xFFB38E3E)
val DarkEditorFocusedContainer = Color(0xFF1F180E)
val DarkEditorUnfocusedContainer = DarkBottomBarTop
val DarkEditorErrorContainer = Color(0xFF241310)
val LightEditorErrorContainer = Color(0xFFFFF5F3)
val DarkEditorPlaceholder = Color(0xFFAFA695)
val LightEditorPlaceholder = Color(0xFF6B6356)
val DarkSwitchUncheckedThumb = Color(0xFFCEC5B3)
val LightSwitchUncheckedThumb = Color(0xFF706553)
val DarkSwitchUncheckedTrack = Color(0xFF1F1A12)
val LightSwitchUncheckedTrack = Color(0xFFECE4D2)
val LightSwitchUncheckedBorder = Color(0xFFBFA66B)
val DarkSwitchDisabledThumb = Color(0xFF777063)
val LightSwitchDisabledThumb = Color(0xFFA59C8C)
val DarkSwitchDisabledTrack = Color(0xFF17140F)
val LightSwitchDisabledTrack = Color(0xFFF3EEE3)
val DarkSwitchDisabledBorder = Color(0xFF3A301C)
val LightSwitchDisabledBorder = Color(0xFFD9CDB2)
val DarkChipDisabledBg = Color(0xFF15120D)
val LightChipDisabledBg = LightSwitchDisabledTrack

val DarkTimePickerDialBg = Color(0xFF14100A)
val LightTimePickerDialBg = Color(0xFFFAF5E8)
val DarkTimePickerContainer = Color(0xFF1C160E)
val LightTimePickerPeriodContainer = LightIconBadgeMutedBg
val DarkTimePickerSelectedContainer = Color(0xFF3A2D13)
val LightTimePickerSelectedContainer = Color(0xFFF4E3B5)
val LightTimePickerUnselectedContainer = Color(0xFFF2EBDC)


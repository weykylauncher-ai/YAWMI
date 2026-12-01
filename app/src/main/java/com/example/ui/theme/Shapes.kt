package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val YawmiShapes =
  Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp),
  )

object YawmiCornerTokens {
  val ExtraSmall = 8.dp
  val Small = 10.dp
  val MenuItem = 11.dp
  val CompactCard = 12.dp
  val Medium = 14.dp
  val Popup = 16.dp
  val Card = 18.dp
  val Dock = 20.dp
  val Dialog = 24.dp
}

object YawmiElevationTokens {
  val None = 0.dp
  val Pressed = 1.dp
  val PressedProminent = 2.dp
  val DarkElevated = 3.dp
  val LightElevated = 2.dp
  val DarkProminent = 5.dp
  val LightProminent = 3.dp
  val DarkHero = 6.dp
  val LightHero = 4.dp
  val Fab = 6.dp
  val DarkMenu = 10.dp
  val LightMenu = 6.dp
  val DarkDialog = 12.dp
  val LightDialog = 8.dp
}


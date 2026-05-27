package com.blackjack21.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.blackjack21.ui.theme.CasinoGold
import com.blackjack21.ui.theme.LocalAppColors

@Composable
fun HomeScreen(
    playerName: String,
    onPlayClick: () -> Unit,
    onScoreClick: () -> Unit,
    onInstructionsClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    val colors = LocalAppColors.current

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f, targetValue = 0.8f,
        animationSpec = infiniteRepeatable(
            tween(1800, easing = EaseInOutSine),
            RepeatMode.Reverse
        ), label = "glow"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        colors.background,
                        colors.surface,
                        colors.background
                    )
                )
            )
            .drawBehind {
                drawFeltPattern(this, colors.primary)
            }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(Modifier.height(40.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "BLACKJACK",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    letterSpacing = 6.sp,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "21",
                    fontSize = 80.sp,
                    fontWeight = FontWeight.Black,
                    color = colors.primary,
                    letterSpacing = 2.sp,
                    lineHeight = 80.sp
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Bienvenido, $playerName",
                    fontSize = 16.sp,
                    color = CasinoGold,
                    fontWeight = FontWeight.Medium
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                MenuButton(
                    text = "JUGAR",
                    subtitle = "Iniciar nueva partida",
                    isPrimary = true,
                    colors = colors,
                    onClick = onPlayClick
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    MenuButton(
                        text = "PUNTAJE",
                        subtitle = "Historial",
                        modifier = Modifier.weight(1f),
                        colors = colors,
                        onClick = onScoreClick
                    )
                    MenuButton(
                        text = "REGLAS",
                        subtitle = "Como jugar",
                        modifier = Modifier.weight(1f),
                        colors = colors,
                        onClick = onInstructionsClick
                    )
                }
                MenuButton(
                    text = "CONFIGURACION",
                    subtitle = "Personalizar juego",
                    colors = colors,
                    onClick = onSettingsClick
                )
            }
        }
    }
}

@Composable
private fun MenuButton(
    text: String,
    subtitle: String,
    isPrimary: Boolean = false,
    modifier: Modifier = Modifier,
    colors: com.blackjack21.ui.theme.AppColorScheme,
    onClick: () -> Unit
) {
    val bgBrush = if (isPrimary) {
        Brush.horizontalGradient(listOf(colors.primary, colors.primaryLight, colors.primary))
    } else {
        Brush.horizontalGradient(listOf(colors.surface, colors.cardSurface))
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(bgBrush)
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = if (isPrimary) 20.dp else 16.dp)
    ) {
        Column {
            Text(
                text = text,
                color = Color.White,
                fontWeight = FontWeight.Black,
                fontSize = if (isPrimary) 22.sp else 16.sp,
                letterSpacing = 2.sp
            )
            Text(
                text = subtitle,
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 12.sp
            )
        }
    }
}

private fun drawFeltPattern(scope: DrawScope, color: Color) {
    val alpha = 0.04f
    val step = 40f
    var x = 0f
    while (x < scope.size.width) {
        scope.drawLine(
            color = color.copy(alpha = alpha),
            start = Offset(x, 0f),
            end = Offset(x, scope.size.height),
            strokeWidth = 1f
        )
        x += step
    }
    var y = 0f
    while (y < scope.size.height) {
        scope.drawLine(
            color = color.copy(alpha = alpha),
            start = Offset(0f, y),
            end = Offset(scope.size.width, y),
            strokeWidth = 1f
        )
        y += step
    }
}

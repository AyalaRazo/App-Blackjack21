package com.blackjack21.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.blackjack21.model.*
import com.blackjack21.ui.components.AnimatedCard
import com.blackjack21.ui.components.PlayingCard
import com.blackjack21.ui.theme.*

@Composable
fun GameScreen(
    gameState: GameState,
    onHit: () -> Unit,
    onStand: () -> Unit,
    onNewGame: () -> Unit,
    onBack: () -> Unit
) {
    val colors = LocalAppColors.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(colors.background, colors.surface, colors.background)
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Text("←", fontSize = 24.sp, color = Color.White)
                }
                Spacer(Modifier.weight(1f))
                Text(
                    "BLACKJACK ${gameState.targetScore}",
                    color = colors.primary,
                    fontWeight = FontWeight.Black,
                    fontSize = 20.sp,
                    letterSpacing = 3.sp
                )
                Spacer(Modifier.weight(1f))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(colors.primary.copy(alpha = 0.2f))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        "Meta: ${gameState.targetScore}",
                        color = CasinoGold,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            HandSection(
                title = "CRUPIER",
                score = if (gameState.isGameOver) gameState.dealerScore else gameState.dealerVisibleScore,
                showScore = true,
                isDealer = true,
                cards = gameState.dealerHand,
                targetScore = gameState.targetScore,
                colors = colors
            )

            Spacer(Modifier.weight(1f))
            GameStatusBanner(gameState = gameState, colors = colors)
            Spacer(Modifier.weight(1f))

            HandSection(
                title = gameState.playerName.uppercase(),
                score = gameState.playerScore,
                showScore = true,
                isDealer = false,
                cards = gameState.playerHand,
                targetScore = gameState.targetScore,
                colors = colors
            )

            Spacer(Modifier.height(24.dp))

            if (!gameState.isGameOver && gameState.status == GameStatus.PLAYER_TURN) {
                PlayerActions(
                    onHit = onHit,
                    onStand = onStand,
                    colors = colors
                )
            }

            if (gameState.isGameOver) {
                Button(
                    onClick = onNewGame,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.primary
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        "NUEVA PARTIDA",
                        fontWeight = FontWeight.Black,
                        fontSize = 18.sp,
                        letterSpacing = 2.sp
                    )
                }
            }

            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun HandSection(
    title: String,
    score: Int,
    showScore: Boolean,
    isDealer: Boolean,
    cards: List<Card>,
    targetScore: Int,
    colors: com.blackjack21.ui.theme.AppColorScheme
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = title,
                color = Color.White.copy(alpha = 0.7f),
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                letterSpacing = 2.sp
            )
            if (showScore && cards.isNotEmpty()) {
                ScoreBadge(score = score, colors = colors, targetScore = targetScore, isBust = score > targetScore)
            }
        }

        Spacer(Modifier.height(12.dp))

        if (cards.isEmpty()) {
            Box(
                modifier = Modifier
                    .width(72.dp)
                    .height(100.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White.copy(alpha = 0.05f)),
                contentAlignment = Alignment.Center
            ) {
                Text("?", color = Color.White.copy(alpha = 0.2f), fontSize = 24.sp)
            }
        } else {
            Row(
                horizontalArrangement = Arrangement.spacedBy((-20).dp)
            ) {
                cards.forEach { card ->
                    AnimatedCard(card = card, animateIn = true)
                }
            }
        }
    }
}

@Composable
private fun ScoreBadge(
    score: Int,
    colors: com.blackjack21.ui.theme.AppColorScheme,
    targetScore: Int,
    isBust: Boolean
) {
    val bgColor = when {
        isBust -> Color(0xFFCC0000)
        score == targetScore -> CasinoGold
        score >= targetScore - 3 -> colors.primary
        else -> colors.surface
    }

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .padding(horizontal = 12.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        if (isBust) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "$score",
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    fontSize = 14.sp
                )
                Text(
                    text = "PASADO",
                    color = Color.White.copy(alpha = 0.9f),
                    fontWeight = FontWeight.Bold,
                    fontSize = 9.sp
                )
            }
        } else {
            Text(
                text = "$score",
                color = Color.White,
                fontWeight = FontWeight.Black,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun GameStatusBanner(
    gameState: GameState,
    colors: com.blackjack21.ui.theme.AppColorScheme
) {
    val (text, bgColor) = when (gameState.status) {
        GameStatus.WAITING -> Pair("Presiona JUGAR", colors.surface)
        GameStatus.PLAYER_TURN -> Pair("Tu turno", colors.surface)
        GameStatus.DEALER_TURN -> Pair("Turno del crupier...", colors.surface)
        GameStatus.PLAYER_WIN -> Pair("GANASTE", colors.primary)
        GameStatus.DEALER_WIN -> Pair("PERDISTE", Color(0xFF8B0000))
        GameStatus.PUSH -> Pair("EMPATE", CasinoGold)
        GameStatus.PLAYER_BUST -> Pair("TE PASASTE", Color(0xFF8B0000))
        GameStatus.DEALER_BUST -> Pair("EL CRUPIER SE PASO", colors.primary)
        GameStatus.BLACKJACK -> Pair("BLACKJACK", CasinoGold)
    }

    AnimatedVisibility(
        visible = true,
        enter = fadeIn() + scaleIn()
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(bgColor.copy(alpha = 0.9f))
                .padding(horizontal = 24.dp, vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = Color.White,
                fontWeight = FontWeight.Black,
                fontSize = 18.sp,
                letterSpacing = 1.sp
            )
        }
    }
}

@Composable
private fun PlayerActions(
    onHit: () -> Unit,
    onStand: () -> Unit,
    colors: com.blackjack21.ui.theme.AppColorScheme
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(
            onClick = onHit,
            modifier = Modifier
                .weight(1f)
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(containerColor = colors.primary),
            shape = RoundedCornerShape(16.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("PEDIR", fontWeight = FontWeight.Black, fontSize = 16.sp, letterSpacing = 2.sp)
                Text("carta", fontSize = 11.sp, color = Color.White.copy(alpha = 0.8f))
            }
        }

        Button(
            onClick = onStand,
            modifier = Modifier
                .weight(1f)
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colors.surface
            ),
            shape = RoundedCornerShape(16.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("PLANTARSE", fontWeight = FontWeight.Black, fontSize = 16.sp, letterSpacing = 1.sp)
                Text("quedarse", fontSize = 11.sp, color = Color.White.copy(alpha = 0.8f))
            }
        }
    }
}

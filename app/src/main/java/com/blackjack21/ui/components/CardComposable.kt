package com.blackjack21.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.blackjack21.model.Card
import com.blackjack21.ui.theme.CardBack
import com.blackjack21.ui.theme.CardBackPattern
import com.blackjack21.ui.theme.CardRed
import com.blackjack21.ui.theme.CardWhite

@Composable
fun PlayingCard(
    card: Card,
    modifier: Modifier = Modifier,
    width: Dp = 72.dp,
    height: Dp = 100.dp
) {
    val cardShape = RoundedCornerShape(8.dp)

    Box(
        modifier = modifier
            .width(width)
            .height(height)
            .shadow(8.dp, cardShape)
            .clip(cardShape)
            .border(1.dp, Color.White.copy(alpha = 0.3f), cardShape)
    ) {
        if (card.isFaceUp) {
            FaceUpCard(card = card)
        } else {
            FaceDownCard()
        }
    }
}

@Composable
private fun FaceUpCard(card: Card) {
    val suitColor = if (card.isRed) CardRed else Color(0xFF1A1A1A)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CardWhite)
    ) {
        Column(
            modifier = Modifier
                .padding(4.dp)
                .align(Alignment.TopStart)
        ) {
            Text(
                text = card.displayValue,
                color = suitColor,
                fontSize = 14.sp,
                fontWeight = FontWeight.Black,
                lineHeight = 14.sp
            )
            Text(
                text = card.suit.symbol,
                color = suitColor,
                fontSize = 11.sp,
                lineHeight = 11.sp
            )
        }

        Text(
            text = card.suit.symbol,
            color = suitColor,
            fontSize = 28.sp,
            modifier = Modifier.align(Alignment.Center),
            textAlign = TextAlign.Center
        )

        Column(
            modifier = Modifier
                .padding(4.dp)
                .align(Alignment.BottomEnd)
                .graphicsLayer { rotationZ = 180f },
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = card.displayValue,
                color = suitColor,
                fontSize = 14.sp,
                fontWeight = FontWeight.Black,
                lineHeight = 14.sp
            )
            Text(
                text = card.suit.symbol,
                color = suitColor,
                fontSize = 11.sp,
                lineHeight = 11.sp
            )
        }
    }
}

@Composable
private fun FaceDownCard() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(CardBack, CardBackPattern, CardBack)
                )
            )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp)
                .border(2.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(4.dp))
        )
    }
}

@Composable
fun AnimatedCard(
    card: Card,
    modifier: Modifier = Modifier,
    animateIn: Boolean = true
) {
    var visible by remember { mutableStateOf(!animateIn) }
    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ), label = "card_scale"
    )

    LaunchedEffect(Unit) {
        visible = true
    }

    PlayingCard(
        card = card,
        modifier = modifier.graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
    )
}

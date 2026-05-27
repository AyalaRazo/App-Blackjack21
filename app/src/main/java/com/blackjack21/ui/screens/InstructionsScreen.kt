
package com.blackjack21.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.blackjack21.ui.theme.*

@Composable
fun InstructionsScreen(onBack: () -> Unit) {
    val colors = LocalAppColors.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(colors.background, colors.surface)))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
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
                    "REGLAS",
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    fontSize = 20.sp,
                    letterSpacing = 2.sp
                )
                Spacer(Modifier.weight(1f))
                Spacer(Modifier.width(48.dp))
            }

            Spacer(Modifier.height(16.dp))

            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                InfoCard(
                    title = "OBJETIVO DEL JUEGO",
                    content = "Consigue una mano con un valor mas cercano a 21 (o al numero configurado) que el crupier, sin pasarte.",
                    colors = colors,
                    isPrimary = true
                )

                InfoCard(
                    title = "EL MAZO",
                    content = "Se usa una baraja estandar de 52 cartas. Cada carta se reparte una sola vez por partida.",
                    colors = colors
                )

                InfoCard(
                    title = "VALOR DE LAS CARTAS",
                    content = buildString {
                        appendLine("Numeros (2-10): Su valor nominal")
                        appendLine("J, Q, K (Figuras): 10 puntos cada una")
                        append("As: 1 u 11 puntos — el juego elige el valor que mas te beneficia automaticamente")
                    },
                    colors = colors
                )

                InfoCard(
                    title = "COMO SE JUEGA",
                    content = buildString {
                        appendLine("1. Ambos (tu y el crupier) reciben 2 cartas")
                        appendLine("2. Una carta del crupier esta boca abajo")
                        appendLine("3. Decides: PEDIR carta o PLANTARTE")
                        appendLine("4. Si te plantas, el crupier revela sus cartas")
                        append("5. El crupier saca cartas hasta tener 17+ puntos")
                    },
                    colors = colors
                )

                InfoCard(
                    title = "TUS OPCIONES",
                    content = buildString {
                        appendLine("PEDIR — Recibes una carta adicional")
                        append("PLANTARSE — Te quedas con tus cartas actuales y el crupier juega")
                    },
                    colors = colors
                )

                InfoCard(
                    title = "COMO GANAR",
                    content = buildString {
                        appendLine("Tu puntuacion es mayor que la del crupier")
                        appendLine("El crupier se pasa de 21")
                        appendLine("BLACKJACK: As + figura en las 2 primeras cartas")
                        appendLine("EMPATE: Ambos tienen la misma puntuacion")
                        append("PIERDES: Tu puntuacion es menor, o te pasas de 21")
                    },
                    colors = colors
                )

                InfoCard(
                    title = "CONFIGURACION",
                    content = "Puedes cambiar el numero meta (11, 21, 25...), el nombre del jugador y el tema de colores en la pantalla de Configuracion.",
                    colors = colors
                )

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun InfoCard(
    title: String,
    content: String,
    colors: com.blackjack21.ui.theme.AppColorScheme,
    isPrimary: Boolean = false
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(
                if (isPrimary)
                    Brush.horizontalGradient(listOf(colors.primary.copy(alpha = 0.3f), colors.surface))
                else
                    Brush.horizontalGradient(listOf(colors.surface, colors.cardSurface))
            )
    ) {
        Box(
            modifier = Modifier
                .width(4.dp)
                .fillMaxHeight()
                .background(if (isPrimary) colors.primary else CasinoGold.copy(alpha = 0.5f))
                .align(Alignment.CenterStart)
        )
        Column(
            modifier = Modifier.padding(start = 20.dp, end = 16.dp, top = 16.dp, bottom = 16.dp)
        ) {
            Text(
                title,
                color = if (isPrimary) colors.primary else CasinoGold,
                fontWeight = FontWeight.Black,
                fontSize = 14.sp,
                letterSpacing = 1.sp
            )
            Spacer(Modifier.height(10.dp))
            Text(
                content,
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 14.sp,
                lineHeight = 22.sp
            )
        }
    }
}

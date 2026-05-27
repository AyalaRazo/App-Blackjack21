package com.blackjack21.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.blackjack21.data.AppSettings
import com.blackjack21.ui.theme.*

@Composable
fun SettingsScreen(
    settings: AppSettings,
    onBack: () -> Unit,
    onSavePlayerName: (String) -> Unit,
    onSaveTargetScore: (Int) -> Unit,
    onSaveColorTheme: (String) -> Unit
) {
    val colors = LocalAppColors.current
    var playerNameInput by remember { mutableStateOf(settings.playerName) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(colors.background, colors.surface)))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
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
                    "CONFIGURACION",
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    fontSize = 20.sp,
                    letterSpacing = 2.sp
                )
                Spacer(Modifier.weight(1f))
                Spacer(Modifier.width(48.dp))
            }

            Spacer(Modifier.height(8.dp))

            SettingSection(title = "NOMBRE DEL JUGADOR", colors = colors) {
                OutlinedTextField(
                    value = playerNameInput,
                    onValueChange = { playerNameInput = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = colors.primary,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = colors.primary,
                        focusedContainerColor = colors.surface,
                        unfocusedContainerColor = colors.surface
                    ),
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words
                    ),
                    placeholder = {
                        Text("Tu nombre", color = Color.White.copy(alpha = 0.4f))
                    }
                )
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = {
                        if (playerNameInput.isNotBlank()) {
                            onSavePlayerName(playerNameInput.trim())
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = colors.primary),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Guardar nombre", fontWeight = FontWeight.Bold)
                }
            }

            SettingSection(title = "NUMERO META", colors = colors) {
                val targets = listOf(11, 17, 21, 25, 31)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    targets.forEach { score ->
                        val isSelected = settings.targetScore == score
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .background(
                                    if (isSelected) colors.primary
                                    else colors.surface
                                )
                                .border(
                                    1.dp,
                                    if (isSelected) colors.primary else Color.White.copy(alpha = 0.2f),
                                    RoundedCornerShape(10.dp)
                                )
                                .clickable { onSaveTargetScore(score) }
                                .padding(vertical = 14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "$score",
                                color = Color.White,
                                fontWeight = if (isSelected) FontWeight.Black else FontWeight.Normal,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    "Meta actual: ${settings.targetScore} puntos",
                    color = CasinoGold,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            SettingSection(title = "TEMA DE COLORES", colors = colors) {
                val themes = listOf(
                    Triple("RED_BLACK", "Rojo y Negro", listOf(Color(0xFFCC0000), Color(0xFF0D0D0D))),
                    Triple("GOLD_BLACK", "Dorado y Negro", listOf(Color(0xFFD4AF37), Color(0xFF0A0A0A))),
                    Triple("GREEN_BLACK", "Verde y Negro", listOf(Color(0xFF1B5E20), Color(0xFF101010)))
                )
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    themes.forEach { (key, label, themeColors) ->
                        val isSelected = settings.colorTheme == key
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isSelected) colors.primary.copy(alpha = 0.15f)
                                    else colors.surface
                                )
                                .border(
                                    if (isSelected) 2.dp else 1.dp,
                                    if (isSelected) colors.primary else Color.White.copy(alpha = 0.15f),
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable { onSaveColorTheme(key) }
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy((-6).dp)) {
                                themeColors.forEach { c ->
                                    Box(
                                        modifier = Modifier
                                            .size(24.dp)
                                            .clip(CircleShape)
                                            .background(c)
                                            .border(1.dp, Color.White.copy(alpha = 0.3f), CircleShape)
                                    )
                                }
                            }
                            Text(
                                label,
                                color = Color.White,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 15.sp
                            )
                            Spacer(Modifier.weight(1f))
                            if (isSelected) {
                                Text("✓", color = colors.primary, fontWeight = FontWeight.Black, fontSize = 18.sp)
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SettingSection(
    title: String,
    colors: com.blackjack21.ui.theme.AppColorScheme,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(colors.cardSurface)
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            title,
            color = Color.White.copy(alpha = 0.6f),
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            letterSpacing = 2.sp
        )
        content()
    }
}

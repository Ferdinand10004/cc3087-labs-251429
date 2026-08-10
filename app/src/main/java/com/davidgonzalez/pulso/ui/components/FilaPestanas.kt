package com.davidgonzalez.pulso.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FilaPestanas(
    pestanas: List<String>,
    pestanaActiva: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        pestanas.forEach { pestana ->
            val estaActiva = pestana == pestanaActiva

            Text(
                text = pestana,
                fontSize = 14.sp,
                fontWeight = if (estaActiva) {
                    FontWeight.Bold
                } else {
                    FontWeight.Normal
                },
                color = if (estaActiva) {
                    Color(0xFF242424)
                } else {
                    Color(0xFF8A8A8A)
                }
            )
        }
    }
}
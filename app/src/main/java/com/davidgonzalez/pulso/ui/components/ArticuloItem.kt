package com.davidgonzalez.pulso.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davidgonzalez.pulso.model.Articulo

@Composable
fun ArticuloItem(
    articulo: Articulo,
    avatarColor: Color,
    miniaturaColor: Color,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier) {
        Column(modifier = Modifier.weight(1f)) {

            // Row 2: información del autor
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(avatarColor)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = articulo.autor,
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = articulo.titulo,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = articulo.extracto,
                fontSize = 14.sp,
                color = Color(0xFF6B6B6B)
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Row 3: metadata
            Row {
                Text(
                    text = "${articulo.minutosLectura} min de lectura · ${articulo.fecha}",
                    fontSize = 12.sp,
                    color = Color(0xFF8A8A8A)
                )
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        Box(
            modifier = Modifier
                .size(80.dp)
                .background(miniaturaColor)
        )
    }
}
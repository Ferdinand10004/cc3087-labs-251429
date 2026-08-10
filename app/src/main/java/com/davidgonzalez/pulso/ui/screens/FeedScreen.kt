package com.davidgonzalez.pulso.ui.screens

/*
1. Al quitar weight(1f), la columna deja de ocupar el espacio sobrante
del Row. Como resultado, la miniatura deja de mantenerse al extremo
derecho y el contenido puede quedar desalineado o sin espacio suficiente.

2. ArticuloItem recibe un Modifier para que la pantalla que lo utiliza
pueda decidir su margen y posición. Si el margen estuviera fijado dentro
del componente, no podría reutilizarse fácilmente en otra pantalla con
un espaciado diferente.

Uso de IA:
Utilicé ChatGPT como apoyo para comprender la estructura de Jetpack
Compose, organizar los paquetes y detectar errores de compilación.
Revisé y adapté el código utilizado en el laboratorio.
*/

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.davidgonzalez.pulso.data.ArticulosEjemplo
import com.davidgonzalez.pulso.model.Articulo
import com.davidgonzalez.pulso.ui.components.ArticuloItem
import com.davidgonzalez.pulso.ui.components.BarraSuperior
import com.davidgonzalez.pulso.ui.components.FilaPestanas
import com.davidgonzalez.pulso.ui.components.Separador

@Composable
fun FeedScreen(
    articulos: List<Articulo>,
    modifier: Modifier = Modifier
) {
    val coloresAvatar = listOf(
        Color(0xFFE07A5F),
        Color(0xFF3D9970),
        Color(0xFF6A4C93)
    )

    val coloresMiniatura = listOf(
        Color(0xFFF2CC8F),
        Color(0xFFA8DADC),
        Color(0xFFD8BFD8)
    )

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        BarraSuperior(
            nombrePublicacion = "Pulso",
            inicialLogo = "P",
            textoAccion = "Escribir"
        )

        FilaPestanas(
            pestanas = listOf(
                "Para ti",
                "Siguiendo",
                "Destacados"
            ),
            pestanaActiva = "Para ti"
        )

        Separador()

        articulos.forEachIndexed { indice, articulo ->
            ArticuloItem(
                articulo = articulo,
                avatarColor = coloresAvatar[indice % coloresAvatar.size],
                miniaturaColor = coloresMiniatura[
                    indice % coloresMiniatura.size
                ],
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 16.dp,
                        vertical = 16.dp
                    )
            )

            Separador()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FeedScreenPreview() {
    FeedScreen(
        articulos = ArticulosEjemplo
    )

}
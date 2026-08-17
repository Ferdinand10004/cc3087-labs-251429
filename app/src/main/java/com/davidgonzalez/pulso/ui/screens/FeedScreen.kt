package com.davidgonzalez.pulso.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.davidgonzalez.pulso.data.sampleArticles
import com.davidgonzalez.pulso.model.Article
import com.davidgonzalez.pulso.ui.components.ArticuloItem
import com.davidgonzalez.pulso.ui.components.BarraSuperior
import com.davidgonzalez.pulso.ui.components.FilaPestanas
import com.davidgonzalez.pulso.ui.components.Separador

@Composable
fun FeedScreen(
    articles: List<Article>,
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    var showShortReadsOnly by rememberSaveable {
        mutableStateOf(false)
    }

    var selectedTab by rememberSaveable {
        mutableStateOf("Para ti")
    }

    // Prueba B: conserva el contador durante recomposiciones
    var applauseCount by remember {
        mutableStateOf(0)
    }

    val normalizedQuery = searchQuery.trim()

    val filteredArticles = articles.filter { article ->
        val matchesTab = when (selectedTab) {
            "Siguiendo" -> article.isAuthorFollowed
            "Destacados" -> article.isFeatured
            else -> true
        }

        val matchesSearch =
            article.title.contains(
                normalizedQuery,
                ignoreCase = true
            ) || article.author.contains(
                normalizedQuery,
                ignoreCase = true
            )

        val matchesLength = if (showShortReadsOnly) {
            article.readingMinutes <= 5
        } else {
            true
        }

        matchesTab && matchesSearch && matchesLength
    }

    val resultCount = filteredArticles.size

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        BarraSuperior(
            nombrePublicacion = "Pulso",
            inicialLogo = "P",
            textoAccion = "Escribir"
        )

        FilaPestanas(
            selectedTab = selectedTab,
            onTabSelected = { newTab ->
                selectedTab = newTab
            }
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { newQuery ->
                searchQuery = newQuery
            },
            label = {
                Text("Buscar por título o autor")
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 4.dp
                )
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 4.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Switch(
                checked = showShortReadsOnly,
                onCheckedChange = { isChecked ->
                    showShortReadsOnly = isChecked
                }
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("Solo lecturas cortas")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 4.dp
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$resultCount resultado${if (resultCount == 1) "" else "s"}"
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = {
                        applauseCount++
                    }
                ) {
                    Text("Aplaudir")
                }

                Text("· $applauseCount")
            }
        }

        Separador()

        if (filteredArticles.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("No se encontraron artículos")

                Text(
                    text = "Cambia la pestaña, la búsqueda o el filtro.",
                    color = Color(0xFF8A8A8A)
                )
            }
        } else {
            filteredArticles.forEach { article ->
                ArticuloItem(
                    article = article,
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
}

@Preview(showBackground = true)
@Composable
fun FeedScreenPreview() {
    FeedScreen(
        articles = sampleArticles
    )
}
package com.davidgonzalez.pulso.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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

// ---------- PANTALLA: dueña del estado ----------

@Composable
fun FeedScreen(
    articulos: List<Article>,
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var showShortReadsOnly by rememberSaveable { mutableStateOf(false) }
    var selectedTab by rememberSaveable { mutableStateOf("Para ti") }
    var applauseCount by rememberSaveable { mutableStateOf(0) }

    val visibleArticles = articulos.filter { article ->
        val matchesTab = when (selectedTab) {
            "Siguiendo" -> article.isAuthorFollowed
            "Destacados" -> article.isFeatured
            else -> true
        }
        val matchesSearch = article.title.contains(searchQuery, ignoreCase = true) ||
                article.author.contains(searchQuery, ignoreCase = true)
        val matchesLength = if (showShortReadsOnly) article.readingMinutes <= 5 else true

        matchesTab && matchesSearch && matchesLength
    }

    FeedContent(
        visibleArticles = visibleArticles,
        searchQuery = searchQuery,
        onSearchQueryChange = { searchQuery = it },
        showShortReadsOnly = showShortReadsOnly,
        onShortReadsOnlyChange = { showShortReadsOnly = it },
        selectedTab = selectedTab,
        onTabSelected = { selectedTab = it },
        applauseCount = applauseCount,
        onApplaud = { applauseCount++ },
        modifier = modifier
    )
}

// ---------- CONTENIDO: sin estado ----------

@Composable
fun FeedContent(
    visibleArticles: List<Article>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    showShortReadsOnly: Boolean,
    onShortReadsOnlyChange: (Boolean) -> Unit,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    applauseCount: Int,
    onApplaud: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        BarraSuperior(
            inicialLogo = "P",
            nombrePublicacion = "Pulso",
            textoAccion = "Escribir"
        )
        FilaPestanas(
            selectedTab = selectedTab,
            onTabSelected = onTabSelected
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            label = { Text("Buscar por título o autor") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Switch(
                checked = showShortReadsOnly,
                onCheckedChange = onShortReadsOnlyChange
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Solo lecturas cortas")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("${visibleArticles.size} resultado${if (visibleArticles.size == 1) "" else "s"}")
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = onApplaud) {
                    Text("Aplaudir")
                }
                Text("· $applauseCount")
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color(0xFFE0E0E0))
        )

        if (visibleArticles.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("No se encontraron artículos")
                Text(
                    "Cambia la pestaña, la búsqueda o el filtro.",
                    color = Color(0xFF8A8A8A)
                )
            }
        } else {
            visibleArticles.forEach { articulo ->
                ArticuloItem(
                    article = articulo,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(Color(0xFFE0E0E0))
                )
            }
        }
    }
}

// ---------- PREVIEWS: llaman directo a FeedContent ----------

@Preview(showBackground = true, name = "Con resultados")
@Composable
fun FeedContentConResultadosPreview() {
    FeedContent(
        visibleArticles = sampleArticles.filter {
            it.title.contains("gym", ignoreCase = true) ||
                    it.author.contains("Fernando", ignoreCase = true)
        },
        searchQuery = "gym",
        onSearchQueryChange = {},
        showShortReadsOnly = false,
        onShortReadsOnlyChange = {},
        selectedTab = "Para ti",
        onTabSelected = {},
        applauseCount = 3,
        onApplaud = {}
    )
}

@Preview(showBackground = true, name = "Sin resultados")
@Composable
fun FeedContentVacioPreview() {
    FeedContent(
        visibleArticles = emptyList(),
        searchQuery = "sin coincidencia",
        onSearchQueryChange = {},
        showShortReadsOnly = false,
        onShortReadsOnlyChange = {},
        selectedTab = "Para ti",
        onTabSelected = {},
        applauseCount = 3,
        onApplaud = {}
    )
}
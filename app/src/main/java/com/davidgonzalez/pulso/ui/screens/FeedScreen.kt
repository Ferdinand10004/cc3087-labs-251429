package com.davidgonzalez.pulso.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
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
    var selectedTab by rememberSaveable {
        mutableStateOf("Para ti")
    }

    val filteredArticles = articles.filter { article ->
        when (selectedTab) {
            "Siguiendo" -> article.isAuthorFollowed
            "Destacados" -> article.isFeatured
            else -> true
        }
    }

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

        Separador()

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

@Preview(showBackground = true)
@Composable
fun FeedScreenPreview() {
    FeedScreen(
        articles = sampleArticles
    )
}
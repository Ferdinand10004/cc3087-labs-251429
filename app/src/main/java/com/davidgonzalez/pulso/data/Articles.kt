package com.davidgonzalez.pulso.data

import androidx.compose.ui.graphics.Color
import com.davidgonzalez.pulso.model.Article

val sampleArticles = listOf(
    Article(
        author = "Carlos Estrada",
        avatarColor = Color(0xFFE07A5F),
        title = "Por qué estirar antes de correr no sirve como creías",
        excerpt = "Lo que la evidencia reciente dice sobre el calentamiento y el rendimiento.",
        readingMinutes = 5,
        date = "15 dic",
        thumbnailColor = Color(0xFFF2CC8F),
        isAuthorFollowed = true,
        isFeatured = false
    ),
    Article(
        author = "Mariana López",
        avatarColor = Color(0xFF3D9970),
        title = "El mito de los 10,000 pasos diarios",
        excerpt = "Cuánto necesitas caminar realmente para ver beneficios en tu salud.",
        readingMinutes = 7,
        date = "11 dic",
        thumbnailColor = Color(0xFFA8DADC),
        isAuthorFollowed = false,
        isFeatured = true
    ),
    Article(
        author = "Fernando Ixcot",
        avatarColor = Color(0xFF6A4C93),
        title = "Dormir mal arruina tu entrenamiento más que saltarte el gym",
        excerpt = "La relación entre el sueño y la recuperación muscular que casi nadie cuida.",
        readingMinutes = 6,
        date = "6 dic",
        thumbnailColor = Color(0xFFD8BFD8),
        isAuthorFollowed = true,
        isFeatured = true
    )
)
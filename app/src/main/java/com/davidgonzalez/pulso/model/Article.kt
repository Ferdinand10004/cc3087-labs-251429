package com.davidgonzalez.pulso.model

import androidx.compose.ui.graphics.Color

data class Article(
    val author: String,
    val avatarColor: Color,
    val title: String,
    val excerpt: String,
    val readingMinutes: Int,
    val date: String,
    val thumbnailColor: Color,
    val isAuthorFollowed: Boolean,
    val isFeatured: Boolean
)
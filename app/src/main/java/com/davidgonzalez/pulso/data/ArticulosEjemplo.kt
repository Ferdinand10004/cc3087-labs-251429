package com.davidgonzalez.pulso.data

import com.davidgonzalez.pulso.model.Articulo

val ArticulosEjemplo: List<Articulo> = listOf(
    Articulo(
        autor = "Carlos Estrada",
        titulo = "Por qué estirar antes de correr no sirve como creías",
        extracto = "Lo que la evidencia reciente dice sobre el calentamiento y el rendimiento.",
        minutosLectura = 6,
        fecha = "15 dic"
    ),
    Articulo(
        autor = "Mariana López",
        titulo = "El mito de los 10,000 pasos diarios",
        extracto = "Cuánto necesitas caminar realmente para ver beneficios en tu salud.",
        minutosLectura = 7,
        fecha = "11 dic"
    ),
    Articulo(
        autor = "Fernando Ixcot",
        titulo = "Dormir mal arruina tu entrenamiento más que saltarte el gym",
        extracto = "La relación entre el sueño y la recuperación muscular que casi nadie cuida.",
        minutosLectura = 5,
        fecha = "6 dic"
    )
)
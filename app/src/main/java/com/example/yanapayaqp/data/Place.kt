package com.example.yanapayaqp.data

import androidx.annotation.StringRes
import com.example.yanapayaqp.R

enum class Category(@StringRes val labelRes: Int) {
    HISTORIA(R.string.cat_history),
    MUSEOS(R.string.cat_museums),
    MIRADORES(R.string.cat_viewpoints),
    NATURALEZA(R.string.cat_nature),
    AVENTURA(R.string.cat_adventure),
    GASTRONOMIA(R.string.cat_food)
}

data class Place(
    val id: String,
    val category: Category,
    val lat: Double,
    val lon: Double,
    val photo: String,
    val durationMin: Int,
    val price: LText,
    val bestTime: LText,
    val name: LText,
    val tagline: LText,
    val description: LText,
    val history: LText,
    val tip: LText
)

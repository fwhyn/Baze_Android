package com.fwhyn.app.deandro.feature.presentation.learnnav

data class Product(
    val id: Int,
    val name: String,
)

val products = listOf(
    Product(1, "Kopi"),
    Product(2, "Teh"),
    Product(3, "Susu")
)
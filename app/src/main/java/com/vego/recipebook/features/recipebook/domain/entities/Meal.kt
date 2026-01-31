package com.vego.recipebook.features.recipebook.domain.entities


data class Meal(
    val id: String,
    val name: String,
    val instructions: String,
    val imageUrl: String
)

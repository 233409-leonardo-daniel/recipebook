package com.vego.recipebook.features.recipebook.data.datasources.remote.mapper

import com.vego.recipebook.features.recipebook.data.datasources.remote.model.MealDto
import com.vego.recipebook.features.recipebook.domain.entities.Meal

fun MealDto.toDomain(): Meal {
    return Meal(
        id = id,
        name = name,
        instructions = instructions,
        imageUrl = imageUrl
    )
}

package com.vego.recipebook.features.recipebook.domain.repositories


import com.vego.recipebook.features.recipebook.domain.entities.Meal

interface MealsRepository {
    suspend fun searchMealByName(mealName: String): List<Meal>
    suspend fun getMeals(): List<Meal>
}

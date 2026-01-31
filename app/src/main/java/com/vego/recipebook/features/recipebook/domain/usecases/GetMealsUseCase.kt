package com.vego.recipebook.features.recipebook.domain.usecases

import com.vego.recipebook.features.recipebook.domain.entities.Meal
import com.vego.recipebook.features.recipebook.domain.repositories.MealsRepository

class GetMealsUseCase(
    private val repository: MealsRepository
) {
    suspend operator fun invoke(): List<Meal> {
        return repository.getMeals()
    }
}

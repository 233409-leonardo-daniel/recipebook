package com.vego.recipebook.features.recipebook.domain.usecases

import com.vego.recipebook.features.recipebook.domain.repositories.MealsRepository

class SearchMealByNameUseCase(private val repository: MealsRepository) {
    suspend operator fun invoke(mealName: String) = repository.searchMealByName(mealName)
}

package com.vego.recipebook.features.recipebook.di

import com.vego.recipebook.core.di.AppContainer
import com.vego.recipebook.features.recipebook.domain.usecases.GetMealsUseCase
import com.vego.recipebook.features.recipebook.domain.usecases.SearchMealByNameUseCase
import com.vego.recipebook.features.recipebook.presentation.viewmodels.MealsViewModelFactory

class RecipeModule(private val appContainer: AppContainer) {

    private fun provideSearchMealByNameUseCase(): SearchMealByNameUseCase {
        return SearchMealByNameUseCase(appContainer.mealsRepository)
    }

    private fun provideGetMealsUseCase(): GetMealsUseCase {
        return GetMealsUseCase(appContainer.mealsRepository)
    }

    fun provideMealsViewModelFactory(): MealsViewModelFactory {
        return MealsViewModelFactory(
            searchMealByNameUseCase = provideSearchMealByNameUseCase(),
            getMealsUseCase = provideGetMealsUseCase()
        )
    }
}

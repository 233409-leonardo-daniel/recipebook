package com.vego.recipebook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.vego.recipebook.core.di.AppContainer
import com.vego.recipebook.core.ui.theme.RecipebookTheme
import com.vego.recipebook.features.recipebook.di.RecipeModule
import com.vego.recipebook.features.recipebook.presentation.screens.MealsScreen

class MainActivity : ComponentActivity() {

    lateinit var appContainer: AppContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appContainer = AppContainer(context = this)
        val recipeModule = RecipeModule(appContainer)
        enableEdgeToEdge()
        setContent {
            RecipebookTheme {
                MealsScreen(factory = recipeModule.provideMealsViewModelFactory())
            }
        }
    }
}
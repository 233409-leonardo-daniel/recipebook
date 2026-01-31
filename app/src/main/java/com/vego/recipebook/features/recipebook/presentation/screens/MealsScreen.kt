package com.vego.recipebook.features.recipebook.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.vego.recipebook.features.recipebook.domain.entities.Meal
import com.vego.recipebook.features.recipebook.domain.repositories.MealsRepository
import com.vego.recipebook.features.recipebook.domain.usecases.GetMealsUseCase
import com.vego.recipebook.features.recipebook.domain.usecases.SearchMealByNameUseCase
import com.vego.recipebook.features.recipebook.presentation.components.MealCard
import com.vego.recipebook.features.recipebook.presentation.viewmodels.MealsViewModel
import com.vego.recipebook.features.recipebook.presentation.viewmodels.MealsViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealsScreen(
    factory: MealsViewModelFactory
) {

    val viewModel: MealsViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Recipe Book", fontWeight = FontWeight.ExtraBold) }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                when {
                    uiState.isLoading -> {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    }

                    uiState.error != null -> {
                        Text(
                            text = uiState.error ?: "Error",
                            modifier = Modifier.align(Alignment.Center),
                            color = Color.Red
                        )
                    }

                    else -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(8.dp)
                        ) {
                            items(uiState.meals) { meal ->
                                MealCard(
                                    name = meal.name,
                                    instructions = meal.instructions,
                                    imageUrl = meal.imageUrl
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MealsScreenPreview() {
    val factory = MealsViewModelFactory(
        searchMealByNameUseCase = SearchMealByNameUseCase(
            repository = object : MealsRepository {
                override suspend fun searchMealByName(name: String): List<Meal> {
                    return emptyList()
                }
            }
        ),
        getMealsUseCase = GetMealsUseCase(
            repository = object : MealsRepository {
                override suspend fun searchMealByName(name: String): List<Meal> {
                    return listOf(
                        Meal(
                            id = "1",
                            name = "Spaghetti Carbonara",
                            instructions = "1. Cook pasta. 2. Mix eggs, cheese, and pepper. 3. Combine everything.",
                            imageUrl = ""
                        ),
                        Meal(
                            id = "2",
                            name = "Chicken Alfredo",
                            instructions = "1. Cook chicken. 2. Cook pasta. 3. Make Alfredo sauce. 4. Combine everything.",
                            imageUrl = ""
                        )
                    )
                }
            }
        )
    )
    MealsScreen(factory = factory)
}

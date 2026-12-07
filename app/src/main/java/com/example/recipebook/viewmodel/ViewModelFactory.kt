package com.example.recipebook.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.recipebook.di.AppContainer

class ViewModelFactory(
    private val container: AppContainer
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        return when {

            modelClass == RecipeViewModel::class.java -> {
                RecipeViewModel(
                    container.recipeRepository
                ) as T
            }

            modelClass == RecipeDiscoveryViewModel::class.java -> {
                RecipeDiscoveryViewModel(
                    container.mealRepository
                ) as T
            }

            else -> throw IllegalArgumentException(
                "Unknown ViewModel class"
            )
        }
    }
}
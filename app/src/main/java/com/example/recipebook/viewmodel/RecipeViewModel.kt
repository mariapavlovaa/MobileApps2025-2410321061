package com.example.recipebook.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipebook.data.local.database.RecipeDatabase
import com.example.recipebook.data.local.entity.Recipe
import com.example.recipebook.data.repository.RecipeRepository
import kotlinx.coroutines.launch

class RecipeViewModel(application: Application) :
    AndroidViewModel(application) {

    private val database = RecipeDatabase.getDatabase(application)

    private val repository = RecipeRepository(
        database.recipeDao(),
        database.categoryDao()
    )

    val allRecipes = repository.allRecipes

    val favoriteRecipes = repository.favoriteRecipes
    val allCategories = repository.allCategories

    fun addRecipe(
        title: String,
        description: String,
        ingredients: String,
        instructions: String,
        category: String,
        cookingTime: Int,
        servings: Int,
        difficulty: String,
        imagePath: String? = null,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {

            val categoryId = repository.getOrCreateCategory(category)

            val recipe = Recipe(
                title = title,
                description = description,
                ingredients = ingredients,
                instructions = instructions,
                categoryId = categoryId,
                cookingTime = cookingTime,
                servings = servings,
                difficulty = difficulty,
                imagePath = imagePath
            )

            repository.insertRecipe(recipe)

            onSuccess()
        }
    }

    fun updateRecipe(
        recipe: Recipe,
        category: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            val categoryId = repository.getOrCreateCategory(category)

            val updatedRecipe = recipe.copy(
                categoryId = categoryId
            )

            repository.updateRecipe(updatedRecipe)

            onSuccess()
        }
    }

    fun deleteRecipe(recipe: Recipe) {
        viewModelScope.launch {
            repository.deleteRecipe(recipe)
        }
    }

    fun toggleFavorite(recipe: Recipe) {
        viewModelScope.launch {
            repository.updateFavorite(
                recipe.id,
                !recipe.isFavorite
            )
        }
    }
}
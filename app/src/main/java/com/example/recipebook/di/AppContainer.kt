package com.example.recipebook.di

import android.content.Context
import com.example.recipebook.data.local.database.RecipeDatabase
import com.example.recipebook.data.remote.MealApi
import com.example.recipebook.data.repository.MealRepository
import com.example.recipebook.data.repository.RecipeRepository

class AppContainer(context: Context) {

    private val database = RecipeDatabase.getDatabase(
        context.applicationContext
    )

    val recipeRepository = RecipeRepository(
        database.recipeDao(),
        database.categoryDao()
    )

    val mealRepository = MealRepository(
        MealApi()
    )
}
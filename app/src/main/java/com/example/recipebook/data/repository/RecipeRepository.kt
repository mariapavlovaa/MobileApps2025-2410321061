package com.example.recipebook.data.repository

import com.example.recipebook.data.local.dao.CategoryDao
import com.example.recipebook.data.local.dao.RecipeDao
import com.example.recipebook.data.local.entity.Category
import com.example.recipebook.data.local.entity.Recipe

class RecipeRepository(
    private val recipeDao: RecipeDao,
    private val categoryDao: CategoryDao
) {

    val allRecipes = recipeDao.getAllRecipes()

    val favoriteRecipes = recipeDao.getFavoriteRecipes()

    val allCategories = categoryDao.getAllCategories()

    suspend fun insertRecipe(recipe: Recipe): Long {
        return recipeDao.insert(recipe)
    }

    suspend fun updateRecipe(recipe: Recipe) {
        recipeDao.update(recipe)
    }

    suspend fun deleteRecipe(recipe: Recipe) {
        recipeDao.delete(recipe)
    }

    suspend fun getRecipeById(id: Long): Recipe? {
        return recipeDao.getRecipeById(id)
    }

    suspend fun updateFavorite(id: Long, isFavorite: Boolean) {
        recipeDao.updateFavorite(id, isFavorite)
    }

    suspend fun getOrCreateCategory(name: String): Long {
        val existingCategory = categoryDao.getCategoryByName(name)

        return existingCategory?.id
            ?: categoryDao.insert(Category(name = name))
    }
}
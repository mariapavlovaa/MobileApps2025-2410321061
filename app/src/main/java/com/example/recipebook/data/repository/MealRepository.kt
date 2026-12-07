package com.example.recipebook.data.repository

import com.example.recipebook.data.remote.MealApi
import com.example.recipebook.data.remote.dto.MealDto

class MealRepository(
    private val mealApi: MealApi
) {

    suspend fun searchMeals(query: String): List<MealDto> {
        return mealApi.searchMeals(query)
    }
}
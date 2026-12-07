package com.example.recipebook.data.remote

import com.example.recipebook.data.remote.dto.MealDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

class MealApi {

    private val baseUrl =
        "https://www.themealdb.com/api/json/v1/1"

    suspend fun searchMeals(query: String): List<MealDto> =
        withContext(Dispatchers.IO) {

            val encodedQuery = URLEncoder.encode(query, "UTF-8")
            val url = URL("$baseUrl/search.php?s=$encodedQuery")

            val connection = url.openConnection() as HttpURLConnection

            connection.requestMethod = "GET"
            connection.connectTimeout = 10000
            connection.readTimeout = 10000

            try {
                if (connection.responseCode != HttpURLConnection.HTTP_OK) {
                    throw Exception("Unable to load recipes.")
                }

                val response = connection.inputStream
                    .bufferedReader()
                    .use { it.readText() }

                val json = JSONObject(response)

                val meals = json.optJSONArray("meals")
                    ?: return@withContext emptyList<MealDto>()

                val results = mutableListOf<MealDto>()

                for (i in 0 until meals.length()) {

                    val meal = meals.getJSONObject(i)

                    val ingredients = mutableListOf<String>()

                    for (j in 1..20) {

                        val ingredient = meal
                            .optString("strIngredient$j", "")
                            .trim()

                        val measure = meal
                            .optString("strMeasure$j", "")
                            .trim()

                        if (
                            ingredient.isNotBlank() &&
                            ingredient != "null"
                        ) {
                            val quantity = if (measure == "null")
                                ""
                            else
                                measure

                            ingredients.add(
                                "$quantity $ingredient".trim()
                            )
                        }
                    }

                    results.add(
                        MealDto(
                            id = meal.optString("idMeal"),
                            title = meal.optString("strMeal"),
                            category = meal.optString("strCategory"),
                            instructions = meal.optString("strInstructions"),
                            imageUrl = meal.optString("strMealThumb"),
                            ingredients = ingredients
                        )
                    )
                }

                results

            } finally {
                connection.disconnect()
            }
        }
}
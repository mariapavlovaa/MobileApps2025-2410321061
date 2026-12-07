package com.example.recipebook.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipebook.data.remote.dto.MealDto
import com.example.recipebook.data.repository.MealRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RecipeDiscoveryViewModel(
    private val repository: MealRepository
) : ViewModel() {

    private val _meals = MutableStateFlow<List<MealDto>>(emptyList())
    val meals = _meals.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow("")
    val errorMessage = _errorMessage.asStateFlow()

    fun searchMeals(query: String) {

        if (_isLoading.value) return

        if (query.isBlank()) {
            _errorMessage.value = "Please enter a recipe name."
            return
        }

        viewModelScope.launch {

            _isLoading.value = true
            _errorMessage.value = ""
            _meals.value = emptyList()

            try {
                val results = repository.searchMeals(query.trim())

                _meals.value = results

                if (results.isEmpty()) {
                    _errorMessage.value = "No recipes found."
                }

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                _errorMessage.value =
                    "Unable to load recipes. Check your internet connection."

            } finally {
                _isLoading.value = false
            }
        }
    }
}
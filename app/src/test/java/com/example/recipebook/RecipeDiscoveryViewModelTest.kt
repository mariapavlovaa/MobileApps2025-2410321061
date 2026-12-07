package com.example.recipebook

import com.example.recipebook.data.remote.MealApi
import com.example.recipebook.data.repository.MealRepository
import com.example.recipebook.viewmodel.RecipeDiscoveryViewModel
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class RecipeDiscoveryViewModelTest {

    private lateinit var viewModel: RecipeDiscoveryViewModel

    @Before
    fun setUp() {
        val repository = MealRepository(MealApi())
        viewModel = RecipeDiscoveryViewModel(repository)
    }

    @Test
    fun initialRecipesAreEmpty() {
        assertTrue(viewModel.meals.value.isEmpty())
    }

    @Test
    fun initialLoadingStateIsFalse() {
        assertFalse(viewModel.isLoading.value)
    }

    @Test
    fun initialErrorMessageIsEmpty() {
        assertEquals("", viewModel.errorMessage.value)
    }

    @Test
    fun emptySearchReturnsError() {
        viewModel.searchMeals("")

        assertEquals(
            "Please enter a recipe name.",
            viewModel.errorMessage.value
        )
    }

    @Test
    fun whitespaceSearchReturnsError() {
        viewModel.searchMeals("   ")

        assertEquals(
            "Please enter a recipe name.",
            viewModel.errorMessage.value
        )
    }

    @Test
    fun invalidSearchDoesNotStartLoading() {
        viewModel.searchMeals("")

        assertFalse(viewModel.isLoading.value)
        assertTrue(viewModel.meals.value.isEmpty())
    }
}
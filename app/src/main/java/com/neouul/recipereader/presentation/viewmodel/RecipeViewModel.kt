package com.neouul.recipereader.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neouul.recipereader.domain.model.Recipe
import com.neouul.recipereader.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class RecipeViewModel(
    private val repository: RecipeRepository
) : ViewModel() {

    val recipeList: StateFlow<List<Recipe>> = repository.getBookmarkedRecipes()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun getRecipeById(id: Long): Recipe? {
        return recipeList.value.find { it.id == id }
    }
}

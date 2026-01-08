package com.neouul.recipereader.domain.repository

import com.neouul.recipereader.domain.model.Recipe
import kotlinx.coroutines.flow.Flow

interface RecipeRepository {
    fun getBookmarkedRecipes(): Flow<List<Recipe>>
}

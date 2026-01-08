package com.neouul.recipereader.data.datasource

import com.neouul.recipereader.domain.model.Recipe
import kotlinx.coroutines.flow.Flow

interface RecipeDataSource {
    fun getRecipes(): Flow<List<Recipe>>
}

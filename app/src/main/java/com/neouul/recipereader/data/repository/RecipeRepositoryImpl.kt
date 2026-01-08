package com.neouul.recipereader.data.repository

import com.neouul.recipereader.data.datasource.RecipeDataSource
import com.neouul.recipereader.domain.model.Recipe
import com.neouul.recipereader.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow

class RecipeRepositoryImpl(
    private val dataSource: RecipeDataSource
) : RecipeRepository {
    override fun getBookmarkedRecipes(): Flow<List<Recipe>> {
        return dataSource.getRecipes()
    }
}

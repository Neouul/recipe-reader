package com.neouul.recipereader.data.datasource

import android.content.Context
import android.net.Uri
import android.util.Log
import com.neouul.recipereader.domain.model.Recipe
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ContentProviderRecipeDataSource(
    private val context: Context
) : RecipeDataSource {

    companion object {
        private const val AUTHORITY = "com.survivalcoding.gangnam2kiandroidstudy.provider"
        private const val PATH = "bookmarked_recipes"
        val CONTENT_URI: Uri = Uri.parse("content://$AUTHORITY/$PATH")
    }

    override fun getRecipes(): Flow<List<Recipe>> = flow {
        val recipeList = mutableListOf<Recipe>()
        val projection = arrayOf(
            "id", "name", "category", "image", "chef", "time", "rating", "ingredientsJson"
        )

        try {
            val cursor = context.contentResolver.query(
                CONTENT_URI,
                projection,
                null,
                null,
                null
            )

            cursor?.use {
                val idIndex = it.getColumnIndexOrThrow("id")
                val nameIndex = it.getColumnIndexOrThrow("name")
                val categoryIndex = it.getColumnIndexOrThrow("category")
                val imageIndex = it.getColumnIndexOrThrow("image")
                val chefIndex = it.getColumnIndexOrThrow("chef")
                val timeIndex = it.getColumnIndexOrThrow("time")
                val ratingIndex = it.getColumnIndexOrThrow("rating")
                val ingredientsIndex = it.getColumnIndexOrThrow("ingredientsJson")

                while (it.moveToNext()) {
                    val id = it.getLong(idIndex)
                    val name = it.getString(nameIndex)
                    val category = it.getString(categoryIndex)
                    val image = it.getString(imageIndex)
                    val chef = it.getString(chefIndex)
                    val time = it.getString(timeIndex)
                    val rating = it.getDouble(ratingIndex)
                    val ingredientsJson = it.getString(ingredientsIndex)

                    recipeList.add(
                        Recipe(
                            id = id,
                            name = name,
                            category = category,
                            imageUrl = image,
                            chef = chef,
                            time = time,
                            rating = rating,
                            ingredients = ingredientsJson
                        )
                    )
                }
            }
        } catch (e: Exception) {
            Log.e("RecipeDataSource", "Error fetching recipes", e)
            // 필요시 예외를 다시 던지거나 빈 리스트 반환
        }

        emit(recipeList)
    }
}

package com.neouul.recipereader.presentation.screen.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.neouul.recipereader.domain.model.Recipe
import com.neouul.recipereader.presentation.viewmodel.RecipeViewModel
import org.koin.androidx.compose.koinViewModel

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun DetailScreen(
    recipeId: Long,
    viewModel: RecipeViewModel = koinViewModel()
) {
    val recipeList by viewModel.recipeList.collectAsState()
    val recipe = recipeList.find { it.id == recipeId }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .padding(it)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            if (recipe != null) {
                Text(text = "ID: ${recipe.id}", style = MaterialTheme.typography.bodySmall)
                Text(text = "Name: ${recipe.name}", style = MaterialTheme.typography.headlineMedium)
                Text(text = "Category: ${recipe.category}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Chef: ${recipe.chef}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Time: ${recipe.time}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Rating: ${recipe.rating}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Image URL: ${recipe.imageUrl}", style = MaterialTheme.typography.bodyMedium)
                Text(text = "\nIngredients (JSON):", style = MaterialTheme.typography.titleMedium)
                Text(text = recipe.ingredients, style = MaterialTheme.typography.bodySmall)
            } else {
                Text(text = "Recipe not found")
            }
        }
    }
}

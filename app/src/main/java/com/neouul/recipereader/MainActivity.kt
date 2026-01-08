package com.neouul.recipereader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.neouul.recipereader.core.navigation.NavigationRoot
import com.neouul.recipereader.ui.theme.RecipeReaderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipeReaderTheme {
                NavigationRoot()
            }
        }
    }
}
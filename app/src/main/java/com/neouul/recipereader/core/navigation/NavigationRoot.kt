package com.neouul.recipereader.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import com.neouul.recipereader.presentation.screen.detail.DetailScreen
import com.neouul.recipereader.presentation.screen.main.MainScreen

@Composable
fun NavigationRoot(
    modifier: Modifier = Modifier,
) {
    val topLevelBackStack = rememberNavBackStack(Route.Main)

    NavDisplay(
        modifier = modifier,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        backStack = topLevelBackStack,
        entryProvider = entryProvider {
            entry<Route.Main> {
                MainScreen(
                    onRecipeClick = { recipeId ->
                        topLevelBackStack.add(Route.Detail(recipeId))
                    }
                )
            }
            entry<Route.Detail> { route ->
                DetailScreen(recipeId = route.recipeId)
            }
        }
    )
}
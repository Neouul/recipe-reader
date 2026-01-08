package com.neouul.recipereader.core.di

import com.neouul.recipereader.data.datasource.ContentProviderRecipeDataSource
import com.neouul.recipereader.data.datasource.RecipeDataSource
import com.neouul.recipereader.data.repository.RecipeRepositoryImpl
import com.neouul.recipereader.domain.repository.RecipeRepository
import com.neouul.recipereader.presentation.viewmodel.RecipeViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single<RecipeDataSource> { ContentProviderRecipeDataSource(androidContext()) }
    single<RecipeRepository> { RecipeRepositoryImpl(get()) }
    viewModel { RecipeViewModel(get()) }
}

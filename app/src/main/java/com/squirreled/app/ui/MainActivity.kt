package com.squirreled.app.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.squirreled.app.ui.screens.ItemListScreen
import com.squirreled.app.ui.theme.SquirreledTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.squirreled.app.ui.viewmodel.ItemViewModelFactory

import com.squirreled.app.ui.viewmodel.ItemViewModel
import com.squirreled.app.domain.usecase.GetItemsUseCase
import com.squirreled.app.domain.usecase.SearchItemsUseCase
import com.squirreled.app.domain.usecase.AddItemUseCase
import com.squirreled.app.domain.repository.ItemRepository
import com.squirreled.app.data.repository.FakeItemRepository
import com.squirreled.app.data.dao.FakeItemDao

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SquirreledTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "items") {
                    composable("items") {
                        val itemDao = FakeItemDao()
                        val repository = FakeItemRepository(itemDao)
                        val factory = ItemViewModelFactory(
                            GetItemsUseCase(repository),
                            SearchItemsUseCase(repository),
                            AddItemUseCase(repository)
                        )
                        val viewModel: ItemViewModel = viewModel(factory = factory)
                        ItemListScreen(viewModel)

                    }
                }
            }
        }
    }
}

package com.squirreled.app.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import com.squirreled.app.data.repository.BoxRepository as RealBoxRepository
import com.squirreled.app.data.repository.LocationRepository as RealLocationRepository
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.squirreled.app.ui.screens.ItemListScreen
import com.squirreled.app.ui.screens.BoxListScreen
import com.squirreled.app.ui.screens.LocationListScreen
import com.squirreled.app.ui.theme.SquirreledTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.squirreled.app.ui.viewmodel.ItemViewModelFactory
import com.squirreled.app.ui.viewmodel.ItemViewModel
import com.squirreled.app.ui.viewmodel.BoxViewModelFactory
import com.squirreled.app.ui.viewmodel.BoxViewModel
import com.squirreled.app.ui.viewmodel.LocationViewModelFactory
import com.squirreled.app.ui.viewmodel.LocationViewModel
import com.squirreled.app.domain.usecase.GetItemsUseCase
import com.squirreled.app.domain.usecase.SearchItemsUseCase
import com.squirreled.app.domain.usecase.AddItemUseCase
import com.squirreled.app.domain.usecase.GetBoxesUseCase
import com.squirreled.app.domain.usecase.AddBoxUseCase
import com.squirreled.app.domain.usecase.UpdateBoxUseCase
import com.squirreled.app.domain.usecase.DeleteBoxUseCase
import com.squirreled.app.domain.usecase.GetLocationsUseCase
import com.squirreled.app.domain.usecase.AddLocationUseCase
import com.squirreled.app.domain.usecase.UpdateLocationUseCase
import com.squirreled.app.domain.usecase.DeleteLocationUseCase
import com.squirreled.app.domain.repository.ItemRepository
import com.squirreled.app.data.repository.ItemRepository as RealItemRepository
import com.squirreled.app.data.local.AppDatabase

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SquirreledTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val route = navBackStackEntry?.destination?.route
                val database = AppDatabase.getDatabase(this)
                val itemDao = database.itemDao()
                val repository = RealItemRepository(itemDao)

                val boxDao = database.boxDao()
                val boxRepository = RealBoxRepository(boxDao)

                val locationDao = database.locationDao()
                val locationRepository = RealLocationRepository(locationDao)

                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                icon = { Text("Items") },
                                label = { Text("Items") },
                                selected = route == "items",
                                onClick = { navController.navigate("items") }
                            )
                            NavigationBarItem(
                                icon = { Text("Boxes") },
                                label = { Text("Boxes") },
                                selected = route == "boxes",
                                onClick = { navController.navigate("boxes") }
                            )
                            NavigationBarItem(
                                icon = { Text("Locations") },
                                label = { Text("Locations") },
                                selected = route == "locations",
                                onClick = { navController.navigate("locations") }
                            )
                        }
                    }
                ) { padding ->
                    NavHost(navController = navController, startDestination = "items", modifier = Modifier.padding(padding)) {
                        composable("items") {
                            val factory = ItemViewModelFactory(
                                GetItemsUseCase(repository),
                                SearchItemsUseCase(repository),
                                AddItemUseCase(repository)
                            )
                            val viewModel: ItemViewModel = viewModel(factory = factory)
                            ItemListScreen(viewModel)
                        }
                        composable("boxes") {
                            val factory = BoxViewModelFactory(
                                GetBoxesUseCase(boxRepository),
                                AddBoxUseCase(boxRepository),
                                UpdateBoxUseCase(boxRepository),
                                DeleteBoxUseCase(boxRepository)
                            )
                            val viewModel: BoxViewModel = viewModel(factory = factory)
                            BoxListScreen(viewModel)
                        }
                        composable("locations") {
                            val factory = LocationViewModelFactory(
                                GetLocationsUseCase(locationRepository),
                                AddLocationUseCase(locationRepository),
                                UpdateLocationUseCase(locationRepository),
                                DeleteLocationUseCase(locationRepository)
                            )
                            val viewModel: LocationViewModel = viewModel(factory = factory)
                            LocationListScreen(viewModel)
                        }
                    }
                }
            }
        }
    }
}

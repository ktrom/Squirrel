package com.squirreled.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.squirreled.app.domain.model.Item
import com.squirreled.app.domain.usecase.GetItemsUseCase
import com.squirreled.app.domain.usecase.SearchItemsUseCase
import com.squirreled.app.domain.usecase.AddItemUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ItemUiState(
    val items: List<Item> = emptyList(),
    val isLoading: Boolean = false
)

class ItemViewModel(
    private val getItemsUseCase: GetItemsUseCase,
    private val searchItemsUseCase: SearchItemsUseCase,
    private val addItemUseCase: AddItemUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(ItemUiState())
    val uiState: StateFlow<ItemUiState> = _uiState

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val itemsState: StateFlow<List<Item>> = _searchQuery
        .flatMapLatest { query ->
            searchItemsUseCase.execute(query)
        }
        .onEach { items ->
            _uiState.update { it.copy(items = items, isLoading = false) }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun addItem(name: String, description: String, category: String, boxId: Long) {
        viewModelScope.launch {
            println("Adding item: $name")
            val newItem = Item(
                id = System.currentTimeMillis(), // Temporary unique ID
                name = name,
                description = description,
                category = category,
                boxId = boxId
            )
            addItemUseCase.execute(newItem)
            _uiState.update { it.copy(items = it.items + newItem) }
        }
    }
}

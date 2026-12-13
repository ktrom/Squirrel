package com.squirreled.app.ui.viewmodel

import android.os.Build
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.squirreled.app.domain.usecase.AddItemUseCase
import com.squirreled.app.domain.usecase.GetItemsUseCase
import com.squirreled.app.domain.usecase.SearchItemsUseCase

class ItemViewModelFactory(
    private val getItemsUseCase: GetItemsUseCase,
    private val searchItemsUseCase: SearchItemsUseCase,
    private val addItemUseCase: AddItemUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ItemViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ItemViewModel(getItemsUseCase, searchItemsUseCase, addItemUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

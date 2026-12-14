package com.squirreled.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.squirreled.app.domain.usecase.AddLocationUseCase
import com.squirreled.app.domain.usecase.GetLocationsUseCase
import com.squirreled.app.domain.usecase.UpdateLocationUseCase
import com.squirreled.app.domain.usecase.DeleteLocationUseCase

class LocationViewModelFactory(
    private val getLocationsUseCase: GetLocationsUseCase,
    private val addLocationUseCase: AddLocationUseCase,
    private val updateLocationUseCase: UpdateLocationUseCase,
    private val deleteLocationUseCase: DeleteLocationUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LocationViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LocationViewModel(getLocationsUseCase, addLocationUseCase, updateLocationUseCase, deleteLocationUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

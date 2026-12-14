package com.squirreled.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.squirreled.app.domain.model.Location
import com.squirreled.app.domain.usecase.GetLocationsUseCase
import com.squirreled.app.domain.usecase.AddLocationUseCase
import com.squirreled.app.domain.usecase.UpdateLocationUseCase
import com.squirreled.app.domain.usecase.DeleteLocationUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class LocationUiState(
    val locations: List<Location> = emptyList(),
    val isLoading: Boolean = false
)

class LocationViewModel(
    private val getLocationsUseCase: GetLocationsUseCase,
    private val addLocationUseCase: AddLocationUseCase,
    private val updateLocationUseCase: UpdateLocationUseCase,
    private val deleteLocationUseCase: DeleteLocationUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(LocationUiState())
    val uiState: StateFlow<LocationUiState> = _uiState

    val locationsState: StateFlow<List<Location>> = getLocationsUseCase().map { locations ->
        _uiState.update { it.copy(locations = locations, isLoading = false) }
        locations
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addLocation(name: String) {
        viewModelScope.launch {
            val location = addLocationUseCase.execute(name)
            _uiState.update { it.copy(locations = it.locations + location) }
        }
    }

    fun updateLocation(location: Location) {
        viewModelScope.launch {
            val updatedLocation = updateLocationUseCase.execute(location)
            _uiState.update { it.copy(locations = it.locations.map { l -> if (l.id == updatedLocation.id) updatedLocation else l }) }
        }
    }

    fun deleteLocation(location: Location) {
        viewModelScope.launch {
            deleteLocationUseCase.execute(location)
            _uiState.update { it.copy(locations = it.locations.filter { l -> l.id != location.id }) }
        }
    }
}

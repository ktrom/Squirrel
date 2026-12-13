package com.squirreled.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.squirreled.app.domain.model.Box
import com.squirreled.app.domain.usecase.AddBoxUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class BoxUiState(
    val boxes: List<Box> = emptyList(),
    val isLoading: Boolean = false
)

class BoxViewModel(
    private val addBoxUseCase: AddBoxUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(BoxUiState())
    val uiState: StateFlow<BoxUiState> = _uiState

    fun addBox(name: String, locationId: Long) {
        viewModelScope.launch {
            addBoxUseCase.execute(name, locationId)
            // Refresh boxes - in a real app, we'd observe the repository here
        }
    }
}

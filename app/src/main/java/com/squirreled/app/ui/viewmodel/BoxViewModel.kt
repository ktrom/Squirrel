package com.squirreled.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.squirreled.app.domain.model.Box
import com.squirreled.app.domain.usecase.GetBoxesUseCase
import com.squirreled.app.domain.usecase.AddBoxUseCase
import com.squirreled.app.domain.usecase.UpdateBoxUseCase
import com.squirreled.app.domain.usecase.DeleteBoxUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class BoxUiState(
    val boxes: List<Box> = emptyList(),
    val isLoading: Boolean = false
)

class BoxViewModel(
    private val getBoxesUseCase: GetBoxesUseCase,
    private val addBoxUseCase: AddBoxUseCase,
    private val updateBoxUseCase: UpdateBoxUseCase,
    private val deleteBoxUseCase: DeleteBoxUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(BoxUiState())
    val uiState: StateFlow<BoxUiState> = _uiState

    val boxesState: StateFlow<List<Box>> = getBoxesUseCase().map { boxes ->
        _uiState.update { it.copy(boxes = boxes, isLoading = false) }
        boxes
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addBox(name: String, locationId: Long) {
        viewModelScope.launch {
            val box = addBoxUseCase.execute(name, locationId)
            _uiState.update { it.copy(boxes = it.boxes + box) }
        }
    }

    fun updateBox(box: Box) {
        viewModelScope.launch {
            val updatedBox = updateBoxUseCase.execute(box)
            _uiState.update { it.copy(boxes = it.boxes.map { b -> if (b.id == updatedBox.id) updatedBox else b }) }
        }
    }

    fun deleteBox(box: Box) {
        viewModelScope.launch {
            deleteBoxUseCase.execute(box)
            _uiState.update { it.copy(boxes = it.boxes.filter { b -> b.id != box.id }) }
        }
    }
}

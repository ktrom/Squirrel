package com.squirreled.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.squirreled.app.domain.usecase.AddBoxUseCase
import com.squirreled.app.domain.usecase.GetBoxesUseCase
import com.squirreled.app.domain.usecase.UpdateBoxUseCase
import com.squirreled.app.domain.usecase.DeleteBoxUseCase

class BoxViewModelFactory(
    private val getBoxesUseCase: GetBoxesUseCase,
    private val addBoxUseCase: AddBoxUseCase,
    private val updateBoxUseCase: UpdateBoxUseCase,
    private val deleteBoxUseCase: DeleteBoxUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BoxViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BoxViewModel(getBoxesUseCase, addBoxUseCase, updateBoxUseCase, deleteBoxUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

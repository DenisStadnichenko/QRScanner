package com.qrscanner.generator

import android.graphics.Bitmap
import androidx.lifecycle.viewModelScope
import com.qrscanner.base.BaseViewModel
import com.qrscanner.domain.repository.QrStyle
import com.qrscanner.domain.usecase.GenerateQrUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class GeneratorState(
    val inputText: String = "",
    val qrBitmap: Bitmap? = null,
    val selectedStyle: QrStyle = QrStyle.DEFAULT
)

sealed class GeneratorEvent {
    data class TextChanged(val text: String) : GeneratorEvent()
    data class StyleSelected(val style: QrStyle) : GeneratorEvent()
    object GenerateClicked : GeneratorEvent()
}

sealed class GeneratorEffect {
    object Error : GeneratorEffect()
}

@HiltViewModel
class GeneratorViewModel @Inject constructor(
    private val generateQrUseCase: GenerateQrUseCase
) : 
    BaseViewModel<GeneratorState, GeneratorEvent, GeneratorEffect>(GeneratorState()) {

    override fun onEvent(event: GeneratorEvent) {
        when (event) {
            is GeneratorEvent.TextChanged -> {
                updateState { it.copy(inputText = event.text) }
            }
            is GeneratorEvent.StyleSelected -> {
                updateState { it.copy(selectedStyle = event.style) }
            }
            GeneratorEvent.GenerateClicked -> {
                if (currentState.inputText.isNotBlank()) {
                    viewModelScope.launch {
                        val bitmap = generateQrUseCase(
                            text = currentState.inputText,
                            style = currentState.selectedStyle
                        )
                        updateState { it.copy(qrBitmap = bitmap) }
                    }
                }
            }
        }
    }
}

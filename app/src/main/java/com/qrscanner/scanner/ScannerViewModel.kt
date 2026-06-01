package com.qrscanner.scanner

import com.qrscanner.base.BaseViewModel
import com.qrscanner.history.HistoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

data class ScannerState(
    val lastScannedCode: String? = null,
    val isScanning: Boolean = true
)

sealed class ScannerEvent {
    data class CodeDetected(val code: String) : ScannerEvent()
    object ToggleScanning : ScannerEvent()
    object StartScanning : ScannerEvent()
    object StopScanning : ScannerEvent()
}

sealed class ScannerEffect {
    data class ShowToast(val message: String) : ScannerEffect()
}

@HiltViewModel
class ScannerViewModel @Inject constructor(
    private val historyRepository: HistoryRepository,
    val barcodeAnalyzer: BarcodeAnalyzer
) : BaseViewModel<ScannerState, ScannerEvent, ScannerEffect>(ScannerState()) {

    init {
        barcodeAnalyzer.setOnBarcodeDetectedListener { code ->
            onEvent(ScannerEvent.CodeDetected(code))
        }
    }

    override fun onEvent(event: ScannerEvent) {
        when (event) {
            is ScannerEvent.CodeDetected -> {
                if (currentState.isScanning) {
                    updateState { it.copy(lastScannedCode = event.code, isScanning = false) }
                    historyRepository.addScanResult(event.code)
                    sendEffect(ScannerEffect.ShowToast("Detected and saved: ${event.code}"))
                }
            }
            ScannerEvent.ToggleScanning -> {
                updateState { it.copy(isScanning = !it.isScanning) }
            }
            ScannerEvent.StartScanning -> {
                updateState { it.copy(isScanning = true) }
            }
            ScannerEvent.StopScanning -> {
                updateState { it.copy(isScanning = false) }
            }
        }
    }
}

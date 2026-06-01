package com.qrscanner.scanner

import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.qrscanner.domain.usecase.ProcessImageUseCase
import javax.inject.Inject

class BarcodeAnalyzer @Inject constructor(
    private val processImageUseCase: ProcessImageUseCase
) : ImageAnalysis.Analyzer {

    private var onBarcodeDetected: ((String) -> Unit)? = null

    fun setOnBarcodeDetectedListener(listener: (String) -> Unit) {
        onBarcodeDetected = listener
    }

    override fun analyze(imageProxy: ImageProxy) {
        processImageUseCase(
            imageProxy = imageProxy,
            onSuccess = { code ->
                onBarcodeDetected?.invoke(code)
            }
        )
    }
}

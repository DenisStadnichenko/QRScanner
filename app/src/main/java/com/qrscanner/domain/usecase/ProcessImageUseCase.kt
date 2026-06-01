package com.qrscanner.domain.usecase

import androidx.camera.core.ImageProxy
import com.qrscanner.domain.repository.BarcodeScannerRepository
import javax.inject.Inject

class ProcessImageUseCase @Inject constructor(
    private val barcodeScannerRepository: BarcodeScannerRepository
) {
    operator fun invoke(
        imageProxy: ImageProxy,
        onSuccess: (String) -> Unit,
        onFailure: (Exception) -> Unit = {},
        onComplete: () -> Unit = {}
    ) {
        barcodeScannerRepository.processImage(imageProxy, onSuccess, onFailure, onComplete)
    }
}

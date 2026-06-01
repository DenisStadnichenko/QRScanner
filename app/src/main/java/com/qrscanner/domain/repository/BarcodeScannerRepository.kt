package com.qrscanner.domain.repository

import androidx.camera.core.ImageProxy

interface BarcodeScannerRepository {
    fun processImage(
        imageProxy: ImageProxy,
        onSuccess: (String) -> Unit,
        onFailure: (Exception) -> Unit,
        onComplete: () -> Unit
    )
}

package com.qrscanner.data.repository

import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.common.InputImage
import com.qrscanner.domain.repository.BarcodeScannerRepository
import javax.inject.Inject

class BarcodeScannerRepositoryImpl @Inject constructor() : BarcodeScannerRepository {
    
    private val scanner = BarcodeScanning.getClient()

    @OptIn(ExperimentalGetImage::class)
    override fun processImage(
        imageProxy: ImageProxy,
        onSuccess: (String) -> Unit,
        onFailure: (Exception) -> Unit,
        onComplete: () -> Unit
    ) {
        val mediaImage = imageProxy.image
        if (mediaImage != null) {
            val image = InputImage.fromMediaImage(mediaImage, imageProxy.imageInfo.rotationDegrees)
            scanner.process(image)
                .addOnSuccessListener { barcodes ->
                    for (barcode in barcodes) {
                        barcode.rawValue?.let { onSuccess(it) }
                    }
                }
                .addOnFailureListener {
                    onFailure(it)
                }
                .addOnCompleteListener {
                    onComplete()
                    imageProxy.close()
                }
        } else {
            onComplete()
            imageProxy.close()
        }
    }
}

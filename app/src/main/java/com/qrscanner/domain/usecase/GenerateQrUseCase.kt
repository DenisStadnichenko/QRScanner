package com.qrscanner.domain.usecase

import android.graphics.Bitmap
import com.qrscanner.domain.repository.QrRepository
import javax.inject.Inject

import com.qrscanner.domain.repository.QrStyle

class GenerateQrUseCase @Inject constructor(
    private val qrRepository: QrRepository
) {
    suspend operator fun invoke(text: String, size: Int = 512, style: QrStyle = QrStyle.DEFAULT): Bitmap? {
        return qrRepository.generateQrCode(text, size, style)
    }
}

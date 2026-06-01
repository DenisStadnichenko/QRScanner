package com.qrscanner.domain.repository

import android.graphics.Bitmap

interface QrRepository {
    suspend fun generateQrCode(text: String, size: Int, style: QrStyle = QrStyle.DEFAULT): Bitmap?
}

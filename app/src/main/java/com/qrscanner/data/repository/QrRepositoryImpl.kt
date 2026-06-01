package com.qrscanner.data.repository

import android.graphics.Bitmap
import android.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.graphics.createBitmap
import androidx.core.graphics.set
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter
import com.qrscanner.domain.repository.QrRepository
import com.qrscanner.domain.repository.QrStyle
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class QrRepositoryImpl @Inject constructor() : QrRepository {
    override suspend fun generateQrCode(text: String, size: Int, style: QrStyle): Bitmap? = withContext(Dispatchers.IO) {
        try {
            val bitMatrix = QRCodeWriter().encode(text, BarcodeFormat.QR_CODE, size, size)
            val bitmap = createBitmap(size, size, Bitmap.Config.ARGB_8888)
            val qrColor = style.color.toArgb()
            
            for (x in 0 until size) {
                for (y in 0 until size) {
                    bitmap[x, y] = if (bitMatrix[x, y]) qrColor else Color.WHITE
                }
            }
            bitmap
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}

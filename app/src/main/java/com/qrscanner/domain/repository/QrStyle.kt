package com.qrscanner.domain.repository

import androidx.compose.ui.graphics.Color

enum class QrStyle(val displayName: String, val color: Color) {
    DEFAULT("Classic (Black)", Color.Black),
    BLUE("Modern Blue", Color(0xFF2196F3)),
    RED("Energy Red", Color(0xFFF44336)),
    GREEN("Nature Green", Color(0xFF4CAF50)),
    PURPLE("Royal Purple", Color(0xFF9C27B0))
}

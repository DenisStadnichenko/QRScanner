package com.qrscanner.history

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HistoryRepository @Inject constructor() {
    private val _history = MutableStateFlow<List<String>>(emptyList())
    val history = _history.asStateFlow()

    fun addScanResult(result: String) {
        _history.value = listOf(result) + _history.value
    }

    fun clear() {
        _history.value = emptyList()
    }
}

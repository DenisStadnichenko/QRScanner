package com.qrscanner.history

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewModelScope
import com.qrscanner.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

data class HistoryState(
    val items: List<String> = emptyList()
)

sealed class HistoryEvent {
    object ClearHistory : HistoryEvent()
}

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val historyRepository: HistoryRepository
) : BaseViewModel<HistoryState, HistoryEvent, Unit>(HistoryState()) {
    
    init {
        historyRepository.history
            .onEach { items -> updateState { it.copy(items = items) } }
            .launchIn(viewModelScope)
    }

    override fun onEvent(event: HistoryEvent) {
        when (event) {
            HistoryEvent.ClearHistory -> {
                historyRepository.clear()
            }
        }
    }
}

@Composable
fun HistoryScreen(
    viewModel: HistoryViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Scan History", style = MaterialTheme.typography.headlineMedium)
            TextButton(onClick = { viewModel.onEvent(HistoryEvent.ClearHistory) }) {
                Text("Clear")
            }
        }

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(state.items) { item ->
                ListItem(
                    headlineContent = { Text(item) },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                HorizontalDivider()
            }
        }
    }
}

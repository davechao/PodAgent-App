package com.test.podcast.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.podcast.model.SummaryItem
import com.test.podcast.ui.event.UiEvent
import com.test.podcast.ui.screen.processing.ProcessingUiState
import com.test.podcast.usecase.AnalyzeEpisodeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProcessingViewModel @Inject constructor(
    private val useCase: AnalyzeEpisodeUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProcessingUiState())
    val uiState: StateFlow<ProcessingUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<UiEvent>()
    val events = _events.asSharedFlow()

    fun analyzeEpisode(
        mp3Url: String,
        onResult: (SummaryItem) -> Unit
    ) {
        viewModelScope.launch {
            try {
                showLoading(true)
                val summary = useCase(mp3Url)
                _uiState.update { it.copy(summary = summary) }
                onResult(summary)
            } catch (e: Exception) {
                _events.emit(UiEvent.ShowToast(e.message ?: "Unknown Error"))
            } finally {
                showLoading(false)
            }
        }
    }

    private fun showLoading(isLoading: Boolean) {
        _uiState.update { state -> state.copy(isLoading = isLoading) }
    }
}
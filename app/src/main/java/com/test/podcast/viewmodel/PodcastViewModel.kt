package com.test.podcast.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.podcast.model.PodcastItem
import com.test.podcast.ui.event.UiEvent
import com.test.podcast.ui.screen.podcast.PodcastUiState
import com.test.podcast.usecase.FetchPodcastUseCase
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
class PodcastViewModel @Inject constructor(
    private val useCase: FetchPodcastUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(PodcastUiState())
    val uiState: StateFlow<PodcastUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<UiEvent>()
    val events = _events.asSharedFlow()

    fun fetchPodcast(
        rssUrl: String,
        onResult: (PodcastItem) -> Unit
    ) {
        viewModelScope.launch {
            try {
                showLoading(true)
                val podcast = useCase(rssUrl)
                _uiState.update { it.copy(podcast = podcast) }
                onResult(podcast)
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
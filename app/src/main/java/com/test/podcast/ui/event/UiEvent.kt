package com.test.podcast.ui.event

sealed class UiEvent {
    data class ShowToast(val message: String) : UiEvent()
}

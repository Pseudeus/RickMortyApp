package com.example.rickmortyapp.ui.home.tabs.episodes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.rickmortyapp.domain.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class EpisodesViewModel(private val repository: Repository) : ViewModel() {

    private val _state = MutableStateFlow(EpisodesUiState())
    val state: StateFlow<EpisodesUiState> = _state.asStateFlow()

    init {
        getAllEpisodes()
    }

    fun getAllEpisodes() {
        _state.update { currentState ->
            currentState.copy(
                episodes = repository.getAllEpisodes().cachedIn(viewModelScope)
            )
        }
    }

    fun onPlaySelected(url: String) {
        _state.update { currentState ->
            currentState.copy(playVideo = url)
        }
    }

    fun onCloseVideo() {
        _state.update { currentState ->
            currentState.copy(playVideo = "")
        }
    }
}
package com.example.rickmortyapp.ui.details

import androidx.lifecycle.ViewModel
import com.example.rickmortyapp.domain.model.CharacterModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class CharacterDetailsViewModel(characterModel: CharacterModel) : ViewModel() {

    private val _uiState =
        MutableStateFlow(CharacterDetailsUiState(characterModel))
    val uiState = _uiState.asStateFlow()


}
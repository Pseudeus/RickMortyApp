package com.example.rickmortyapp.domain

import androidx.paging.PagingData
import com.example.rickmortyapp.domain.model.CharacterModel
import com.example.rickmortyapp.domain.model.CharacterOfTheDayModel
import com.example.rickmortyapp.domain.model.EpisodeModel
import kotlinx.coroutines.flow.Flow

interface Repository {
    suspend fun getRandomSingleCharacter(id: String): CharacterModel
    fun getAllCharacters(): Flow<PagingData<CharacterModel>>
    suspend fun getCharacterDb(): CharacterOfTheDayModel?
    suspend fun storeCharacterDb(character: CharacterOfTheDayModel)
    fun getAllEpisodes(): Flow<PagingData<EpisodeModel>>
}
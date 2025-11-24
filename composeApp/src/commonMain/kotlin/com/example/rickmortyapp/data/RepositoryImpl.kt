package com.example.rickmortyapp.data

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.rickmortyapp.data.database.RickMortyDatabase
import com.example.rickmortyapp.data.remote.ApiService
import com.example.rickmortyapp.data.remote.paging.CharactersPagingSource
import com.example.rickmortyapp.data.remote.paging.EpisodesPagingSource
import com.example.rickmortyapp.domain.Repository
import com.example.rickmortyapp.domain.model.CharacterModel
import com.example.rickmortyapp.domain.model.CharacterOfTheDayModel
import com.example.rickmortyapp.domain.model.EpisodeModel
import kotlinx.coroutines.flow.Flow

class RepositoryImpl(
    private val api: ApiService,
    private val charactersPagingDataSource: CharactersPagingSource,
    private val rickMortyDatabase: RickMortyDatabase,
    private val episodesPagingDataSource: EpisodesPagingSource
) : Repository {
    companion object {
        const val MAX_ITEMS = 20
        const val PREFETCH_ITEMS = 5
    }

    override suspend fun getRandomSingleCharacter(id: String): CharacterModel {
        return api.getSingleCharacter(id).toDomain()
    }

    override fun getAllCharacters(): Flow<PagingData<CharacterModel>> {
        return Pager(
            config = PagingConfig(pageSize = MAX_ITEMS, prefetchDistance = PREFETCH_ITEMS),
            pagingSourceFactory = { charactersPagingDataSource }).flow
    }

    override suspend fun getCharacterDb(): CharacterOfTheDayModel? {
        return rickMortyDatabase.getUserPreferencesDao().getCharacterOfTheDayDb()?.toDomain()
    }

    override suspend fun storeCharacterDb(character: CharacterOfTheDayModel) {
        rickMortyDatabase.getUserPreferencesDao().storeCharacterOfTheDay(character.toEntity())
    }

    override fun getAllEpisodes(): Flow<PagingData<EpisodeModel>> {
        return Pager(
            config = PagingConfig(pageSize = MAX_ITEMS, prefetchDistance = PREFETCH_ITEMS),
            pagingSourceFactory = { episodesPagingDataSource }
        ).flow
    }
}
package com.example.rickmortyapp.domain

import com.example.rickmortyapp.data.database.entity.CharacterOfTheDayEntity
import com.example.rickmortyapp.domain.model.CharacterModel
import com.example.rickmortyapp.domain.model.CharacterOfTheDayModel
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

class GetRandomCharacterUseCase(private val repository: Repository) {

    suspend operator fun invoke(): CharacterModel {

        val characterOfTheDay = repository.getCharacterDb()
        val currentDay = getCurrentDayOfTheYear()

        return if (characterOfTheDay != null && characterOfTheDay.selectedDay == currentDay) {
            characterOfTheDay.characterModel
        } else {
            val result = generateRandomCharacter()
            repository.storeCharacterDb(
                CharacterOfTheDayModel(
                    characterModel = result,
                    selectedDay = currentDay
                )
            )
            result
        }
    }

    private suspend fun generateRandomCharacter(): CharacterModel {
        val random = (1..826).random()
        return repository.getRandomSingleCharacter(random.toString())
    }

    @OptIn(ExperimentalTime::class)
    private fun getCurrentDayOfTheYear(): Int {
        val instant = Clock.System.now()
        val localTime = instant.toLocalDateTime(TimeZone.currentSystemDefault())
        return localTime.dayOfYear
    }
}
package com.example.rickmortyapp.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.rickmortyapp.data.database.entity.CharacterOfTheDayEntity

@Dao
interface UserPreferencesDao {
    @Query("SELECT * FROM characters_of_the_day")
    suspend fun getCharacterOfTheDayDb(): CharacterOfTheDayEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun storeCharacterOfTheDay(character: CharacterOfTheDayEntity): Long
}
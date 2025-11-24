package com.example.rickmortyapp.data.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.rickmortyapp.domain.model.CharacterModel
import com.example.rickmortyapp.domain.model.CharacterOfTheDayModel

@Entity(tableName = "characters_of_the_day")
data class CharacterOfTheDayEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: Long = 0,
    @ColumnInfo("is_alive")
    val isAlive: Boolean,
    val image: String,
    val name: String,
    @ColumnInfo("selected_date")
    val selectedDate: Int
) {
    fun toDomain(): CharacterOfTheDayModel {
        return CharacterOfTheDayModel(
            characterModel = CharacterModel(id = id.toInt(), name = name, isAlive = isAlive, image = image),
            selectedDay = selectedDate
        )
    }
}

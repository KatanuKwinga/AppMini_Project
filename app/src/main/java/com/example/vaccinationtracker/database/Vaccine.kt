package com.example.vaccinationtracker.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "vaccines",
    foreignKeys = [ForeignKey(
        entity = Child::class,
        parentColumns = ["childId"],
        childColumns = ["childOwnerId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class Vaccine(
    @PrimaryKey(autoGenerate = true)
    val vaccineId: Long= 0,
    val childOwnerId:Long,
    val name: String,
    val scheduleDate: Long?,
    val givenDate: Long?,
    val notes: String? = null
){
    fun status(): String = when{
        givenDate != null-> "Given"
        scheduleDate != null-> "Scheduled"
        else -> "Unknown"
    }
}

package com.example.vaccinationtracker.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface VaccineDao {
    @Insert
    suspend fun insert(vaccine: Vaccine): Long

    @Query("SELECT * FROM vaccines WHERE childOwnerId = :childId")
    suspend fun getVaccineForChild(childId: Long): List<Vaccine>

}
package com.example.vaccinationtracker.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ParentDao {
    @Insert
    suspend fun insert(parent: Parent)

    @Query("Select * FROM parents WHERE parentId = :id LIMIT 1")
    suspend fun getParentById(id: String): Parent?
}
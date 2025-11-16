package com.example.vaccinationtracker.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ChildDao {
    @Insert
    suspend fun insert(child: Child): Long

    @Query("SELECT * FROM children WHERE parentOwnerId = :parentId")
    suspend fun getChildrenForParent(parentId: String): List<Child>

    @Query("SELECT * FROM children WHERE childId= :childId LIMIT 1")
    suspend fun getChildById(childId: Long): Child?
}
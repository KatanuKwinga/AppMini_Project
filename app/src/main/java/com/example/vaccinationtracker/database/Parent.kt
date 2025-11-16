package com.example.vaccinationtracker.database

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "parents")
data class Parent (
    @PrimaryKey val parentId: String, //national ID
    val password: String,
    val name: String? =null,
    val phone: String? =null
)
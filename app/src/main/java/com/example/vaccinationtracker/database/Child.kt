package com.example.vaccinationtracker.database


import android.os.Build
import androidx.annotation.RequiresApi
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.time.Instant
import java.time.LocalDate
import java.time.Period
import java.time.ZoneId

@Entity(
    tableName = "children",
    foreignKeys = [ForeignKey(
        entity = Parent::class,
        parentColumns = ["parentId"],
        ["parentOwnerId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class Child(
    @PrimaryKey(autoGenerate = true) val childId: Long =0,
    val parentOwnerId: String,
    val name: String,
    val dob: Long,
    val gender: String,
    val weightKg: Float,
    val heightCm: Float
){
    @RequiresApi(Build.VERSION_CODES.O)
    fun ageYears(now: Long= System.currentTimeMillis()):Int{
        val birth = Instant.ofEpochMilli(dob).atZone(ZoneId.systemDefault()).toLocalDate()
        val today = Instant.ofEpochMilli(now).atZone(ZoneId.systemDefault()).toLocalDate()
        return Period.between(birth,today).years
    }
}

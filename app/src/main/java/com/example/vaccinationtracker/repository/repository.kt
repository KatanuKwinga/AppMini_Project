package com.example.vaccinationtracker.repository

import com.example.vaccinationtracker.database.AppDatabase
import com.example.vaccinationtracker.database.Parent
import com.example.vaccinationtracker.database.Child
import com.example.vaccinationtracker.database.Vaccine


class Repository(private val db: AppDatabase) {
    //parent operations
    suspend fun getParentById(parentId: String): Parent?{
        return db.parentDao().getParentById(parentId)
    }

    //child operations
    suspend fun getChildrenForParent(parentId: String): List<Child> {
        return db.childDao().getChildrenForParent(parentId)
    }
    suspend fun getChildById(childId: Long): Child? {
        return db.childDao().getChildById(childId)
    }



    //vaccines
    suspend fun getVaccinesForChild(childId: Long): List<Vaccine> {
        return db.vaccineDao().getVaccineForChild(childId)
    }
}
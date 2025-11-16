package com.example.vaccinationtracker

data class Child(
    val id: String,
    val name: String,
    val gender: String,
    val dateOfBirth: String,
    val age: String,
    val weight: String,
    val height: String
)

data class Vaccine(
    val name: String,
    val date: String,
    val status: String
)

data class VaccinationRecord(
    val child: Child,
    val completedVaccines: List<Vaccine>,
    val upcomingVaccines: List<Vaccine>
)

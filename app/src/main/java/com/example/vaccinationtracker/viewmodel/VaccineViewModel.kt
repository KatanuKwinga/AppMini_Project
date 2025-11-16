package com.example.vaccinationtracker.viewmodel

import android.view.View
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vaccinationtracker.database.Vaccine
import com.example.vaccinationtracker.repository.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch



//fetches vaccines related to a child
class VaccineViewModel(private val repository: Repository) : ViewModel() {

    private val _vaccinelist = MutableStateFlow<List<Vaccine>>(emptyList())
    val vaccineList: StateFlow<List<Vaccine>> = _vaccinelist

    //loads for a specific child
    fun loadVaccines(childId: Long){
        viewModelScope.launch {
            _vaccinelist.value = repository.getVaccinesForChild(childId)
        }
    }
}
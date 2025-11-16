package com.example.vaccinationtracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vaccinationtracker.database.Child
import com.example.vaccinationtracker.repository.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

//fetches child specific details

class ChildViewModel(private val repository: Repository) : ViewModel() {
    private val _childState = MutableStateFlow<Child?>(null)
    val childState: StateFlow<Child?> = _childState

    //loads a child by Id

    fun loadChild(childId: Long){
        viewModelScope.launch {
            _childState.value = repository.getChildById(childId)
        }
    }
}
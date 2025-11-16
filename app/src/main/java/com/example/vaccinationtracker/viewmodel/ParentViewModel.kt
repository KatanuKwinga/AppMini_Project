package com.example.vaccinationtracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vaccinationtracker.database.Parent
import com.example.vaccinationtracker.database.Child
import com.example.vaccinationtracker.repository.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


//fetches the parent details and the list of children related to the parent
//Uses stateflow to expose immutable state to the UI


class ParentViewModel(private val repository: Repository) : ViewModel() {

    // Exposed read-only state to the UI
    private val _parentState = MutableStateFlow<Parent?>(null)
    val parentState: StateFlow<Parent?> = _parentState

    // List of children for a parent
    private val _childrenState = MutableStateFlow<List<Child>>(emptyList())
    val childrenState: StateFlow <List<Child>> = _childrenState

    //Fetch parent information

    fun loadParent(parentId: String) {
        viewModelScope.launch {
            _parentState.value = repository.getParentById(parentId)
        }
    }

    //Fetch children belonging to this parent
    fun loadChildren(parentId: String) {
        viewModelScope.launch {
            _childrenState.value = repository.getChildrenForParent(parentId)
        }
    }
}
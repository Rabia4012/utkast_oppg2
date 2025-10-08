package com.example.utkast_oppg2.ui.screens.list

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.utkast_oppg2.data.AppDatabase
import com.example.utkast_oppg2.data.Person
import com.example.utkast_oppg2.repositories.PersonRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PersonListViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: PersonRepository

    init {
        val dao = AppDatabase.getDatabase(application).personDao()
        repository = PersonRepository(dao)
    }

    val persons: StateFlow<List<Person>> = repository.allPersons.stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        emptyList()
    )

    fun addSampleData() {
        viewModelScope.launch {
            repository.addSampleData()
        }
    }
}
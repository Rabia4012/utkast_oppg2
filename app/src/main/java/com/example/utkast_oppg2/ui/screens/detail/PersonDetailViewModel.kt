package com.example.utkast_oppg2.ui.screens.detail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.utkast_oppg2.data.AppDatabase
import com.example.utkast_oppg2.data.Person
import com.example.utkast_oppg2.repositories.PersonRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn


class PersonDetailViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: PersonRepository

    init {
        val dao = AppDatabase.getDatabase(application).personDao()
        repository = PersonRepository(dao)
    }

    fun getPerson(id: Int): Flow<Person?> {
        return flow {
            emit(repository.getPerson(id))
        }.flowOn(Dispatchers.IO)
    }
}
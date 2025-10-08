package com.example.utkast_oppg2.repositories

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.utkast_oppg2.data.Person
import com.example.utkast_oppg2.data.PersonDao
import kotlinx.coroutines.flow.Flow


class PersonRepository(private val dao: PersonDao) {
    val allPersons: Flow<List<Person>> = dao.getAllPersons()

    suspend fun insert(person: Person) {
        dao.insert(person)
    }

    suspend fun getPerson(id: Int): Person? {
        return dao.getPersonById(id)
    }

    suspend fun addSampleData() {
        val samplePersons = listOf(
            Person(name = "Ola Nordmann", age = 30, email = "ola@example.com", phone = "12345678"),
            Person(name = "Kari Hansen", age = 25, email = "kari@example.com", phone = "87654321"),
            Person(name = "Per Olsen", age = 35, email = "per@example.com", phone = "11223344"),
            Person(name = "Anne Larsen", age = 28, email = "anne@example.com", phone = "44332211"),
            Person(name = "Lars Pedersen", age = 40, email = "lars@example.com", phone = "55667788")
        )
        samplePersons.forEach { insert(it) }
    }
}
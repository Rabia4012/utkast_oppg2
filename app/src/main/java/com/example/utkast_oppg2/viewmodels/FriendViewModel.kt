package com.example.utkast_oppg2.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.utkast_oppg2.data.Friend
import com.example.utkast_oppg2.repositories.FriendRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FriendViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = FriendRepository(
        com.example.utkast_oppg2.data.AppDatabase.getDatabase(application).friendDao()
    )

    val friends = repository.allFriends

    private val _currentFriend = MutableStateFlow<Friend?>(null)
    val currentFriend: StateFlow<Friend?> = _currentFriend.asStateFlow()

    fun addFriend(name: String, phone: String, birthday: String) {
        viewModelScope.launch {
            val friend = Friend(name = name, phone = phone, birthday = birthday)
            repository.insert(friend)
        }
    }

    fun updateFriend(id: Int, name: String, phone: String, birthday: String) {
        viewModelScope.launch {
            val friend = Friend(id = id, name = name, phone = phone, birthday = birthday)
            repository.update(friend)
        }
    }

    fun deleteFriend(friend: Friend) {
        viewModelScope.launch {
            repository.delete(friend)
        }
    }

    fun loadFriend(id: Int) {
        viewModelScope.launch {
            _currentFriend.value = repository.getFriendById(id)
        }
    }

    fun clearCurrentFriend() {
        _currentFriend.value = null
    }
}
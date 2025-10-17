package com.example.utkast_oppg2.repositories

import com.example.utkast_oppg2.data.Friend
import com.example.utkast_oppg2.data.FriendDao
import kotlinx.coroutines.flow.Flow

class FriendRepository(private val friendDao: FriendDao) {
    val allFriends: Flow<List<Friend>> = friendDao.getAllFriends()

    suspend fun insert(friend: Friend) {
        friendDao.insert(friend)
    }

    suspend fun update(friend: Friend) {
        friendDao.update(friend)
    }

    suspend fun delete(friend: Friend) {
        friendDao.delete(friend)
    }

    suspend fun getFriendById(id: Int): Friend? {
        return friendDao.getFriendById(id)
    }

    suspend fun getFriendsWithBirthdayToday(todayMonthDay: String): List<Friend> {
        return friendDao.getFriendsWithBirthdayToday(todayMonthDay)
    }
}
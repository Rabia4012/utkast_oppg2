package com.example.utkast_oppg2.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface FriendDao {
    @Insert
    suspend fun insert(friend: Friend)

    @Update
    suspend fun update(friend: Friend)

    @Delete
    suspend fun delete(friend: Friend)

    @Query("SELECT * FROM friend_table ORDER BY name")
    fun getAllFriends(): Flow<List<Friend>>

    @Query("SELECT * FROM friend_table WHERE id = :id")
    suspend fun getFriendById(id: Int): Friend?

    @Query("SELECT * FROM friend_table WHERE substr(birthday, 6) = :todayMonthDay")
    suspend fun getFriendsWithBirthdayToday(todayMonthDay: String): List<Friend>
}
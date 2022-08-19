package com.example.project_faith.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.project_faith.domain.User

@Dao
interface UserDao {
    @Insert
    fun insert(){}

    @Update
    fun update(){}

    @Query("SELECT * FROM user_table WHERE userId = :key")
    fun get(key: Long): User?

    @Query("SELECT * FROM user_table ORDER BY userId DESC")
    fun getAllUsers(): LiveData<List<User>>

    @Query("DELETE FROM user_table")
    fun clear()

    @Query("DELETE FROM user_table WHERE userId = :key")
    fun clear(key: Long)
}
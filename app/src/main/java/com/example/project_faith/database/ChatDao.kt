package com.example.project_faith.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.project_faith.domain.Chat
import com.example.project_faith.domain.Post

@Dao
interface ChatDao {
    @Insert
    fun insert(chat: Chat) {}

    @Query("SELECT * FROM chat_table WHERE chatId = :key")
    fun get(key: Long): Chat?

    @Query("SELECT * FROM chat_table ORDER BY chatId DESC LIMIT 1")
    fun getLatest(): Chat?

    /**
     * LiveData in RoomDB
     *      The LiveData gets updated when the database gets updated
     *      Only have to call it once
     *      No need to specify an observer
     *      Data changes?
     *          UI updates itself and shows updated data
     *          We don't have to call for the updated data again
     *      Saves us time and bugs
     */
    @Query("SELECT * FROM chat_table ORDER BY chatId DESC")
    fun getAllChats(): LiveData<List<Chat>>
}
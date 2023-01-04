package com.example.project_faith.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.project_faith.domain.Conversation
import com.example.project_faith.domain.Post

@Dao
interface ConversationDao {
    @Insert
    fun insert(conversation: Conversation){}

    @Update
    fun update(conversation: Conversation){}

    @Query("SELECT * FROM conversation_table WHERE conversationId = :key")
    fun get(key: Long): Conversation?

    @Query("SELECT * FROM conversation_table ORDER BY conversationId DESC LIMIT 1")
    fun getLatest(): Conversation?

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
    @Query("SELECT * FROM conversation_table ORDER BY conversationId DESC")
    fun getAllConversations(): LiveData<List<Conversation>>

    @Query("DELETE FROM conversation_table")
    fun clear()

    @Query("DELETE FROM conversation_table WHERE conversationId  = :key")
    fun clear(key: Long)

    //Get number of conversations present
    @Query("SELECT COUNT(*) FROM conversation_table")
    fun numberOfConvos(): Int
}
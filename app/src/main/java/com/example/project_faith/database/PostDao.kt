package com.example.project_faith.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.project_faith.domain.Post

@Dao
interface PostDao {
    @Insert
    fun insert(post: Post){}

    @Update
    fun update(post: Post){}

    @Query("SELECT * FROM post_table WHERE postId = :key")
    fun get(key: Long): Post?

    @Query("SELECT * FROM post_table ORDER BY postId DESC LIMIT 1")
    fun getLatest(): Post?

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
    @Query("SELECT * FROM post_table ORDER BY postId DESC")
    fun getAllPosts(): LiveData<List<Post>>

    @Query("DELETE FROM post_table")
    fun clear()

    @Query("DELETE FROM post_table WHERE postId = :key")
    fun clear(key: Long)

    //Get number of posts present
    @Query("SELECT COUNT(*) FROM conversation_table")
    fun numberOfPosts(): Int
}
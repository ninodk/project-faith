package com.example.project_faith.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.project_faith.domain.Comment

@Dao
interface CommentDao {
    @Insert
    fun insert(comment: Comment){}

    @Update
    fun update(comment: Comment){}

    @Query("SELECT * FROM comment_post_table WHERE commentId = :key")
    fun get(key: Long): Comment?

    @Query("SELECT * FROM comment_post_table ORDER BY commentId DESC")
    fun getAllComments(): LiveData<List<Comment>>

    @Query("DELETE FROM comment_post_table")
    fun clear()

    @Query("DELETE FROM comment_post_table WHERE commentId = :key")
    fun clear(key: Long)
}
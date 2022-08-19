package com.example.project_faith.domain

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(tableName = "user_table")
data class User(
    @PrimaryKey(autoGenerate = true)
    var userId: Long = 0L,

    @ColumnInfo(name = "username_user")
    var username: String = "",

    @ColumnInfo(name = "avatar_user")
    var avatar: String = "",

    @ColumnInfo(name = "posts_user")
    var posts: String = "",

//    @ForeignKey(entity = )
    var supervisorId: Long = 0L,
)

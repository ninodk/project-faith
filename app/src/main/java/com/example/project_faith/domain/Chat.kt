package com.example.project_faith.domain

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chat_table")
data class Chat(
    @PrimaryKey(autoGenerate = true)
    var chatId: Long = 0L,

    @ColumnInfo(name = "text_chat")
    var text: String = "",

    @ColumnInfo(name = "createdAt_chat")
    var createdAt: String = "",
    )
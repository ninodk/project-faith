package com.example.project_faith.domain

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "conversation_table")
data class Conversation (
    @PrimaryKey(autoGenerate = true)
    var conversationId: Long = 0L,

    @ColumnInfo(name = "title_conversation")
    var title: String = "",
)
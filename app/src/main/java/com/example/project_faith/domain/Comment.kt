package com.example.project_faith.domain

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(tableName = "comment_post_table")
data class Comment(
    @PrimaryKey(autoGenerate = true)
    var commentId: Long = 0L,
    //@ForeignKey()
    var postId: Long = 0L,

    @ColumnInfo(name = "text_comment")
    var text: String = "",

//    @ColumnInfo(name = "c")
//    var comment: String = "" ,

    @ColumnInfo(name = "date_comment")
    var commentPostDate: String = "",


)

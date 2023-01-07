package com.example.project_faith.domain
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "post_table")
data class Post (
    @PrimaryKey(autoGenerate = true)
    var postId: Long = 0L,

    @ColumnInfo(name = "title_post")
    var title: String = "",

    @ColumnInfo(name = "description_post")
    var description: String = "",

    @ColumnInfo(name = "picture_post")
    var postPicture: Int = 0,

    @ColumnInfo(name = "links_post")
    var links: String = "",

    @ColumnInfo(name = "date_post")
    var postDate: String = "",

    @ColumnInfo(name = "author_post")
    var author: String = "",
)
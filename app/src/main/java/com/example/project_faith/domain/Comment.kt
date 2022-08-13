package com.example.project_faith.domain

data class Comment(
    var commentId: Long = 0L,
    var postId: Long = 0L,
    var text: String = "",
    var comment: String = "" ,
    var commentPostDate: String = "",
)

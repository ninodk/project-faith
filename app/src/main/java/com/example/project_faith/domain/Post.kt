package com.example.project_faith.domain

data class Post (
    var postId: Long = 0L,
    var description: String = "",
    var postPicture: Int = 0,
    var links: String = "",
    var postDate: String = "",
)
package com.example.project_faith.domain

data class User(
    var userId: Long = 0L,
    var username: String = "",
    var avatar: String = "",
    var posts: String = "",
    var supervisorId: Long = 0L,
)

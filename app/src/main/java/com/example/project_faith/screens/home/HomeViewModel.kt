package com.example.project_faith.screens.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.project_faith.database.PostDao

class HomeViewModel(
//    private val postId: Long = 0L,
    val database: PostDao,
    application: Application
) : AndroidViewModel(application) {

}
package com.example.project_faith.screens.inbox.conversations

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.project_faith.database.ConversationDao

class ConversationViewModelFactory(
    private val database: ConversationDao,
    private val application: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(ConversationViewModel::class.java)){
            return ConversationViewModel(database, application) as T
        }
        throw IllegalArgumentException("Unknown ConversationViewModel class")
    }
}
package com.example.project_faith.screens.inbox.conversations

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.project_faith.database.ConversationDao
import com.example.project_faith.domain.Conversation

class ConversationViewModel(val database: ConversationDao, application: Application) :
    AndroidViewModel(application) {
    private val _currentConversation = MutableLiveData<Conversation>()
    val currentConversation: MutableLiveData<Conversation>
        get() = _currentConversation

    init {

    }
}
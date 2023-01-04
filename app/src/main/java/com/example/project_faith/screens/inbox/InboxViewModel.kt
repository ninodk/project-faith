package com.example.project_faith.screens.inbox

import android.app.Application
import android.util.Log
import androidx.lifecycle.*
import com.example.project_faith.database.ChatDao
import com.example.project_faith.database.ConversationDao
import com.example.project_faith.domain.Conversation

class InboxViewModel(val conversationDb: ConversationDao, val chatDb: ChatDao, application: Application) :
    AndroidViewModel(application) {

    private val _saveEvent = MutableLiveData<Boolean>()
    val saveEvent: LiveData<Boolean>
        get() = _saveEvent

//    val currentTime: LiveData<String>
//        get() = _currentTimeString
//    private val _currentTimeString = Transformations.map(currentTime) { time ->
//        DateUtils.formatElapsedTime(time)
//    }

    private val _conversations = MutableLiveData<ArrayList<Conversation>>()
    val conversations: LiveData<ArrayList<Conversation>>
        get() = _conversations

    private val _currentConversation = MutableLiveData<Conversation>()
    val currentConversation: MutableLiveData<Conversation>
        get() = _currentConversation

    init {
        Log.i("InboxViewModel", "InboxViewModel created")
        _saveEvent.value = false
    }
    override fun onCleared() {
        super.onCleared()
        Log.i("InboxViewModel", "InboxViewModel destroyed")
    }

    fun displayConversation(conversation: Conversation) {
        _currentConversation.value = conversation
    }


}
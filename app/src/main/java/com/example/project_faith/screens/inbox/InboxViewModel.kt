package com.example.project_faith.screens.inbox

import android.util.Log
import androidx.lifecycle.ViewModel

class InboxViewModel : ViewModel() {
    init{
        Log.i("InboxViewModel", "InboxViewModel created")
    }

    override fun onCleared() {
        super.onCleared()
        Log.i("InboxViewModel", "InboxViewModel destroyed")
    }
}
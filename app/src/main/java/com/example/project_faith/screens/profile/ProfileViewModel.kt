package com.example.project_faith.screens.profile

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ProfileViewModel(username: String, avatar: String) : ViewModel() {
    private val _username = MutableLiveData<String>()
    val username: LiveData<String>
        get() = _username
    private val _avatar = MutableLiveData<String>()
    val avatar: LiveData<String>
        get() = _avatar

    init{
        Log.i("ProfileViewModel", "ProfileViewModel created")
        _username.value = username
        _avatar.value = avatar
    }

    override fun onCleared() {
        super.onCleared()
        Log.i("ProfileViewModel", "ProfileViewModel destroyed")
    }
    fun edit(){
        Log.i("ProfileViewModel", "Here will happen the profile edit")
    }
}
package com.example.retrofit

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val _users =
        MutableLiveData<kotlin.collections.List<User>>()

    val users: LiveData<kotlin.collections.List<User>> = _users

    private val _user = MutableLiveData<User>()

    val user: LiveData<User> = _user

    fun getUsers() {
        viewModelScope.launch {
            try {
                _users.value = RetrofitClient.userService.getUsers()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun getUser(id: Int) {
        viewModelScope.launch {
            try {
                _user.value = RetrofitClient.userService.getUser(id)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun createUser(user: User) {
        viewModelScope.launch {
            try {
                _user.value =
                    RetrofitClient.userService.createUser(user)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
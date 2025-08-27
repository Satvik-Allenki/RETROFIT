package com.satvik.retrofit.ui.viewmodel

import androidx.lifecycle.*
import com.satvik.retrofit.data.model.User
import com.satvik.retrofit.data.repository.UserRepository
import kotlinx.coroutines.launch

sealed class UserState {
    object Loading : UserState()
    data class Success(val users: List<User>) : UserState()
    data class Error(val message: String) : UserState()
}

class UserViewModel(private val repository: UserRepository) : ViewModel() {

    private val _users = MutableLiveData<UserState>()
    val users: LiveData<UserState> = _users

    fun getUsers(page: Int = 1) {
        _users.value = UserState.Loading
        viewModelScope.launch {
            try {
                val response = repository.fetchUsers(page)
                if (response.isSuccessful && response.body() != null) {
                    _users.value = UserState.Success(response.body()!!.data)
                } else {
                    _users.value = UserState.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                _users.value = UserState.Error(e.message ?: "Unknown error")
            }
        }
    }
}

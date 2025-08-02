package com.project.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.domain.model.User
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch
import androidx.compose.runtime.setValue
import com.project.domain.repository.UserRepository
import com.project.domain.usecase.GetUsersUseCase


@HiltViewModel
class UserViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    var users by mutableStateOf<List<User>>(emptyList())
        private set

    var error by mutableStateOf<String?>(null)
    var isRefreshing by mutableStateOf(false)
        private set

    init {
        loadFromDb()
    }

    private fun loadFromDb() {
        viewModelScope.launch {
            users = getUsersUseCase.fromDb()
        }
    }

    fun refreshUsers() {
        viewModelScope.launch {
            isRefreshing = true
            try {
                users = getUsersUseCase.fromNetwork(15)
            } catch (e: Exception) {
                error = e.message
            } finally {
                isRefreshing = false
            }
        }
    }
}
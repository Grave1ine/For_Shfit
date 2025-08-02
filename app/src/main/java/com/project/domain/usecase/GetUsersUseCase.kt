package com.project.domain.usecase

import com.project.domain.model.User
import com.project.domain.repository.UserRepository
import jakarta.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val repository: UserRepository
) {
    suspend fun fromDb(): List<User> = repository.getUsersFromDb()
    suspend fun fromNetwork(count: Int): List<User> = repository.getUsersFromNetwork(count)
}

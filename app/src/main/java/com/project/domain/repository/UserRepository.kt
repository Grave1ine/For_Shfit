package com.project.domain.repository

import com.project.domain.model.User

interface UserRepository {
    suspend fun getUsersFromDb(): List<User>
    suspend fun getUsersFromNetwork(count: Int): List<User>
}

package com.project.data.repository

import com.project.data.local.UserDao
import com.project.data.local.toDomain
import com.project.data.local.toEntity
import com.project.data.remote.ApiService
import com.project.data.remote.mappers.toDomain
import com.project.domain.model.User
import com.project.domain.repository.UserRepository
import jakarta.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val dao: UserDao
) : UserRepository {

    override suspend fun getUsersFromDb(): List<User> {
        return dao.getAll().map { it.toDomain() }
    }

    override suspend fun getUsersFromNetwork(count: Int): List<User> {
        val response = api.getUsers(count)
        if (response.isSuccessful) {
            val users = response.body()?.results?.map { it.toDomain() }.orEmpty()
            // Сохраняем только 15 и удаляем старых, если надо
            dao.clear() // <== добавь метод clear() в UserDao
            dao.insertAll(users.take(15).map { it.toEntity() })
            return users.take(15)
        } else {
            throw Exception("Ошибка сервера: ${response.code()}")
        }
    }
}

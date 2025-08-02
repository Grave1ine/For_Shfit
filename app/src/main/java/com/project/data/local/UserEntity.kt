package com.project.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.project.domain.model.User

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val email: String,
    val name: String,
    val phone: String,
    val address: String,
    val photoUrl: String
)

fun User.toEntity() = UserEntity(email, name, phone, address, photoUrl)
fun UserEntity.toDomain() = User(name, email, phone, address, photoUrl)
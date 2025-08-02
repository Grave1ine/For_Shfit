package com.project.data.remote.mappers

import com.project.data.remote.dto.UserDto
import com.project.domain.model.User

fun UserDto.toDomain(): User = User(
    name = "${name.first} ${name.last}",
    email = email,
    phone = phone,
    address = "${location.street.number} ${location.street.name}, ${location.city}",
    photoUrl = picture.large
)
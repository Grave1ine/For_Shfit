package com.project.data.remote.dto

data class UserResponseDto(val results: List<UserDto>)

data class UserDto(
    val name: NameDto,
    val email: String,
    val phone: String,
    val location: LocationDto,
    val picture: PictureDto
)

data class NameDto(val first: String, val last: String)
data class LocationDto(val street: StreetDto, val city: String)
data class StreetDto(val number: Int, val name: String)
data class PictureDto(val large: String)

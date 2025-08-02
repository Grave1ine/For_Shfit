package com.project.data.remote

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
import com.project.data.remote.dto.UserResponseDto

interface ApiService {
    @GET("api/")
    suspend fun getUsers(@Query("results") count: Int): Response<UserResponseDto>
}
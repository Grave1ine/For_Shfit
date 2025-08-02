package com.project.di

import com.project.data.local.UserDao
import com.project.data.remote.ApiService
import com.project.data.repository.UserRepositoryImpl
import com.project.domain.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideUserRepository(api: ApiService, dao: UserDao): UserRepository =
        UserRepositoryImpl(api, dao)
}
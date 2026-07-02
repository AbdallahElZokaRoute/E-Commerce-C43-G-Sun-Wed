package com.route.domain.repository

import com.route.domain.model.Result
import com.route.domain.model.auth.AuthResponse
import com.route.domain.model.auth.AuthUser
import com.route.domain.model.auth.request.LoginRequestParams
import com.route.domain.model.auth.request.RegistrationRequestParams
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(params: LoginRequestParams): Flow<Result<AuthResponse>>
    suspend fun register(params: RegistrationRequestParams): Flow<Result<AuthResponse>>
    suspend fun saveToken(params: String): Flow<Result<Unit>>
    suspend fun getToken(): Flow<Result<String>>
    suspend fun clearToken(): Flow<Result<Unit>>
    suspend fun saveUserInfo(name: String, email: String): Flow<Result<Unit>>
    suspend fun getUserInfo(): Flow<Result<AuthUser>>
}

interface AuthRemoteDataSource {
    suspend fun login(params: LoginRequestParams): Flow<Result<AuthResponse>>
    suspend fun register(params: RegistrationRequestParams): Flow<Result<AuthResponse>>
}

interface AuthLocalDataSource {
    suspend fun saveToken(params: String): Flow<Result<Unit>>
    suspend fun getToken(): Flow<Result<String>>
    suspend fun clearToken(): Flow<Result<Unit>>
    suspend fun saveUserInfo(name: String, email: String): Flow<Result<Unit>>
    suspend fun getUserInfo(): Flow<Result<AuthUser>>
}
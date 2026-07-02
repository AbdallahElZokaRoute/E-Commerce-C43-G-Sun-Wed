package com.route.data.dataSource.auth.local

import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.route.data.dataSource.DataStoreKeys
import com.route.domain.model.Result
import com.route.domain.model.auth.AuthUser
import com.route.domain.repository.AuthLocalDataSource
import com.route.domain.utils.Failure
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class AuthLocalDataSourceImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : AuthLocalDataSource {
    override suspend fun saveToken(params: String): Flow<Result<Unit>> {
        return flow {
            try {
                dataStore.updateData {
                    it.toMutablePreferences().also { preferences ->
                        preferences[DataStoreKeys.TOKEN] = params
                    }
                }
                Log.e("TAG", "saveToken: Success !")
                emit(Result.Success())
            } catch (e: Exception) {
                Log.e("TAG", "saveToken: Error : ${e.message} !")
                emit(Result.Error(Failure.CustomException(e.message)))
            }
        }
    }

    override suspend fun getToken(): Flow<Result<String>> {
        return dataStore.data.map { preferences ->
            try {
                val token = preferences[DataStoreKeys.TOKEN] ?: ""
                Result.Success(token)
            } catch (e: Exception) {
                Result.Error(Failure.CustomException(e.message))
            }
        }
    }

    override suspend fun clearToken(): Flow<Result<Unit>> {
        return flow {
            try {
                dataStore.updateData {
                    it.toMutablePreferences().also { preferences ->
                        preferences.remove(DataStoreKeys.TOKEN)
                        preferences.remove(DataStoreKeys.USER_NAME)
                        preferences.remove(DataStoreKeys.USER_EMAIL)
                    }
                }
                Log.e("TAG", "clearToken: Success !")
                emit(Result.Success())
            } catch (e: Exception) {
                Log.e("TAG", "clearToken: Error : ${e.message} !")
                emit(Result.Error(Failure.CustomException(e.message)))
            }
        }
    }

    override suspend fun saveUserInfo(name: String, email: String): Flow<Result<Unit>> {
        return flow {
            try {
                dataStore.updateData {
                    it.toMutablePreferences().also { preferences ->
                        preferences[DataStoreKeys.USER_NAME] = name
                        preferences[DataStoreKeys.USER_EMAIL] = email
                    }
                }
                Log.e("TAG", "saveUserInfo: Success !")
                emit(Result.Success())
            } catch (e: Exception) {
                Log.e("TAG", "saveUserInfo: Error : ${e.message} !")
                emit(Result.Error(Failure.CustomException(e.message)))
            }
        }
    }

    override suspend fun getUserInfo(): Flow<Result<AuthUser>> {
        return dataStore.data.map { preferences ->
            try {
                val name = preferences[DataStoreKeys.USER_NAME] ?: ""
                val email = preferences[DataStoreKeys.USER_EMAIL] ?: ""
                Result.Success(AuthUser(name = name, email = email))
            } catch (e: Exception) {
                Result.Error(Failure.CustomException(e.message))
            }
        }
    }
}
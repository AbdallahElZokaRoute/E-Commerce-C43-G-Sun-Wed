package com.route.data.di

import android.util.Log
import com.route.data.dataSource.auth.local.AuthLocalDataSourceImpl
import com.route.data.model.cart.CartProductItemDM
import com.route.data.model.cart.CartProductItemDeserializer
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideHttpLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor { message ->
            Log.e("API", message)
        }.apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    @Singleton
    fun provideAuthInterceptor(
        authLocalDataSource: AuthLocalDataSourceImpl
    ): Interceptor {
        return Interceptor { chain ->
            val token = runBlocking {
                try {
                    authLocalDataSource.getToken().first().let {
                        if (it is com.route.domain.model.Result.Success) it.data else ""
                    }
                } catch (e: Exception) {
                    ""
                }
            }
            val request = chain.request().newBuilder()
                .addHeader("token", token ?: "")
                .build()
            chain.proceed(request)
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(
        httpLoggingInterceptor: HttpLoggingInterceptor,
        authInterceptor: Interceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(httpLoggingInterceptor)
            .build()
    }

    @Provides
    @Singleton
    fun provideGsonConverter(): GsonConverterFactory {
        val gson = com.google.gson.GsonBuilder()
            .registerTypeAdapter(
                CartProductItemDM::class.java,
                CartProductItemDeserializer()
            )
            .create()
        return GsonConverterFactory.create(gson)
    }

    @Provides
    @Singleton
    fun provideRetrofit(
        gsonConverterFactory: GsonConverterFactory,
        okHttpClient: OkHttpClient,
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://ecommerce.routemisr.com/api/v1/")
            .addConverterFactory(gsonConverterFactory)
            .client(okHttpClient)
            .build()
    }
}
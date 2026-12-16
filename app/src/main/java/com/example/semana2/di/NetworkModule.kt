package com.example.semana2.di

import com.example.semana2.data.remote.api.GeneroApiService
import com.example.semana2.data.remote.api.LibroApiService
import com.example.semana2.data.repository.GeneroRepositoryImpl
import com.example.semana2.data.repository.LibroRepositoryImpl
import com.example.semana2.domain.repository.GeneroRepository
import com.example.semana2.domain.repository.LibroRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private const val LIBROS_BASE_URL = "https://6i8awf09oe.execute-api.us-east-1.amazonaws.com/"
    private const val GENEROS_BASE_URL = "https://w5zrx5hfme.execute-api.us-east-1.amazonaws.com/"

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder().addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }).build()
    }

    // --- Retrofit para Libros ---
    @Provides
    @Singleton
    @LibrosRetrofit
    fun provideBooksRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(LIBROS_BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideLibroApiService(@LibrosRetrofit retrofit: Retrofit): LibroApiService {
        return retrofit.create(LibroApiService::class.java)
    }

    // --- Retrofit para Géneros ---
    @Provides
    @Singleton
    @GenerosRetrofit
    fun provideGenerosRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(GENEROS_BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideGeneroApiService(@GenerosRetrofit retrofit: Retrofit): GeneroApiService {
        return retrofit.create(GeneroApiService::class.java)
    }

    // --- Repositorio Libro---
    @Provides
    @Singleton
    fun provideLibroRepository(libroApi: LibroApiService): LibroRepository {
        return LibroRepositoryImpl(libroApi)
    }

    // --- Repositorio Genero---
    @Provides
    @Singleton
    fun provideGeneroRepository(generoApi: GeneroApiService): GeneroRepository {
        return GeneroRepositoryImpl(generoApi)
    }
}
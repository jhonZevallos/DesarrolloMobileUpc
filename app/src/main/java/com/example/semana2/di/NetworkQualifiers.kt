package com.example.semana2.di

import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class LibrosRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class GenerosRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ClientesRetrofit

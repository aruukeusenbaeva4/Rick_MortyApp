package com.example.rickmortyapp.data.data_source

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit

val networkModule = module{

}

fun createApiService(
    retrofit: Retrofit,
): ApiService{
    return retrofit.create(ApiService::class.java)
}

fun createRetrofit(
    client: OkHttpClient,
): Retrofit {
    return Retrofit.Builder()
        .client(client)
        .baseUrl("https://rickandmortyapi.com/api")
        .build()

}

fun createOkHttpClient(
    interceptor: HttpLoggingInterceptor,
): OkHttpClient{
    return OkHttpClient.Builder()
        .addInterceptor(interceptor)
        .connectTimeout(timeout = 15, unit = TimeUnit.SECONDS)
        .readTimeout(timeout = 30, unit = TimeUnit.SECONDS)
        .writeTimeout(timeout = 30, unit = TimeUnit.SECONDS)
        .callTimeout(timeout = 45, unit = TimeUnit.SECONDS)
        .build()
}

fun createHttpsLoggingInterceptor() : HttpLoggingInterceptor {
    return HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }
}
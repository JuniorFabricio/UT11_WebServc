package com.example.ut11_webservce

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface ExploradorApi
{
    @GET("users/{id}")
    suspend fun getExplorador(@Path("id") id: Int): ExploradorDto
}

object RetrofitClient {
    val api: ExploradorApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ExploradorApi::class.java)
    }
}
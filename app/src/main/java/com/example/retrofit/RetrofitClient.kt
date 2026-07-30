package com.example.retrofit

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private val retrofit : Retrofit =
        Retrofit.Builder().
        baseUrl("https://api.openweathermap.org/")
            .addConverterFactory( GsonConverterFactory.create())
            .build()
    val weatherService: IOpenWeather =
        retrofit.create(IOpenWeather::class.java)
    val userService: IUserService =
        retrofit.create(IUserService::class.java)

}
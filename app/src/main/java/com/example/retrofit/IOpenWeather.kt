package com.example.retrofit

import retrofit2.http.GET
import retrofit2.http.Query

interface IOpenWeather {

    @GET("data/2.5/forecast")
    suspend fun getForecast(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String
    ): WeatherItem
}
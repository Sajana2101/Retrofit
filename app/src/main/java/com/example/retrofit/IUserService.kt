package com.example.retrofit

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface IUserService {

    @GET("users")
    suspend fun getUsers(): kotlin.collections.List<User>

    @GET("users/{id}")
    suspend fun getUser(
        @Path("id") id: Int
    ): User

    @POST("users")
    suspend fun createUser(
        @Body request: User
    ): User
}
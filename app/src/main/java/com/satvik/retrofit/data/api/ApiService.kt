package com.satvik.retrofit.data.api

import com.satvik.retrofit.data.model.UserResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int = 1
    ): Response<UserResponse>
}

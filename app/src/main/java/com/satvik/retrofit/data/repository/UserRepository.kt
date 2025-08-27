package com.satvik.retrofit.data.repository

import com.satvik.retrofit.data.api.ApiService

class UserRepository(private val api: ApiService) {
    suspend fun fetchUsers(page: Int) = api.getUsers(page)
}

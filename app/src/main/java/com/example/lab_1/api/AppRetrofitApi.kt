package com.example.lab_1.api

import com.example.lab_1.dto.TodosResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface AppRetrofitApi {
    @GET("todos")
    suspend fun getTasks(@Query("limit") limit: Int = 15): Response<TodosResponseDto>
}
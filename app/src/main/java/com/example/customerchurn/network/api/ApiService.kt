package com.example.customerchurn.network.api

import com.example.customerchurn.network.request.CustomerChurnPayload
import com.example.customerchurn.network.response.CustomerChurnResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("/api/predict_churn")
    suspend fun predict(@Body payload: CustomerChurnPayload): CustomerChurnResponse
}

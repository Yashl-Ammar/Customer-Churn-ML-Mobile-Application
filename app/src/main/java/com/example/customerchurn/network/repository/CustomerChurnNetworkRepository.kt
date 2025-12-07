package com.example.customerchurn.network.repository

import com.example.customerchurn.network.api.ApiService
import com.example.customerchurn.network.request.CustomerChurnPayload
import com.example.customerchurn.network.response.CustomerChurnResponse
import javax.inject.Inject

class CustomerChurnNetworkRepository @Inject constructor(
    private val api: ApiService
) {
    suspend fun predictChurn(payload: CustomerChurnPayload): CustomerChurnResponse {
        return api.predict(payload)
    }
}
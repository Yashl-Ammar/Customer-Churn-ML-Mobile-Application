package com.example.customerchurn.repository

import com.example.customerchurn.network.repository.CustomerChurnNetworkRepository
import com.example.customerchurn.network.request.CustomerChurnPayload
import com.example.customerchurn.network.response.CustomerChurnResponse
import javax.inject.Inject

class CustomerChurnRepository @Inject constructor(
    private val customerChurnNetworkRepository: CustomerChurnNetworkRepository
) {
    suspend fun predictChurn(payload: CustomerChurnPayload): CustomerChurnResponse {
        return customerChurnNetworkRepository.predictChurn(payload)
    }
}
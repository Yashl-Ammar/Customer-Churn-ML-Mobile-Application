package com.example.customerchurn.network.response

data class CustomerChurnResponse(
    val majority: Int,
    val customer_lifetime_value: Float
)
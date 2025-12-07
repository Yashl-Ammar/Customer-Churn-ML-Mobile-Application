package com.example.customerchurn.ui.form

import com.example.customerchurn.network.response.CustomerChurnResponse

data class FormState(
    val isLoading: Boolean = false,
    val success: Boolean = false,
    val error: String? = null,
    val result: CustomerChurnResponse? = null
)
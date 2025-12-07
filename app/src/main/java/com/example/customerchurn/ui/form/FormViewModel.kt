package com.example.customerchurn.ui.form

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.customerchurn.network.request.CustomerChurnPayload
import com.example.customerchurn.network.response.CustomerChurnResponse
import com.example.customerchurn.repository.CustomerChurnRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FormViewModel @Inject constructor(
    private val customerChurnRepository: CustomerChurnRepository
) : ViewModel() {

    private val _state = MutableStateFlow(FormState())
    val state: StateFlow<FormState> = _state

    private val _lastResult = MutableStateFlow<CustomerChurnResponse?>(null)
    val lastResult: StateFlow<CustomerChurnResponse?> = _lastResult

    fun handleIntent(intent: FormIntent) {
        when (intent) {
            is FormIntent.Submit -> submitForm(intent.payload)
        }
    }

    private fun submitForm(data: Map<String, String>) {
        viewModelScope.launch {
            _state.value = FormState(isLoading = true)

            try {
                val payload = CustomerChurnPayload(
                    gender = data["gender"]!!,
                    SeniorCitizen = data["SeniorCitizen"]!!,
                    Partner = data["Partner"]!!,
                    Dependents = data["Dependents"]!!,
                    tenure = data["tenure"]!!.toInt(),
                    PhoneService = data["PhoneService"]!!,
                    MultipleLines = data["MultipleLines"]!!,
                    InternetService = data["InternetService"]!!,
                    OnlineSecurity = data["OnlineSecurity"]!!,
                    OnlineBackup = data["OnlineBackup"]!!,
                    DeviceProtection = data["DeviceProtection"]!!,
                    TechSupport = data["TechSupport"]!!,
                    StreamingTV = data["StreamingTV"]!!,
                    StreamingMovies = data["StreamingMovies"]!!,
                    Contract = data["Contract"]!!,
                    PaperlessBilling = data["PaperlessBilling"]!!,
                    PaymentMethod = data["PaymentMethod"]!!,
                    MonthlyCharges = data["MonthlyCharges"]!!.toFloat(),
                    TotalCharges = data["TotalCharges"]!!.toFloat()
                )

                val response = customerChurnRepository.predictChurn(payload)
                _lastResult.value = response
                _state.value = FormState(
                    success = true,
                    result = response
                )

            } catch (e: Exception) {
                _state.value = FormState(error = e.message)
            }
        }
    }

    fun clearSuccess() {
        _state.value = FormState()
        _lastResult.value = null
    }
}

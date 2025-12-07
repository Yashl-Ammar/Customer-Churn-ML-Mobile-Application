package com.example.customerchurn.network.request

data class CustomerChurnPayload(
    val gender: String,
    val SeniorCitizen: String,
    val Partner: String,
    val Dependents: String,
    val tenure: Int,
    val PhoneService: String,
    val MultipleLines: String,
    val InternetService: String,
    val OnlineSecurity: String,
    val OnlineBackup: String,
    val DeviceProtection: String,
    val TechSupport: String,
    val StreamingTV: String,
    val StreamingMovies: String,
    val Contract: String,
    val PaperlessBilling: String,
    val PaymentMethod: String,
    val MonthlyCharges: Float,
    val TotalCharges: Float
)
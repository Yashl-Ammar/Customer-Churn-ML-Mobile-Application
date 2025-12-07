package com.example.customerchurn.ui.form

sealed class FormIntent {
    data class Submit(val payload: Map<String, String>) : FormIntent()
}
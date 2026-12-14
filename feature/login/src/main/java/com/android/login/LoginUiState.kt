package com.android.login

sealed interface LoginUiState {
    data object Idle : LoginUiState
    data object Loading : LoginUiState
    data class Succes(val token: String) : LoginUiState
    data class Error(val message: String) : LoginUiState
}
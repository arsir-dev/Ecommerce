package com.android.feature.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.ecommerce.data.auth.AuthRepository
import com.arsir.data.onboarding.api.repository.OnboardingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class SplashDestination {
    LOADING,
    LOGIN,
    ONBOARDING,
    HOME
}

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val onboardingRepository: OnboardingRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _splashDestination = MutableStateFlow(SplashDestination.LOADING)
    val splashDestination: StateFlow<SplashDestination> = _splashDestination.asStateFlow()

    init {
        startSplashTimerAndCheckNavigation()
    }

    private fun startSplashTimerAndCheckNavigation() {
        viewModelScope.launch {
            // Keep the delay for the splash screen duration
            delay(3500)
            
            // 1. Check if it's the first install / onboarding
            val isFirstInstall = onboardingRepository.isFirstInstall().first()
            
            if (isFirstInstall) {
                _splashDestination.value = SplashDestination.ONBOARDING
                return@launch
            }

            // 2. Check if token exists in DataStore
            val token = authRepository.getToken().first()

            if (token.isNullOrEmpty()) {
                _splashDestination.value = SplashDestination.LOGIN
            } else {
                _splashDestination.value = SplashDestination.HOME
            }
        }
    }
}

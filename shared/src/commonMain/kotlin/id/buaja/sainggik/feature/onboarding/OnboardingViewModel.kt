package id.buaja.sainggik.feature.onboarding

import id.buaja.sainggik.core.datetime.DateTimeHelper
import id.buaja.sainggik.core.ui.base.BaseViewModel
import id.buaja.sainggik.core.utils.onSuccess
import id.buaja.sainggik.domain.usecase.configuration.SaveOnboardingConfigurationUseCase
import id.buaja.sainggik.domain.usecase.configuration.SetOnboardingCompletedUseCase
import id.buaja.sainggik.feature.onboarding.contract.OnboardingIntent
import id.buaja.sainggik.feature.onboarding.contract.OnboardingSideEffect
import id.buaja.sainggik.feature.onboarding.contract.OnboardingState

class OnboardingViewModel(
    private val setOnboardingCompletedUseCase: SetOnboardingCompletedUseCase,
    private val saveOnboardingConfigurationUseCase: SaveOnboardingConfigurationUseCase,
) : BaseViewModel<OnboardingState, OnboardingSideEffect>(
    initialState = OnboardingState(
        cyclePeriodLabel = DateTimeHelper.getCyclePeriod(
            payday = OnboardingState.DEFAULT_PAYDAY,
        ).formatLabel(),
    ),
) {
    fun onIntent(intent: OnboardingIntent) {
        when (intent) {
            is OnboardingIntent.OnPaydaySelected -> {
                selectPayday(day = intent.day)
            }

            is OnboardingIntent.OnNameChanged -> {
                updateName(name = intent.name)
            }

            OnboardingIntent.OnSkipClick -> {
                skipOnboarding()
            }

            OnboardingIntent.OnStartClick -> {
                startOnboarding()
            }
        }
    }

    private fun selectPayday(day: Int) {
        updateState {
            copy(
                selectedPayday = day,
                cyclePeriodLabel = DateTimeHelper.getCyclePeriod(
                    payday = day,
                ).formatLabel(),
            )
        }
    }

    private fun updateName(name: String) {
        launchReduceState {
            copy(name = name)
        }
    }

    private fun skipOnboarding() = intent {
        setOnboardingCompletedUseCase.invoke(
            completed = true,
        ).onSuccess {
            postSideEffect(
                sideEffect = OnboardingSideEffect.NavigateToHome,
            )
        }
    }

    private fun startOnboarding() = intent {
        saveOnboardingConfigurationUseCase.invoke(
            payday = state.selectedPayday,
            name = state.name,
        ).onSuccess {
            postSideEffect(
                sideEffect = OnboardingSideEffect.NavigateToHome,
            )
        }
    }
}

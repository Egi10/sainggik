package id.buaja.sainggik.feature.setting.contract

sealed interface SettingSideEffect {
    data object NavigateBack : SettingSideEffect
    data object NavigateToManageCategory : SettingSideEffect
    data class ShowError(val message: String) : SettingSideEffect
}

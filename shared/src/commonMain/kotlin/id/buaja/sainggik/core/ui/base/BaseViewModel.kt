package id.buaja.sainggik.core.ui.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.orbitmvi.orbit.OrbitContainerHost
import org.orbitmvi.orbit.SettingsBuilder
import org.orbitmvi.orbit.syntax.Syntax
import org.orbitmvi.orbit.viewmodel.orbitContainer

abstract class BaseViewModel<STATE : Any, SIDE_EFFECT : Any>(
    initialState: STATE,
    buildSettings: SettingsBuilder.() -> Unit = {},
    onCreate: (suspend Syntax<STATE, SIDE_EFFECT>.() -> Unit)? = null
) : OrbitContainerHost<STATE, STATE, SIDE_EFFECT>, ViewModel() {

    protected fun launchReduceState(reducer: STATE.() -> STATE) {
        viewModelScope.launch {
            subIntent { reduce { reducer(state) } }
        }
    }

    protected fun updateState(reducer: STATE.() -> STATE) {
        intent {
            reduce {
                reducer(state)
            }
        }
    }

    protected fun sideEffect(block: (STATE) -> SIDE_EFFECT) {
        intent {
            val currentState = state
            val sideEffect = block(currentState)
            postSideEffect(sideEffect)
        }
    }

    override val container = this.orbitContainer(
        initialState = initialState,
        buildSettings = buildSettings,
        onCreate = onCreate
    )
}

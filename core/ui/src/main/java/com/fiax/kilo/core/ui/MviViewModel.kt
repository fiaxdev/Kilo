package com.fiax.kilo.core.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

abstract class MviViewModel<State : UiState, Intent : UiIntent, Effect : UiEffect>(
    initialState: State
) : ViewModel() {

    private val _uiState = MutableStateFlow(initialState)
    val uiState: StateFlow<State> = _uiState.asStateFlow()

    private val _intentFlow = MutableSharedFlow<Intent>()

    private val _effectChannel = Channel<Effect>(Channel.BUFFERED)
    val effect = _effectChannel.receiveAsFlow()

    protected val currentState: State
        get() = _uiState.value

    init {
        viewModelScope.launch {
            _intentFlow.collect { intent ->
                handleIntent(intent)
            }
        }
    }

    fun sendIntent(intent: Intent) {
        viewModelScope.launch {
            _intentFlow.emit(intent)
        }
    }

    protected fun updateState(reducer: State.() -> State) {
        _uiState.value = currentState.reducer()
    }

    protected fun sendEffect(effect: Effect) {
        viewModelScope.launch {
            _effectChannel.send(effect)
        }
    }

    abstract suspend fun handleIntent(intent: Intent)
}

package com.example.masterhackathon.screens.ram_page

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.masterhackathon.util.Routes
import com.example.masterhackathon.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RamPageViewModel @Inject constructor(): ViewModel() {
    private val _uiEvent =  Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    fun popBack(){
        sendUiEvent(UiEvent.PopBackStack)
    }

    fun navigateToCacheTesting(){
        sendUiEvent(UiEvent.Navigate(Routes.CACHE_PAGE))
    }

    private fun sendUiEvent(event: UiEvent) {
        viewModelScope.launch {
            _uiEvent.send(event)
        }
    }
}
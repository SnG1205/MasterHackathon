package com.example.masterhackathon.screens.ram_page

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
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
    var firstName by mutableStateOf("") //Todo try to initialize as null to then set a Client object inside init
        private set

    private val _uiEvent =  Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init {
        viewModelScope.launch {
            //firstName = repository.getClientById(id!!).firstName
        }
    }

    fun popBack(){
        sendUiEvent(UiEvent.PopBackStack)
    }

    fun navigateToCacheTesting(){
        sendUiEvent(UiEvent.Navigate(Routes.CACHE_PAGE))
    }

    /*fun navigateToBuyShares(){
        sendUiEvent(UiEvent.Navigate(Routes.BUY_STOCK_PAGE + "?clientId=${id}"))
    }

    fun navigateToShowDepot(){
        sendUiEvent(UiEvent.Navigate(Routes.DEPOT_PAGE + "?clientId=${id}"))
    }*/

    private fun sendUiEvent(event: UiEvent) {
        viewModelScope.launch {
            _uiEvent.send(event)
        }
    }
}
package com.example.masterhackathon.screens.cpu_page

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.masterhackathon.functions.cpu.CpuTesting
import com.example.masterhackathon.util.Routes
import com.example.masterhackathon.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import okhttp3.Route
import javax.inject.Inject

@HiltViewModel
class CpuPageViewModel @Inject constructor(): ViewModel() {
    var firstName by mutableStateOf("")
        private set
    var lastName by mutableStateOf("")
        private set
    var queensNumber by mutableStateOf("")
        private set
    var duration by mutableDoubleStateOf(0.0)
        private set

    val cpuTesting = CpuTesting()

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init {
        /*viewModelScope.launch {
            if (repository.getAllClients().isEmpty()) {
                repository.insertClient(
                    Client(
                    firstName = "Serhii",
                        lastName = "Holiev",
                        address = "Home",
                        isEmployee = true
                    )
                )
            }
        }*/ //TODO delete this
    }

    fun changeFirstName(firstName: String) {
        this.firstName = firstName
    }

    fun changeLastName(lastName: String) {
        this.lastName = lastName
    }

    fun changeQueensNumber(queensNumber: String){
        this.queensNumber = queensNumber
    }

    fun clear(){
        duration = 0.0
        queensNumber = ""
        //TODO add a bool to make duration visible or invisible
    }

    /*fun navigateToNextScreen() {
        viewModelScope.launch {
            try {
                val client = repository.getClientByFullName(firstName, lastName)
                if (client.isEmployee) {
                    sendUiEvent(UiEvent.Navigate(Routes.EMPLOYEE_PAGE + "?id=${client.id}"))
                    firstName = ""
                    lastName = ""
                } else {
                    sendUiEvent(UiEvent.Navigate(Routes.USER_PAGE + "?id=${client.id}"))
                    firstName = ""
                    lastName = ""
                }
            } catch (e: Exception) {
                sendUiEvent(UiEvent.ShowSnackbar(message = "User was not found"))
            }
        }
    }*/

    fun navigateToRamTesting(){
            sendUiEvent(UiEvent.Navigate(Routes.RAM_PAGE))
            clear()
    }

    fun navigateToCacheTesting(){
        sendUiEvent(UiEvent.Navigate(Routes.CACHE_PAGE))
    }

    fun navigateToMultiTesting(){
        sendUiEvent(UiEvent.Navigate(Routes.MULTI_TASK_PAGE))
    }

    fun solveForNQueens(){
        viewModelScope.launch(Dispatchers.Default) {
            val start = System.nanoTime()
            cpuTesting.solveNQueens(queensNumber.toInt())
            val end = System.nanoTime()
            duration = (end - start).toDouble() / 1_000_000_000.0
            println(duration)
        }
    }

    private fun sendUiEvent(event: UiEvent) {
        viewModelScope.launch {
            _uiEvent.send(event)
        }
    }
}
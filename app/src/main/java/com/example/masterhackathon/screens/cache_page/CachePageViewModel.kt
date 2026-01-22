package com.example.masterhackathon.screens.cache_page

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.withTransaction
import com.example.masterhackathon.data.BenchmarkDatabase
import com.example.masterhackathon.data.Item
import com.example.masterhackathon.util.Routes
import com.example.masterhackathon.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CachePageViewModel @Inject constructor(
    private val database: BenchmarkDatabase
) : ViewModel() {
    var writeDuration by mutableDoubleStateOf(0.0)
        private set
    var readDuration by mutableDoubleStateOf(0.0)
        private set
    var amountOfEntries by mutableStateOf("")
        private set
    var dataLength by mutableStateOf("")
        private set

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    fun changeAmountOfEntries(amountOfEntries: String) {
        this.amountOfEntries = amountOfEntries
    }

    fun changeDataLength(dataLength: String) {
        this.dataLength = dataLength
    }

    init {
        viewModelScope.launch {
            database.dao.deleteAll()
        }
    }

    fun popBack() {
        sendUiEvent(UiEvent.PopBackStack)
    }

    fun measureWrite() {
        viewModelScope.launch {
            /*val measurement = measureTimeMillis {
                writeData()
            }
            Log.d("Benchmark Write", measurement.toString() + "ms")
            sendUiEvent(
                UiEvent.ShowSnackbar(
                    message = "Done writing"
                )
            )*/
            writeDuration = writeData()
        }
    }

    fun measureRead() {
        viewModelScope.launch {
            readDuration = readData()
        }
    }

    fun navigateToRam() {
        sendUiEvent(UiEvent.Navigate(Routes.RAM_PAGE))
    }


    private suspend fun writeData(): Double {
        database.dao.deleteAll()
        val payload = "x".repeat(dataLength.toInt())
        val amount = amountOfEntries.toInt()
        var diff = 1.0
        database.withTransaction {
            val items = ArrayList<Item>(amount)
            val start = System.nanoTime()

            for (i in 0 until amount) {
                items.add(
                    Item(
                        id = i,
                        value = payload,
                        timestamp = System.currentTimeMillis()
                    )
                )
            }

            database.dao.insertAll(items)
            val end = System.nanoTime()
            diff = (end - start).toDouble() / 1_000_000_000.0
        }
        return diff
    }

    private suspend fun readData(): Double {
        val start = System.nanoTime()
        database.dao.readAll()
        val end = System.nanoTime()
        return (end - start).toDouble() / 1_000_000_000.0
    }

    private fun sendUiEvent(event: UiEvent) {
        viewModelScope.launch {
            _uiEvent.send(event)
        }
    }
}
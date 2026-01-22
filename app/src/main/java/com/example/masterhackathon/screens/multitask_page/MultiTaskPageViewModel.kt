package com.example.masterhackathon.screens.multitask_page

import android.content.Context
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.withTransaction
import com.example.masterhackathon.data.BenchmarkDatabase
import com.example.masterhackathon.data.Item
import com.example.masterhackathon.functions.cpu.CpuTesting
import com.example.masterhackathon.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@HiltViewModel
class MultiTaskPageViewModel @Inject constructor(
    private val database: BenchmarkDatabase,
    @ApplicationContext private val context: Context
) : ViewModel() {
    //General
    //val emulatorFilePath = "/storage/emulated/0/Android/data/com.example.masterhackathon/files/benchmarks.csv"
    val dir = context.getExternalFilesDir(null)
    var iterations by mutableStateOf("")
        private set

    //Cache test
    var writeDuration by mutableDoubleStateOf(0.0)
        private set
    var readDuration by mutableDoubleStateOf(0.0)
        private set
    var amountOfEntries by mutableStateOf("")
        private set
    var dataLength by mutableStateOf("")
        private set

    //CPU test
    var queensNumber by mutableStateOf("")
        private set
    var executionDuration by mutableDoubleStateOf(0.0)
        private set
    val cpuTesting = CpuTesting()

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    fun changeAmountOfEntries(amountOfEntries: String) {
        this.amountOfEntries = amountOfEntries
    }

    fun changeDataLength(dataLength: String) {
        this.dataLength = dataLength
    }

    fun changeQueensNumber(queensNumber: String) {
        this.queensNumber = queensNumber
    }

    fun changeIterations(iterations: String) {
        this.iterations = iterations
    }

    fun popBack() {
        sendUiEvent(UiEvent.PopBackStack)
    }

    /*fun addHeader(){
        file.appendText("type,run,config,ms\n")
    }*/

    @RequiresApi(Build.VERSION_CODES.O)
    fun runTests() {
        Log.d("Dir", dir.toString())
        val timestamp = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"))
        val fileName = "benchmarks$timestamp.csv"
        val file = File(dir, fileName)
        file.appendText("type,run,config,ms\n")
        viewModelScope.launch(Dispatchers.Default) {
            for (i in 0 until iterations.toInt()) {
                val testDuration = solveForNQueens()
                file.appendText("nQueens, ${i},n=${queensNumber},${testDuration}\n")
            }
            for (i in 0 until iterations.toInt()) {
                val testDuration = writeData()
                file.appendText("write, ${i},amount=${amountOfEntries}|length=${dataLength},${testDuration}\n")
            }
            for (i in 0 until iterations.toInt()) {
                val testDuration = writeData()
                file.appendText("read, ${i},amount=${amountOfEntries}|length=${dataLength},${testDuration}\n")
            }
            sendUiEvent(UiEvent.ShowSnackbar(
                message = "Done testing"
            ))
        }
    }

    private fun solveForNQueens(): Double {
        val start = System.nanoTime()
        cpuTesting.solveNQueens(queensNumber.toInt())
        val end = System.nanoTime()
        return (end - start).toDouble() / 1_000_000.0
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
            diff = (end - start).toDouble() / 1_000_000.0
        }
        return diff
    }

    private suspend fun readData(): Double {
        val start = System.nanoTime()
        database.dao.readAll()
        val end = System.nanoTime()
        return (end - start).toDouble() / 1_000_000.0
    }

    private fun sendUiEvent(event: UiEvent) {
        viewModelScope.launch {
            _uiEvent.send(event)
        }
    }
}
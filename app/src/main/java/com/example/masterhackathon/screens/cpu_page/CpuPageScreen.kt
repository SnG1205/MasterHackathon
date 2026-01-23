package com.example.masterhackathon.screens.cpu_page

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.material.*
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


import androidx.hilt.navigation.compose.hiltViewModel
import com.example.masterhackathon.util.UiEvent

@Composable
fun CpuPageScreen(
    onNavigate: (UiEvent.Navigate) -> Unit,
    viewModel: CpuPageViewModel = hiltViewModel()
) {
    val scaffoldState = rememberScaffoldState()

    LaunchedEffect(key1 = true) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is UiEvent.Navigate -> onNavigate(event)
                is UiEvent.ShowSnackbar -> {
                    scaffoldState.snackbarHostState.showSnackbar(
                        message = event.message,
                        actionLabel = event.action
                    )
                }

                else -> Unit
            }
        }
    }

    Scaffold(
        scaffoldState = scaffoldState,
        topBar = {
            TopAppBar(
                elevation = 3.dp,
                backgroundColor = Color(0xFFD50000),
            ) {
                Text(
                    text = "CPU Testing",
                    style = MaterialTheme.typography.h5,
                    color = Color.White
                )
            }
        }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top,
            modifier = Modifier
                .padding(5.dp)
                .fillMaxSize()
        ) {
            Text(
                modifier = Modifier
                    .padding(0.dp, 20.dp, 0.dp, 10.dp),
                text = "Please enter amount of queens to put on the board.",
                fontWeight = FontWeight.Bold
            )
            TextField(
                modifier = Modifier
                    .padding(0.dp, 10.dp, 0.dp, 20.dp)
                    .border(0.8.dp, Color.Black, RoundedCornerShape(5)),
                colors = TextFieldDefaults.textFieldColors(
                    backgroundColor = Color.White
                ),
                value = viewModel.queensNumber,
                placeholder = {
                    Text(text = "Number of queens")
                },
                onValueChange = {
                    viewModel.changeQueensNumber(it)
                })
            OutlinedButton(
                modifier = Modifier
                    .width(170.dp)
                    .height(50.dp),
                colors = androidx.compose.material.ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFFFF176),
                ),
                border = BorderStroke(0.5.dp, Color.Black),
                shape = RoundedCornerShape(50),
                elevation = androidx.compose.material.ButtonDefaults.elevation(
                    defaultElevation = 8.dp
                ),
                onClick = { viewModel.solveForNQueens() }
            ) {
                Text(
                    text = "Run test",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Color(0xFF512DA8)
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .padding(0.dp, 20.dp, 0.dp, 10.dp)
            ) {
                Text(
                    text = "Test duration: ",
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = viewModel.duration.toString(),
                    fontWeight = FontWeight.Bold
                )
            }
            /*OutlinedButton(
                modifier = Modifier
                    .width(170.dp)
                    .height(85.dp)
                    .padding(0.dp, 15.dp, 0.dp, 15.dp),
                colors = androidx.compose.material.ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFF3E5F5),
                ),
                border = BorderStroke(0.5.dp, Color.Black),
                shape = RoundedCornerShape(50),
                elevation = androidx.compose.material.ButtonDefaults.elevation(
                    defaultElevation = 8.dp
                ),
                onClick = { viewModel.navigateToRamTesting() }
            ) {
                Text(
                    text = "To RAM testing",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = Color(0xFF424242)
                )
            }*/
            OutlinedButton(
                modifier = Modifier
                    .width(170.dp)
                    .height(55.dp),
                colors = androidx.compose.material.ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFF3E5F5),
                ),
                border = BorderStroke(0.5.dp, Color.Black),
                shape = RoundedCornerShape(50),
                elevation = androidx.compose.material.ButtonDefaults.elevation(
                    defaultElevation = 8.dp
                ),
                onClick = { viewModel.navigateToCacheTesting() }
            ) {
                Text(
                    text = "To cache testing",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = Color(0xFF424242)
                )
            }
            OutlinedButton(
                modifier = Modifier
                    .width(170.dp)
                    .height(85.dp)
                    .padding(0.dp, 15.dp, 0.dp, 15.dp),
                colors = androidx.compose.material.ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFF3E5F5),
                ),
                border = BorderStroke(0.5.dp, Color.Black),
                shape = RoundedCornerShape(50),
                elevation = androidx.compose.material.ButtonDefaults.elevation(
                    defaultElevation = 8.dp
                ),
                onClick = { viewModel.navigateToMultiTesting() }
            ) {
                Text(
                    text = "To multi testing",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = Color(0xFF424242)
                )
            }
        }
    }
}
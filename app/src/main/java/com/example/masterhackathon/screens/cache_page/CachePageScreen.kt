package com.example.masterhackathon.screens.cache_page

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.rememberScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.masterhackathon.util.UiEvent

@Composable
fun CachePageScreen(
    onPopBackStack: () -> Unit,
    onNavigate: (UiEvent.Navigate) -> Unit,
    viewModel: CachePageViewModel = hiltViewModel()
) {
    val scaffoldState = rememberScaffoldState()

    LaunchedEffect(key1 = true) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is UiEvent.PopBackStack -> onPopBackStack()
                is UiEvent.ShowSnackbar -> {
                    scaffoldState.snackbarHostState.showSnackbar(
                        message = event.message,
                        actionLabel = event.action
                    )
                }

                is UiEvent.Navigate -> onNavigate(event)
            }
        }
    }

    Scaffold(
        scaffoldState = scaffoldState,
        topBar = {
            TopAppBar(
                elevation = 3.dp,
                backgroundColor = Color(0xFF2962FF), //Todo change color
            ) {
                Row(
                    modifier = Modifier,
                    Arrangement.Absolute.Left,
                    Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Arrow Back",
                        tint = Color.Yellow,
                        modifier = Modifier.clickable {
                            viewModel.popBack()
                        })

                    Spacer(modifier = Modifier.width(20.dp))

                    Text(
                        text = "Cache testing",
                        style = MaterialTheme.typography.h5,
                        color = Color(0xFFFFEA00)
                    )
                }
            }
        }
    ) {
        Column(
            modifier = Modifier
                .padding(5.dp)
                .fillMaxSize(),
            Arrangement.Top,
            Alignment.CenterHorizontally
        ) {
            TextField(
                modifier = Modifier
                    .width(300.dp)
                    .padding(0.dp, 15.dp, 0.dp, 25.dp)
                    .border(0.8.dp, Color.Black, RoundedCornerShape(5)),
                colors = TextFieldDefaults.textFieldColors(
                    backgroundColor = Color.White
                ),
                value = viewModel.amountOfEntries,
                placeholder = {
                    Text(text = "Enter amount of entries to write")
                },
                onValueChange = {
                    viewModel.changeAmountOfEntries(it)
                }
            )
            TextField(
                modifier = Modifier
                    .width(300.dp)
                    .padding(0.dp, 15.dp, 0.dp, 25.dp)
                    .border(0.8.dp, Color.Black, RoundedCornerShape(5)),
                colors = TextFieldDefaults.textFieldColors(
                    backgroundColor = Color.White
                ),
                value = viewModel.dataLength,
                placeholder = {
                    Text(text = "Enter data length to write")
                },
                onValueChange = {
                    viewModel.changeDataLength(it)
                }
            )
            Button(
                modifier = Modifier
                    .width(170.dp)
                    .height(65.dp)
                    .padding(0.dp, 0.dp, 0.dp, 25.dp),
                colors = androidx.compose.material.ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFF3E5F5),
                    contentColor = Color(0xFF424242)
                ),
                shape = RoundedCornerShape(50),
                onClick = { viewModel.measureWrite() }
            ) {
                Text(text = "Write Data")
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .padding(0.dp, 0.dp, 0.dp, 30.dp)
            ){
                Text(
                    text = "Write duration: ",
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = viewModel.writeDuration.toString(),
                    fontWeight = FontWeight.Bold
                )
            }
            Button(
                modifier = Modifier
                    .width(170.dp)
                    .height(65.dp)
                    .padding(0.dp, 0.dp, 0.dp, 25.dp),
                colors = androidx.compose.material.ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFF3E5F5),
                    contentColor = Color(0xFF424242)
                ),
                shape = RoundedCornerShape(50),
                onClick = { viewModel.measureRead() }
            ) {
                Text(text = "Read Data")
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .padding(0.dp, 0.dp, 0.dp, 10.dp)
            ){
                Text(
                    text = "Read duration: ",
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = viewModel.readDuration.toString(),
                    fontWeight = FontWeight.Bold
                )
            }

            /*Button(
                modifier = Modifier
                    .width(170.dp)
                    .height(65.dp)
                    .padding(0.dp, 0.dp, 0.dp, 25.dp),
                colors = androidx.compose.material.ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFF3E5F5),
                    contentColor = Color(0xFF424242)
                ),
                shape = RoundedCornerShape(50),
                onClick = { viewModel.navigateToRam() }
            ) {
                Text(text = "Navigate to RAM")
            }*/
        }
    }
}
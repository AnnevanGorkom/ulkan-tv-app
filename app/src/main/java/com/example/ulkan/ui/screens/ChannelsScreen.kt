package com.example.ulkan.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.tv.material3.Card
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Text

/**
 * The main screen of the application, which displays the list of TV channels.
 *
 * This composable function observes the UI state from the [ChannelsViewModel] and displays
 * a loading indicator, an error message, or the list of channels accordingly.
 *
 * @param viewModel The view model that provides the channel data and UI state.
 */
@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun ChannelsScreen(viewModel: ChannelsViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    when (val state = uiState) {
        is ChannelsUiState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Hello World!")
                    Text("Loading...")
                }
            }
        }
        is ChannelsUiState.Success -> {
            LazyColumn {
                items(state.channels) { channel ->
                    Card(onClick = { /*TODO*/ }) {
                        Column {
                            Text(text = channel.name)
                            Text(text = channel.country)
                        }
                    }
                }
            }
        }
        is ChannelsUiState.Error -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = state.message)
            }
        }
    }
}

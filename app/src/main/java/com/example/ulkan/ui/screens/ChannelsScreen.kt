package com.example.ulkan.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.tv.material3.Card
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Text

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun ChannelsScreen(viewModel: ChannelsViewModel = viewModel()) {
    val channels by viewModel.channels.collectAsState()

    LazyColumn {
        items(channels) { channel ->
            Card(onClick = { /*TODO*/ }) {
                Column {
                    Text(text = channel.name)
                    Text(text = channel.country)
                }
            }
        }
    }
}
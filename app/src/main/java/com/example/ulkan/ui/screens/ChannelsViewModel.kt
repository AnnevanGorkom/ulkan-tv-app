package com.example.ulkan.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ulkan.Channel
import com.example.ulkan.IptvApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.IOException

/**
 * A sealed interface to represent the different states of the UI.
 */
sealed interface ChannelsUiState {
    /**
     * The UI state when the list of channels has been successfully loaded.
     *
     * @param channels The list of channels.
     */
    data class Success(val channels: List<Channel>) : ChannelsUiState

    /**
     * The UI state when an error has occurred while loading the channels.
     *
     * @param message The error message.
     */
    data class Error(val message: String) : ChannelsUiState

    /**
     * The UI state when the channels are being loaded.
     */
    object Loading : ChannelsUiState
}

/**
 * The view model for the channels screen.
 *
 * This class is responsible for fetching the list of channels from the IPTV API and exposing
 * it to the UI as a [StateFlow] of [ChannelsUiState].
 */
class ChannelsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<ChannelsUiState>(ChannelsUiState.Loading)
    val uiState: StateFlow<ChannelsUiState> = _uiState

    init {
        viewModelScope.launch {
            _uiState.value = try {
                val channels = IptvApi.retrofitService.getChannels()
                ChannelsUiState.Success(channels)
            } catch (e: IOException) {
                ChannelsUiState.Error("IOException: ${e.message}")
            } catch (e: retrofit2.HttpException) {
                ChannelsUiState.Error("HttpException: ${e.message}")
            } catch (e: Exception) {
                ChannelsUiState.Error("An unexpected error occurred: ${e.message}")
            }
        }
    }
}

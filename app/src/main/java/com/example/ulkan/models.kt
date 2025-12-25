package com.example.ulkan

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable

/**
 * A data class to represent a single IPTV channel.
 *
 * This class is used by Kotlinx Serialization to parse the JSON response from the IPTV API.
 */
@Serializable
@OptIn(InternalSerializationApi::class)
data class Channel(
    val id: String,
    val name: String,
    val alt_names: List<String>? = null,
    val network: String? = null,
    val owners: List<String>? = null,
    val country: String,
    val subdivision: String? = null,
    val city: String? = null,
    val broadcast_area: List<String>? = null,
    val languages: List<String>,
    val categories: List<String>,
    val is_nsfw: Boolean,
    val launched: String? = null,
    val closed: String? = null,
    val replaced_by: String? = null,
    val website: String? = null,
    val logo: String
)

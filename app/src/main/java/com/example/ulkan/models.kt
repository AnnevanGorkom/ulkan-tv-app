package com.example.ulkan

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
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
    val logo: String,
)

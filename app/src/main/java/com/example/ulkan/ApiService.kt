package com.example.ulkan

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET

private const val BASE_URL = "https://iptv-org.github.io/api/"

private val json = Json { ignoreUnknownKeys = true }

/**
 * A Retrofit instance that is configured to use the IPTV API.
 */
private val retrofit = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
    .build()

/**
 * The Retrofit service interface for the IPTV API.
 */
interface ApiService {
    /**
     * Fetches the list of channels from the IPTV API.
     *
     * @return A list of [Channel] objects.
     */
    @GET("channels.json")
    suspend fun getChannels(): List<Channel>
}

/**
 * A singleton object to provide access to the Retrofit service.
 */
object IptvApi {
    val retrofitService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}

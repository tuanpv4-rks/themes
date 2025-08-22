package com.rootstrap.yourAppName.data.service

import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import com.rootstrap.yourAppName.data.model.ControlData
import com.rootstrap.yourAppName.data.model.WallpaperData
import kotlinx.coroutines.tasks.await

class RemoteConfigService {
    private val remoteConfig: FirebaseRemoteConfig = FirebaseRemoteConfig.getInstance()
    private val gson = Gson()

    init {
        val configSettings = FirebaseRemoteConfigSettings.Builder()
            .setMinimumFetchIntervalInSeconds(3600) // 1 hour cache
            .build()
        remoteConfig.setConfigSettingsAsync(configSettings)
    }

    suspend fun fetchControlData(): Result<List<ControlData>> {
        return try {
            // Fetch and activate the config
            remoteConfig.fetchAndActivate().await()
            
            // Get the control_centers parameter
            val controlCentersJson = remoteConfig.getString("control_centers")
            val storageUrl = remoteConfig.getString("storage_url")
            
            // Debug logging
            println("DEBUG: controlCentersJson length: ${controlCentersJson.length}")
            println("DEBUG: controlCentersJson content: $controlCentersJson")
            println("DEBUG: storageUrl: $storageUrl")
            
            if (controlCentersJson.isNotEmpty()) {
                val controlDataList = gson.fromJson(controlCentersJson, Array<ControlData>::class.java).toList()
                println("DEBUG: Parsed ${controlDataList.size} control items")
                Result.success(controlDataList)
            } else {
                Result.failure(Exception("No control data found in Remote Config. Parameter 'control_centers' is empty."))
            }
        } catch (e: JsonSyntaxException) {
            println("DEBUG: JSON parsing error: ${e.message}")
            Result.failure(Exception("Failed to parse control data: ${e.message}"))
        } catch (e: Exception) {
            println("DEBUG: General error: ${e.message}")
            Result.failure(e)
        }
    }

    fun getStorageUrl(): String {
        return remoteConfig.getString("storage_url")
    }

    fun debugRemoteConfig() {
        println("DEBUG: Available parameters:")
        val allParams = remoteConfig.all
        allParams.forEach { (key, value) ->
            println("DEBUG: $key = ${value.asString()}")
        }
    }

    suspend fun fetchWallpapers(): Result<List<WallpaperData>> {
        return try {
            remoteConfig.fetchAndActivate().await()

            val json = remoteConfig.getString("wallpaperjsons")
            if (json.isNotEmpty()) {
                val list = gson.fromJson(json, Array<WallpaperData>::class.java).toList()
                Result.success(list)
            } else {
                Result.failure(Exception("No wallpaper data found in Remote Config. Parameter 'wallpaperjsons' is empty."))
            }
        } catch (e: JsonSyntaxException) {
            Result.failure(Exception("Failed to parse wallpaper data: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

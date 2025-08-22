package com.rootstrap.yourAppName.data.model

import com.google.gson.annotations.SerializedName

data class ControlData(
    @SerializedName("id")
    val id: String,
    @SerializedName("banner")
    val banner: String,
    @SerializedName("background")
    val background: String,
    @SerializedName("folderUrl")
    val folderUrl: String
)

data class ConfigData(
    @SerializedName("storage_url")
    val storageUrl: String,
    @SerializedName("control_centers")
    val controlCenters: List<ControlData>
)



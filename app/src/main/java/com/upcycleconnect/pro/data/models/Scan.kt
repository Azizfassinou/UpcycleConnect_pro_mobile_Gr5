package com.upcycleconnect.pro.data.models

import com.google.gson.annotations.SerializedName

data class ScanRequest(
    @SerializedName("code_barcode")
    val codeBarcode: String
)

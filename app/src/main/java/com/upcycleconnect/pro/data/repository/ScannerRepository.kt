package com.upcycleconnect.pro.data.repository

import com.upcycleconnect.pro.data.api.UpcycleApi
import com.upcycleconnect.pro.data.models.ApiMessageResponse
import com.upcycleconnect.pro.data.models.ScanRequest

class ScannerRepository(
    private val api: UpcycleApi
) {
    suspend fun scannerCodeBarcode(demandeId: Int, codeBarcode: String): ApiMessageResponse {
        return api.scannerCodeBarcode(demandeId, ScanRequest(codeBarcode))
    }


    suspend fun scannerCodeBarcodeDirect(codeBarcode: String): ApiMessageResponse {
        return api.scannerCodeBarcodeDirect(ScanRequest(codeBarcode))
    }
}

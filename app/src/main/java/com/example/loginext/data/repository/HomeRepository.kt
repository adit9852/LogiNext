package com.example.loginext.data.repository

import android.content.Context
import com.example.loginext.data.model.HomeData
import com.example.loginext.data.remote.RetrofitInstance
import com.google.gson.Gson
import com.google.gson.JsonObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class HomeRepository(private val context: Context) {

    private val apiService = RetrofitInstance.apiService
    private val gson = Gson()

    suspend fun getHomeData(): Result<HomeData> = withContext(Dispatchers.IO) {
        // Attempt live network call first
        try {
            val response = apiService.getHomeData()
            Result.success(response.data)
        } catch (e: Exception) {
            // Gracefully fall back to bundled asset
            loadFromAsset()
        }
    }

    private fun loadFromAsset(): Result<HomeData> {
        return try {
            val json = context.assets.open("mock_response.json")
                .bufferedReader()
                .use { it.readText() }
            val jsonObject = gson.fromJson(json, JsonObject::class.java)
            val data = gson.fromJson(jsonObject.getAsJsonObject("data"), HomeData::class.java)
            Result.success(data)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

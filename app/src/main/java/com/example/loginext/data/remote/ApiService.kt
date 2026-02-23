package com.example.loginext.data.remote

import com.example.loginext.data.model.HomeResponse
import retrofit2.http.GET

interface ApiService {

    @GET("0c5d380f-972a-44c9-bd11-ca5a2f154019")
    suspend fun getHomeData(): HomeResponse
}

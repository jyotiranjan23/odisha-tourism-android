package com.example.odishatourism.data.remote

import com.example.odishatourism.data.model.FeaturedDestination
import com.example.odishatourism.data.model.PaginatedResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface DestinationApi {

    @GET("api/v1/destinations/featured")
    suspend fun getFeaturedDestination(
        @Query("lang") language: String = "en"
    ): List<FeaturedDestination>

    @GET("api/v1/destinations/search")
    suspend fun searchDestinations(
        @Query("query") query: String,
        @Query("lang") language: String = "en",
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 10
    ): PaginatedResponse<FeaturedDestination>
}
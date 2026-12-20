package com.example.odishatourism.data.repository

import com.example.odishatourism.data.model.FeaturedDestination
import com.example.odishatourism.data.model.PaginatedResponse
import com.example.odishatourism.data.remote.DestinationApi


class DestinationRepository(
    private val api: DestinationApi
) {

    suspend fun getFeaturedDestination(): List<FeaturedDestination> {
        return api.getFeaturedDestination("en")
    }


    suspend fun searchDestinations(
        query: String,
        page: Int,
        size: Int = 10
    ): PaginatedResponse<FeaturedDestination> {
        return api.searchDestinations(
            query = query,
            language = "en",
            page = page,
            size = size
        )
    }

}
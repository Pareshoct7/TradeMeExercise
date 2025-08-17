package com.example.trademetest.data.repository

import com.example.trademetest.domain.model.Listing

interface ListingRepository {
    suspend fun getLatestListings(): List<Listing>
}
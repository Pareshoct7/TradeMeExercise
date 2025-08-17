package com.example.trademetest.data.repository

import com.example.trademetest.data.api.TradeMeApiService
import com.example.trademetest.domain.model.Listing
import java.util.HashMap

class ListingRepositoryImpl(private val apiService: TradeMeApiService) : ListingRepository {
    override suspend fun getLatestListings(): List<Listing> {
        HashMap<String, String>()

        val response = apiService.getLatestListings()
        return response.list.map { dto ->
            Listing(
                id = dto.listingId,
                title = dto.title,
                priceDisplay = dto.priceDisplay,
                buyNowPrice = dto.buyNowPrice,
                isClassified = dto.isClassified,
                region = dto.region,
                imageUrl = dto.pictureHref ?: ""
            )
        }
    }
}
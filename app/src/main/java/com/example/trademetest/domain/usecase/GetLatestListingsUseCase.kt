package com.example.trademetest.domain.usecase

import com.example.trademetest.data.repository.ListingRepository
import com.example.trademetest.domain.model.Listing


class GetLatestListingsUseCase(private val repository: ListingRepository) {

    suspend fun execute(): List<Listing> {
        return repository.getLatestListings()
    }
}
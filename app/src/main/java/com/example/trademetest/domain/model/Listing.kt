package com.example.trademetest.domain.model

data class Listing(
    val id: Long,
    val title: String,
    val priceDisplay: String,
    val buyNowPrice: Double?,
    val isClassified: Boolean,
    val region: String,
    val imageUrl: String
)
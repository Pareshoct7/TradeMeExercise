package com.example.trademetest.data.model

import com.google.gson.annotations.SerializedName

data class SearchResponseDto(
    @SerializedName("List")
    val list: List<ListingDto>
)

data class ListingDto(
    @SerializedName("ListingId")
    val listingId: Long,
    @SerializedName("Title")
    val title: String,
    @SerializedName("PriceDisplay")
    val priceDisplay: String,
    @SerializedName("BuyNowPrice")
    val buyNowPrice: Double?,
    @SerializedName("IsClassified")
    val isClassified: Boolean,
    @SerializedName("Region")
    val region: String,
    @SerializedName("PictureHref")
    val pictureHref: String?
)
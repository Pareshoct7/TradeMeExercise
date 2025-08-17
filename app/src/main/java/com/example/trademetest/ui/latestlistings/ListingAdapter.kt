package com.example.trademetest.ui.latestlistings

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.trademetest.databinding.ItemListingBinding
import com.example.trademetest.domain.model.Listing

class ListingAdapter(
    private val onClick: (Listing) -> Unit
) : ListAdapter<Listing, ListingAdapter.ListingViewHolder>(ListingDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListingViewHolder {
        val binding = ItemListingBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ListingViewHolder(binding, onClick)
    }

    override fun onBindViewHolder(holder: ListingViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ListingViewHolder(
        private val binding: ItemListingBinding,
        val onClick: (Listing) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(listing: Listing) {
            binding.root.setOnClickListener { onClick(listing) }
            binding.titleTextView.text = listing.title
            binding.locationTextView.text = listing.region

            // Display price based on listing type
            if (listing.isClassified) {
                binding.priceTextView.text = listing.priceDisplay
                binding.noReserveTextView.visibility = View.GONE
                binding.buyNowLabelTextView.visibility = View.GONE
            } else {
                val buyNowPriceText = listing.buyNowPrice?.let { "$it" } ?: ""
                binding.buyNowPriceTextView.text = buyNowPriceText
                binding.priceTextView.text = listing.priceDisplay
                binding.buyNowLabelTextView.visibility = if (buyNowPriceText.trim().isNotEmpty()) View.VISIBLE else View.GONE
                binding.noReserveTextView.visibility = if (buyNowPriceText.trim().isNotEmpty()) View.VISIBLE else View.GONE

            }

            Glide.with(binding.root.context)
                .load(listing.imageUrl)
                .centerCrop()
                .into(binding.listingImageView)
        }
    }
}

private object ListingDiffCallback : DiffUtil.ItemCallback<Listing>() {
    override fun areItemsTheSame(oldItem: Listing, newItem: Listing): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Listing, newItem: Listing): Boolean {
        return oldItem == newItem
    }
}
package com.example.trademetest.ui.main

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.trademetest.ui.latestlistings.LatestListingsFragment
import com.example.trademetest.ui.placeholder.PlaceholderFragment

class MainPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> LatestListingsFragment()
            1 -> PlaceholderFragment.newInstance("Watchlist")
            2 -> PlaceholderFragment.newInstance("My Trade Me")
            else -> throw IllegalStateException("Invalid fragment position")
        }
    }
}
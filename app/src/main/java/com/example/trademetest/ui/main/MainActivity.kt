package com.example.trademetest.ui.main

import android.annotation.SuppressLint
import android.graphics.PorterDuff
import android.os.Bundle
import android.view.Menu
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.example.trademetest.R
import com.example.trademetest.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupViewPager()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)

        val searchItem = menu?.findItem(R.id.action_search)
        searchItem?.icon?.setTint(getColor(R.color.tasman_500))

        val cartItem = menu?.findItem(R.id.action_cart)
        cartItem?.icon?.setTint(getColor(R.color.tasman_500))
        return true
    }

    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_search -> {
                showToast("Search clicked!")
                true
            }

            R.id.action_cart -> {
                showToast("Cart clicked!")
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private fun setupViewPager() {
        val adapter = MainPagerAdapter(this)
        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Latest listings"
                1 -> "Watchlist"
                2 -> "My Trade Me"
                else -> ""
            }
            tab.icon = when (position) {
                0 -> getDrawable(R.drawable.search)
                1 -> getDrawable(R.drawable.ic_binoculars)
                2 -> getDrawable(R.drawable.profile)
                else -> null
            }
        }.attach()

        for (i in 0 until binding.tabLayout.tabCount) {
            val tab = binding.tabLayout.getTabAt(i)
            if (i == 0) {
                tab?.icon?.setColorFilter(
                    ContextCompat.getColor(this, R.color.tasman_500),
                    PorterDuff.Mode.SRC_IN
                )
            } else {
                tab?.icon?.setColorFilter(
                    ContextCompat.getColor(this, R.color.bluff_oyster_800),
                    PorterDuff.Mode.SRC_IN
                )
            }
        }
        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                tab?.icon?.setColorFilter(
                    ContextCompat.getColor(this@MainActivity, R.color.tasman_500),
                    PorterDuff.Mode.SRC_IN
                )
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {
                tab?.icon?.setColorFilter(
                    ContextCompat.getColor(this@MainActivity, R.color.bluff_oyster_800),
                    PorterDuff.Mode.SRC_IN
                )
            }

            override fun onTabReselected(tab: TabLayout.Tab?) {
                TODO("Not yet implemented")
            }

        })

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                val title = when (position) {
                    0 -> "Latest listings"
                    1 -> "Watchlist"
                    2 -> "My Trade Me"
                    else -> "Trade Me"
                }
                supportActionBar?.title = title
            }
        })
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
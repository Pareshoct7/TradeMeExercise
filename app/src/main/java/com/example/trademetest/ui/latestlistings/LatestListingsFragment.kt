package com.example.trademetest.ui.latestlistings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.trademetest.data.api.TradeMeApiFactory
import com.example.trademetest.data.repository.ListingRepository
import com.example.trademetest.data.repository.ListingRepositoryImpl
import com.example.trademetest.databinding.FragmentLatestListingsBinding
import com.example.trademetest.domain.usecase.GetLatestListingsUseCase

class LatestListingsFragment : Fragment() {

    private var _binding: FragmentLatestListingsBinding? = null
    private val binding get() = _binding!!

    private val repository: ListingRepository by lazy {
        val api = TradeMeApiFactory.create()

        ListingRepositoryImpl(api)
    }
    private val useCase by lazy {
        GetLatestListingsUseCase(repository)
    }

    private val viewModel: LatestListingsViewModel by viewModels {
        LatestListingsVMFactory(useCase)
    }


    private lateinit var adapter: ListingAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLatestListingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
        viewModel.fetchLatestListings()
    }

    private fun setupRecyclerView() {
        adapter = ListingAdapter { listing ->
            showToast("Tapped on: ${listing.title}")
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(context)
        binding.recyclerView.adapter = adapter

        val dividerItemDecoration = DividerItemDecoration(
            binding.recyclerView.context,
            (binding.recyclerView.layoutManager as LinearLayoutManager).orientation
        )
        binding.recyclerView.addItemDecoration(dividerItemDecoration)
    }

    private fun observeViewModel() {
        viewModel.listings.observe(viewLifecycleOwner, Observer { listings ->
            adapter.submitList(listings)
        })

        viewModel.loading.observe(viewLifecycleOwner, Observer { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        })

        viewModel.error.observe(viewLifecycleOwner, Observer { errorMessage ->
            if (errorMessage != null) {
                showToast(errorMessage)
            }
        })
    }

    private fun showToast(message: String) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
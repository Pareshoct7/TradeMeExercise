package com.example.trademetest.ui.latestlistings

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.trademetest.domain.usecase.GetLatestListingsUseCase
import com.example.trademetest.domain.model.Listing
import kotlinx.coroutines.launch

class LatestListingsViewModel(private val getLatestListingsUseCase: GetLatestListingsUseCase) :
    ViewModel() {

    private val _listings = MutableLiveData<List<Listing>>()
    val listings: LiveData<List<Listing>> = _listings

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun fetchLatestListings() {
        _loading.value = true
        _error.value = null
        viewModelScope.launch {
            try {
                val result = getLatestListingsUseCase.execute()
                _listings.value = result
            } catch (e: Exception) {
                _error.value = "Failed to fetch listings: ${e.message}"
                _listings.value = emptyList()
            } finally {
                _loading.value = false
            }
        }
    }
}


class LatestListingsVMFactory(private val useCase: GetLatestListingsUseCase) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LatestListingsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LatestListingsViewModel(useCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
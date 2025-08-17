package com.example.trademetest.latestlistings

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.Observer
import com.example.trademetest.data.repository.ListingRepository
import com.example.trademetest.domain.model.Listing
import com.example.trademetest.domain.usecase.GetLatestListingsUseCase
import com.example.trademetest.ui.latestlistings.LatestListingsViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestCoroutineDispatcher
import kotlinx.coroutines.test.runBlockingTest
import kotlinx.coroutines.test.setMain
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
import org.mockito.junit.MockitoJUnitRunner
import java.io.IOException

@ExperimentalCoroutinesApi
@RunWith(MockitoJUnitRunner::class)
class LatestListingsViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = TestCoroutineDispatcher()

    @Mock
    private lateinit var mockRepository: ListingRepository

    @Mock
    private lateinit var mockListingsObserver: Observer<List<Listing>>

    @Mock
    private lateinit var mockLoadingObserver: Observer<Boolean>

    @Mock
    private lateinit var mockErrorObserver: Observer<String?>

    private lateinit var viewModel: LatestListingsViewModel
    private lateinit var getLatestListingsUseCase: GetLatestListingsUseCase

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        getLatestListingsUseCase = GetLatestListingsUseCase(mockRepository)
        viewModel = LatestListingsViewModel(getLatestListingsUseCase)

        viewModel.listings.observeForever(mockListingsObserver)
        viewModel.loading.observeForever(mockLoadingObserver)
        viewModel.error.observeForever(mockErrorObserver)
    }

    @Test
    fun `fetchLatestListings success sets listings and loading state`() = testDispatcher.runBlockingTest {
        // Given
        val mockListings = listOf(
            Listing(1, "Test Item 1", "$100", null, false, "Auckland", "url1"),
            Listing(2, "Test Item 2", "$200", 250.0, true, "Wellington", "url2")
        )
        `when`(mockRepository.getLatestListings()).thenReturn(mockListings)

        // When
        viewModel.fetchLatestListings()

        // Then
        verify(mockLoadingObserver).onChanged(true)
        verify(mockListingsObserver).onChanged(mockListings)
        verify(mockLoadingObserver).onChanged(false)
        verify(mockErrorObserver).onChanged(null)
    }

    @Test
    fun `fetchLatestListings failure sets error and loading state`() = testDispatcher.runBlockingTest {
        // Given
        val errorMessage = "Network Error"
        `when`(mockRepository.getLatestListings()).thenThrow(IOException(errorMessage))

        // When
        viewModel.fetchLatestListings()

        // Then
        verify(mockLoadingObserver).onChanged(true)
        verify(mockListingsObserver).onChanged(emptyList())
        verify(mockErrorObserver).onChanged("Failed to fetch listings: $errorMessage")
        verify(mockLoadingObserver).onChanged(false)
    }
}

package com.example.odishatourism.ui.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.odishatourism.data.model.FeaturedDestination
import com.example.odishatourism.data.repository.DestinationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class FeaturedDestinationUiState(
    val isLoading: Boolean = true,
    val destinations: List<FeaturedDestination> = emptyList(),
    val error: String? = null
)

class FeaturedDestinationViewModel(
    private val repository: DestinationRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(FeaturedDestinationUiState())

    val uiState: StateFlow<FeaturedDestinationUiState> =
        _uiState.asStateFlow()

    init {
        loadFeaturedDestination()
    }

    fun loadFeaturedDestination() {
        viewModelScope.launch {

            _uiState.value = FeaturedDestinationUiState(
                isLoading = true
            )

            try {
                Log.d("FeaturedDestination", "Fetching featured destination...")

                val result = repository.getFeaturedDestination()

                Log.d("FeaturedDestination", "API response: $result")

                _uiState.value = FeaturedDestinationUiState(
                    isLoading = false,
                    destinations = result
                )

            } catch (exception: Exception) {

                Log.e(
                    "FeaturedDestination",
                    "Failed to fetch destination",
                    exception
                )

                _uiState.value = FeaturedDestinationUiState(
                    isLoading = false,
                    error = exception.message ?: "Something went wrong"
                )
            }
        }
    }
}

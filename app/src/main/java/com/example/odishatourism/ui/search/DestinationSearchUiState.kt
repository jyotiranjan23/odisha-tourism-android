
package com.example.odishatourism.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.odishatourism.data.model.FeaturedDestination
import com.example.odishatourism.data.repository.DestinationRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DestinationSearchUiState(
    val query: String = "",
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val destinations: List<FeaturedDestination> = emptyList(),
    val error: String? = null,
    val paginationError: String? = null,
    val currentPage: Int = 0,
    val totalPages: Int = 0,
    val hasSearched: Boolean = false
) {
    val hasMorePages: Boolean
        get() = currentPage + 1 < totalPages
}

class DestinationSearchViewModel(
    private val repository: DestinationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DestinationSearchUiState())

    val uiState: StateFlow<DestinationSearchUiState> =
        _uiState.asStateFlow()

    private var searchJob: Job? = null
    private var paginationJob: Job? = null

    /**
     * Called whenever the user types in the search field.
     */
    fun onQueryChanged(query: String) {

        searchJob?.cancel()
        paginationJob?.cancel()

        _uiState.value = DestinationSearchUiState(
            query = query
        )

        if (query.isBlank()) return

        searchJob = viewModelScope.launch {

            delay(400)

            loadFirstPage(query.trim())
        }
    }

    /**
     * Loads the first page of search results.
     */
    private suspend fun loadFirstPage(query: String) {

        if (_uiState.value.query.trim() != query) return

        _uiState.value = _uiState.value.copy(
            isLoading = true,
            isLoadingMore = false,
            error = null,
            paginationError = null,
            hasSearched = true,
            destinations = emptyList(),
            currentPage = 0,
            totalPages = 0
        )

        try {

            val response = repository.searchDestinations(
                query = query,
                page = 0
            )

            // Ignore stale responses.
            if (_uiState.value.query.trim() != query) return

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                destinations = response.content,
                currentPage = response.number,
                totalPages = response.totalPages,
                error = null
            )

        } catch (exception: CancellationException) {

            throw exception

        } catch (exception: Exception) {

            if (_uiState.value.query.trim() != query) return

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                error = exception.message ?: "Search failed"
            )
        }
    }

    /**
     * Loads the next page when the user scrolls near the bottom.
     */
    fun loadNextPage() {

        val state = _uiState.value

        if (state.isLoading ||
            state.isLoadingMore ||
            !state.hasMorePages ||
            state.query.isBlank()
        ) {
            return
        }

        if (paginationJob?.isActive == true) return

        val query = state.query.trim()
        val nextPage = state.currentPage + 1

        paginationJob = viewModelScope.launch {

            // Set loading state immediately to prevent duplicate calls.
            _uiState.value = _uiState.value.copy(
                isLoadingMore = true,
                paginationError = null
            )

            try {

                val response = repository.searchDestinations(
                    query = query,
                    page = nextPage
                )

                // Ignore results if the user has changed the query.
                if (_uiState.value.query.trim() != query) return@launch

                val existingIds = _uiState.value.destinations
                    .map { it.id }
                    .toSet()

                val newDestinations = response.content.filter {
                    it.id !in existingIds
                }

                _uiState.value = _uiState.value.copy(
                    isLoadingMore = false,
                    destinations = _uiState.value.destinations + newDestinations,
                    currentPage = response.number,
                    totalPages = response.totalPages,
                    paginationError = null
                )

            } catch (exception: CancellationException) {

                throw exception

            } catch (exception: Exception) {

                if (_uiState.value.query.trim() != query) return@launch

                _uiState.value = _uiState.value.copy(
                    isLoadingMore = false,
                    paginationError = exception.message
                        ?: "Unable to load more destinations"
                )
            }
        }
    }

    /**
     * Retry the first-page search after an error.
     */
    fun retrySearch() {

        val query = _uiState.value.query.trim()

        if (query.isBlank()) return

        searchJob?.cancel()

        searchJob = viewModelScope.launch {
            loadFirstPage(query)
        }
    }

    /**
     * Retry loading the next page.
     */
    fun retryNextPage() {
        loadNextPage()
    }

    override fun onCleared() {
        searchJob?.cancel()
        paginationJob?.cancel()
        super.onCleared()
    }
}

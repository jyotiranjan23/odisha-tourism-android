package com.example.odishatourism.ui.search


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.odishatourism.data.repository.DestinationRepository

class DestinationSearchViewModelFactory(
    private val repository: DestinationRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(DestinationSearchViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DestinationSearchViewModel(repository) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}

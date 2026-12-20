package com.example.odishatourism.ui.home


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.odishatourism.data.repository.DestinationRepository

class FeaturedDestinationViewModelFactory(
    private val repository: DestinationRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(
                FeaturedDestinationViewModel::class.java
            )
        ) {
            return FeaturedDestinationViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
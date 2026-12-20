
package com.example.odishatourism

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.odishatourism.data.remote.RetrofitClient
import com.example.odishatourism.data.repository.DestinationRepository
import com.example.odishatourism.ui.home.FeaturedDestinationViewModel
import com.example.odishatourism.ui.home.FeaturedDestinationViewModelFactory
import com.example.odishatourism.ui.home.HomeScreen
import com.example.odishatourism.ui.search.DestinationSearchViewModel
import com.example.odishatourism.ui.search.DestinationSearchViewModelFactory
import com.example.odishatourism.ui.splash.SplashScreen
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var showSplash by remember {
                mutableStateOf(true)
            }

            var selectedDestinationSlug by remember {
                mutableStateOf<String?>(null)
            }

            if (showSplash) {

                SplashScreen(
                    onFinished = {
                        showSplash = false
                    }
                )

            } else {

                val repository = remember {
                    DestinationRepository(RetrofitClient.destinationApi)
                }

                val featuredFactory = remember {
                    FeaturedDestinationViewModelFactory(repository)
                }

                val searchFactory = remember {
                    DestinationSearchViewModelFactory(repository)
                }

                val featuredViewModel: FeaturedDestinationViewModel =
                    viewModel(factory = featuredFactory)

                val searchViewModel: DestinationSearchViewModel =
                    viewModel(factory = searchFactory)

                val featuredUiState by
                featuredViewModel.uiState.collectAsStateWithLifecycle()

                if (selectedDestinationSlug == null) {

                    HomeScreen(
                        featuredUiState = featuredUiState,
                        searchViewModel = searchViewModel,

                        onRetryFeaturedDestination = {
                            featuredViewModel.loadFeaturedDestination()
                        },

                        onDestinationClick = { slug ->
                            selectedDestinationSlug = slug
                        }
                    )

                } else {

                    // Temporary destination selection screen.
                    androidx.compose.foundation.layout.Column(
                        modifier = androidx.compose.ui.Modifier
                            .fillMaxSize()
                            .padding(24.dp)
                    ) {

                        androidx.compose.material3.TextButton(
                            onClick = {
                                selectedDestinationSlug = null
                            }
                        ) {
                            androidx.compose.material3.Text("← Back")
                        }

                        androidx.compose.material3.Text(
                            text = "Destination selected!",
                            style = androidx.compose.material3.MaterialTheme
                                .typography.headlineMedium
                        )

                        androidx.compose.material3.Text(
                            text = "Slug: $selectedDestinationSlug",
                            style = androidx.compose.material3.MaterialTheme
                                .typography.bodyLarge
                        )
                    }
                }
            }
        }
    }
}

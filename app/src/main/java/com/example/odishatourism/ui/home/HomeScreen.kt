
package com.example.odishatourism.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.odishatourism.data.model.FeaturedDestination
import com.example.odishatourism.ui.search.DestinationSearchScreen
import com.example.odishatourism.ui.search.DestinationSearchViewModel

private val Navy = Color(0xFF073B4C)
private val Teal = Color(0xFF087E8B)
private val Gold = Color(0xFFF4B942)
private val PageBg = Color(0xFFF7F8FA)
private val TextDark = Color(0xFF172B3A)
private val TextMuted = Color(0xFF718096)

private data class TourismCategory(
    val title: String,
    val emoji: String,
    val color: Color
)

private data class Destination(
    val name: String,
    val district: String,
    val emoji: String,
    val color: Color
)

@Composable
fun HomeScreen(
    featuredUiState: FeaturedDestinationUiState,
    onRetryFeaturedDestination: () -> Unit,
    searchViewModel: DestinationSearchViewModel,
    onSearchClick: () -> Unit = {},
    onDestinationClick: (String) -> Unit = {},
    onCategoryClick: (String) -> Unit = {},
    onTabSelected: (String) -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf("Home") }

    val categories = listOf(
        TourismCategory("Heritage", "🏛️", Color(0xFFFFE8D6)),
        TourismCategory("Beaches", "🏖️", Color(0xFFDDF3F7)),
        TourismCategory("Nature", "🌿", Color(0xFFE3F2DF)),
        TourismCategory("Wildlife", "🐘", Color(0xFFFCECC9)),
        TourismCategory("Spiritual", "🛕", Color(0xFFF2E5F5))
    )

    val destinations = listOf(
        Destination("Konark Sun Temple", "Puri district", "☀️", Color(0xFFB76E35)),
        Destination("Chilika Lake", "Puri district", "🛶", Color(0xFF3B9C9C)),
        Destination("Daringbadi", "Kandhamal district", "🌲", Color(0xFF4D8061)),
        Destination("Golden Beach", "Puri district", "🌊", Color(0xFF397C9D))
    )

    Scaffold(
        containerColor = PageBg,
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                listOf(
                    "Home" to "⌂",
                    "Explore" to "⌕",
                    "Trips" to "✈",
                    "Profile" to "◉"
                ).forEach { (label, symbol) ->
                    NavigationBarItem(
                        selected = selectedTab == label,
                        onClick = {
                            selectedTab = label
                            onTabSelected(label)
                        },
                        icon = {
                            Text(text = symbol, fontSize = 22.sp)
                        },
                        label = {
                            Text(text = label, fontSize = 11.sp)
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Teal,
                            selectedTextColor = Teal,
                            indicatorColor = Color(0xFFE1F2F1)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->

        when (selectedTab) {

            "Explore" -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    DestinationSearchScreen(
                        viewModel = searchViewModel,
                        onDestinationClick = { destination ->
                            onDestinationClick(destination.slug)
                        }
                    )
                }
            }

            "Home" -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .verticalScroll(rememberScrollState())
                ) {

                    // HEADER
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(CircleShape)
                                    .background(Navy),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("☀", color = Gold, fontSize = 25.sp)
                            }

                            Spacer(Modifier.width(10.dp))

                            Column {
                                Text(
                                    "ODISHA",
                                    color = Navy,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 2.sp
                                )
                                Text(
                                    "TOURISM",
                                    color = Teal,
                                    fontSize = 10.sp,
                                    letterSpacing = 3.sp
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("♙", color = Navy, fontSize = 24.sp)
                        }
                    }

                    // WELCOME SECTION
                    Column(
                        modifier = Modifier.padding(
                            start = 20.dp,
                            end = 20.dp,
                            top = 8.dp,
                            bottom = 18.dp
                        )
                    ) {
                        Text(
                            "Namaskar! 🙏",
                            color = Teal,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(Modifier.height(6.dp))

                        Text(
                            "Discover the beauty\nof Odisha",
                            color = TextDark,
                            fontSize = 29.sp,
                            lineHeight = 36.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            "Ancient heritage, pristine beaches and unforgettable experiences.",
                            color = TextMuted,
                            fontSize = 13.sp,
                            lineHeight = 20.sp
                        )
                    }

                    // SEARCH BAR
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White)
                            .clickable {
                                selectedTab = "Explore"
                                onSearchClick()
                            }
                            .padding(horizontal = 16.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("⌕", color = Teal, fontSize = 25.sp)
                        Spacer(Modifier.width(10.dp))
                        Text(
                            "Search places, temples, beaches...",
                            color = TextMuted,
                            fontSize = 13.sp
                        )
                    }

                    Spacer(Modifier.height(25.dp))

                    // FEATURED DESTINATIONS
                    SectionHeading("Featured destinations", "Discover more")

                    when {
                        featuredUiState.isLoading -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(220.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(color = Teal)
                            }
                        }

                        featuredUiState.destinations.isNotEmpty() -> {
                            LazyRow(
                                contentPadding = PaddingValues(horizontal = 20.dp),
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                items(
                                    items = featuredUiState.destinations,
                                    key = { it.id }
                                ) { destination ->
                                    FeaturedDestinationCard(
                                        destination = destination,
                                        onClick = {
                                            onDestinationClick(destination.slug)
                                        }
                                    )
                                }
                            }
                        }

                        featuredUiState.error != null -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp)
                                    .height(160.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    "Unable to load featured destinations",
                                    color = TextMuted
                                )
                                Spacer(Modifier.height(10.dp))
                                Button(onClick = onRetryFeaturedDestination) {
                                    Text("Retry")
                                }
                            }
                        }

                        else -> {
                            Text(
                                "No featured destinations available",
                                color = TextMuted,
                                modifier = Modifier.padding(horizontal = 20.dp)
                            )
                        }
                    }

                    Spacer(Modifier.height(26.dp))

                    // CATEGORIES
                    SectionHeading("Explore by category", "View all")

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(categories) { category ->
                            Column(
                                modifier = Modifier
                                    .width(76.dp)
                                    .clickable {
                                        onCategoryClick(category.title)
                                    },
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(62.dp)
                                        .clip(RoundedCornerShape(19.dp))
                                        .background(category.color),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(category.emoji, fontSize = 27.sp)
                                }

                                Spacer(Modifier.height(8.dp))

                                Text(
                                    category.title,
                                    color = TextDark,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(26.dp))

                    // POPULAR DESTINATIONS
                    SectionHeading("Popular destinations", "See all")

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        items(destinations) { destination ->
                            DestinationCard(
                                destination = destination,
                                onClick = {
                                    onDestinationClick(destination.name)
                                }
                            )
                        }
                    }

                    Spacer(Modifier.height(26.dp))

                    // CULTURE AND FESTIVALS
                    SectionHeading("Culture & festivals", "View events")

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color(0xFFFFF0D9))
                            .padding(18.dp)
                    ) {
                        Column {
                            Text(
                                "EXPERIENCE ODISHA",
                                color = Color(0xFF9C5B19),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.5.sp
                            )

                            Spacer(Modifier.height(6.dp))

                            Text(
                                "Feel the rhythm of our festivals",
                                color = TextDark,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(Modifier.height(5.dp))

                            Text(
                                "Discover local traditions, art, music and celebrations.",
                                color = TextMuted,
                                fontSize = 12.sp
                            )
                        }
                    }

                    Spacer(Modifier.height(28.dp))
                }
            }

            else -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$selectedTab screen coming soon",
                        color = TextMuted,
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun FeaturedDestinationCard(
    destination: FeaturedDestination,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(300.dp)
            .height(220.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp)
    ) {
        Box {
            AsyncImage(
                model = destination.imageUrl,
                contentDescription = destination.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.75f)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            ) {
                Text(
                    destination.district,
                    color = Color.White,
                    fontSize = 12.sp
                )
                Text(
                    destination.name,
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    destination.shortDescription,
                    color = Color.White,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
private fun SectionHeading(
    title: String,
    action: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(bottom = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            title,
            color = TextDark,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            action,
            color = Teal,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun DestinationCard(
    destination: Destination,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(180.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(112.dp)
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            destination.color,
                            destination.color.copy(alpha = 0.65f)
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(destination.emoji, fontSize = 48.sp)
        }

        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                destination.name,
                color = TextDark,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(4.dp))
            Text(
                "⌖ ${destination.district}",
                color = TextMuted,
                fontSize = 10.sp
            )
        }
    }
}

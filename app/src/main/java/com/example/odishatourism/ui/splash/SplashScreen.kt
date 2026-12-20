package com.example.odishatourism.ui.splash
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

private val OceanBlue = Color(0xFF073B4C)
private val DeepBlue = Color(0xFF052B3A)
private val HeritageGold = Color(0xFFFFC857)
private val SoftWhite = Color(0xFFF8F7F2)

@Composable
fun SplashScreen(
    onFinished: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(1800)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(OceanBlue, DeepBlue)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Decorative circles
        Box(
            modifier = Modifier
                .size(270.dp)
                .border(1.dp, HeritageGold.copy(alpha = 0.18f), CircleShape)
                .align(Alignment.Center)
        )

        Box(
            modifier = Modifier
                .size(220.dp)
                .border(1.dp, HeritageGold.copy(alpha = 0.12f), CircleShape)
                .align(Alignment.Center)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Temporary emblem; replace with the approved logo asset.
            Box(
                modifier = Modifier
                    .size(112.dp)
                    .border(2.dp, HeritageGold, CircleShape)
                    .background(
                        HeritageGold.copy(alpha = 0.10f),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "☀",
                    fontSize = 58.sp,
                    color = HeritageGold
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "ODISHA",
                color = SoftWhite,
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 6.sp
            )

            Text(
                text = "TOURISM",
                color = HeritageGold,
                fontSize = 19.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 8.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Explore. Experience. Discover.",
                color = SoftWhite.copy(alpha = 0.85f),
                fontSize = 14.sp,
                letterSpacing = 1.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(50.dp))

            CircularProgressIndicator(
                modifier = Modifier.size(25.dp),
                color = HeritageGold,
                strokeWidth = 2.dp
            )
        }

        Text(
            text = "THE SOUL OF INCREDIBLE INDIA",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 35.dp)
                .alpha(0.75f),
            color = SoftWhite,
            fontSize = 10.sp,
            letterSpacing = 2.sp
        )
    }
}

package org.nowni.intercom_alpha

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun BasecampWebApp() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // App Icon/Logo
                Surface(
                    modifier = Modifier.size(120.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHighest
                ) {
                    Box(
                        modifier = Modifier.size(120.dp).padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "📡",
                            fontSize = 48.sp
                        )
                    }
                }

                androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

                // App Name
                Text(
                    text = "Intercom-Alpha",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center
                )

                androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(8.dp))

                // Tagline
                Text(
                    text = "Off-Grid BLE Mesh Voice for Riders",
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(40.dp))

                // Feature highlights
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    FeatureRow(
                        icon = "📡",
                        title = "Zero-Setup Mesh Voice",
                        description = "Join in 2 seconds via QR code — no internet, no accounts"
                    )
                    FeatureRow(
                        icon = "📍",
                        title = "Multi-Hop Relay (TTL=3)",
                        description = "Voice reaches beyond line-of-sight through rider relay"
                    )
                    FeatureRow(
                        icon = "🗻",
                        title = "Tactical Cockpit HUD",
                        description = "Glove-friendly 64dp targets, live VU meter, elevation profile"
                    )
                    FeatureRow(
                        icon = "🚨",
                        title = "Crash Detection & SOS",
                        description = "Autonomous IMU impact detection with 15s abortable countdown"
                    )
                }

                androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(48.dp))

                // Platform badges
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PlatformBadge(text = "Android", color = Color(0xFF3DDC84))
                    PlatformBadge(text = "iOS", color = Color(0xFF007AFF))
                }

                androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(32.dp))

                // Footer
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Built with Kotlin Multiplatform + Compose + SwiftUI",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                    Text(
                        text = "v3.0.0-beta1 • Off-Grid • No Cloud Required",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
            }
        }
    }
}

@Composable
private fun FeatureRow(
    icon: String,
    title: String,
    description: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = icon,
            fontSize = 28.sp,
            modifier = Modifier.size(28.dp)
        )
        Column(
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = description,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2
            )
        }
    }
}

@Composable
private fun PlatformBadge(text: String, color: Color) {
    Surface(
        modifier = Modifier
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .height(32.dp),
        shape = RoundedCornerShape(16.dp),
        color = color
    ) {
        Text(
            text = text,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .height(32.dp)
        )
    }
}
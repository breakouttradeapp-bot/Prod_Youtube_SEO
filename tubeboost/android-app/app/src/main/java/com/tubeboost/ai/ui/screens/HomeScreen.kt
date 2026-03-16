package com.tubeboost.ai.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tubeboost.ai.ui.components.FeatureCard
import com.tubeboost.ai.ui.components.FeatureCardData
import com.tubeboost.ai.ui.theme.*
import com.tubeboost.ai.utils.Constants

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onFeatureClick: (String) -> Unit,
    onHistoryClick: () -> Unit,
    onPrivacyClick: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }

    val features = remember {
        listOf(
            FeatureCardData(
                type = Constants.TYPE_VIRAL,
                emoji = "🔥",
                title = "Viral Video Ideas",
                subtitle = "Generate click-worthy video ideas",
                gradientStart = ViralStart,
                gradientEnd = ViralEnd
            ),
            FeatureCardData(
                type = Constants.TYPE_TAGS,
                emoji = "🏷️",
                title = "YouTube Tags",
                subtitle = "SEO-optimized tags for max reach",
                gradientStart = TagsStart,
                gradientEnd = TagsEnd
            ),
            FeatureCardData(
                type = Constants.TYPE_HASHTAGS,
                emoji = "#️⃣",
                title = "Hashtag Generator",
                subtitle = "Trending hashtags to boost discovery",
                gradientStart = HashtagsStart,
                gradientEnd = HashtagsEnd
            ),
            FeatureCardData(
                type = Constants.TYPE_DESCRIPTION,
                emoji = "📝",
                title = "Description Writer",
                subtitle = "Engaging SEO descriptions that convert",
                gradientStart = DescriptionStart,
                gradientEnd = DescriptionEnd
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "🚀", fontSize = 22.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "TubeBoost AI",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onHistoryClick) {
                        Icon(Icons.Default.History, contentDescription = "History")
                    }
                    IconButton(onClick = { showMenu = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "More")
                    }
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Privacy Policy") },
                            onClick = {
                                showMenu = false
                                onPrivacyClick()
                            }
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Hero banner
            HeroBanner()

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Choose a Tool",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Feature cards
            features.forEachIndexed { index, feature ->
                AnimatedFeatureCard(
                    data = feature,
                    index = index,
                    onClick = { onFeatureClick(feature.type) }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Footer
            Text(
                text = "Powered by Cerebras AI ⚡",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun HeroBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF1A0A2E),
                        Color(0xFF2D1B69)
                    )
                )
            )
            .padding(20.dp)
    ) {
        Column {
            Text(
                text = "Grow Your YouTube Channel 📈",
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "AI-powered SEO tools to boost your views, subscribers, and rankings.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
private fun AnimatedFeatureCard(
    data: FeatureCardData,
    index: Int,
    onClick: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(
            durationMillis = 400,
            delayMillis = index * 100,
            easing = EaseOut
        ),
        label = "card_anim_$index"
    )
    val offsetY by animateFloatAsState(
        targetValue = if (visible) 0f else 40f,
        animationSpec = tween(
            durationMillis = 400,
            delayMillis = index * 100,
            easing = EaseOut
        ),
        label = "card_offset_$index"
    )

    LaunchedEffect(Unit) { visible = true }

    FeatureCard(
        data = data,
        onClick = onClick,
        modifier = Modifier
            .alpha(alpha)
            .offset(y = offsetY.dp)
    )
}

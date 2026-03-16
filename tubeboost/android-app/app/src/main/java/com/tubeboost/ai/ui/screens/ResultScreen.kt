package com.tubeboost.ai.ui.screens

import android.app.Activity
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tubeboost.ai.ads.AdManager
import com.tubeboost.ai.ui.components.CopyButton
import com.tubeboost.ai.ui.components.ErrorView
import com.tubeboost.ai.ui.components.LoadingView
import com.tubeboost.ai.ui.theme.*
import com.tubeboost.ai.utils.Constants
import com.tubeboost.ai.viewmodel.ResultViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    type: String,
    topic: String,
    onBack: () -> Unit,
    onHistoryClick: () -> Unit,
    viewModel: ResultViewModel = viewModel()
) {

    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(topic, type) {
        viewModel.generate(topic, type)
    }

    val (emoji, title, gradient) = remember(type) {
        when (type) {
            Constants.TYPE_VIRAL -> Triple("🔥", "Viral Ideas", listOf(ViralStart, ViralEnd))
            Constants.TYPE_TAGS -> Triple("🏷️", "YouTube Tags", listOf(TagsStart, TagsEnd))
            Constants.TYPE_HASHTAGS -> Triple("#️⃣", "Hashtags", listOf(HashtagsStart, HashtagsEnd))
            else -> Triple("📝", "Description", listOf(DescriptionStart, DescriptionEnd))
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = emoji, fontSize = 20.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = title,
                            fontWeight = FontWeight.SemiBold,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onHistoryClick) {
                        Icon(Icons.Default.History, contentDescription = "History")
                    }
                }
            )
        },

        bottomBar = {
            if (!uiState.isLoading) {
                AndroidView(
                    factory = { AdManager.createBannerAd(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                )
            }
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(padding)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .background(
                        brush = Brush.linearGradient(gradient),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {

                Row(verticalAlignment = Alignment.CenterVertically) {

                    Icon(
                        Icons.Default.Search,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "Topic: $topic",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            when {

                uiState.isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        LoadingView(
                            message = "Generating your $title...",
                            modifier = Modifier.padding(24.dp)
                        )
                    }
                }

                uiState.errorMessage != null -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        ErrorView(
                            message = uiState.errorMessage!!,
                            isNetworkError = uiState.isNetworkError,
                            onRetry = { viewModel.retry() }
                        )
                    }
                }

                uiState.result != null -> {

                    ResultContent(
                        result = if (uiState.isFullResultUnlocked) uiState.result!!
                        else uiState.previewResult ?: uiState.result!!,
                        isLocked = !uiState.isFullResultUnlocked,
                        isSaved = uiState.isSaved,
                        topic = topic,

                        onUnlock = {
                            val activity = context as? Activity

                            if (activity != null && AdManager.isRewardedAdReady()) {
                                AdManager.showRewardedAd(
                                    activity = activity,
                                    onRewarded = { viewModel.unlockFullResult() },
                                    onFailed = { viewModel.unlockFullResult() }
                                )
                            } else {
                                viewModel.unlockFullResult()
                            }
                        },

                        onSave = { viewModel.saveToHistory() },

                        onShare = { sharedText ->

                            val sendIntent = Intent(Intent.ACTION_SEND)
                            sendIntent.putExtra(
                                Intent.EXTRA_TEXT,
                                "Generated by TubeBoost AI:\n\n$sharedText"
                            )
                            sendIntent.type = "text/plain"

                            context.startActivity(
                                Intent.createChooser(sendIntent, "Share via")
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun ResultContent(
    result: String,
    isLocked: Boolean,
    isSaved: Boolean,
    topic: String,
    onUnlock: () -> Unit,
    onSave: () -> Unit,
    onShare: (String) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {

            Column(modifier = Modifier.padding(16.dp)) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = "Generated Result",
                        style = MaterialTheme.typography.titleSmall
                    )

                    if (isLocked) {
                        Icon(Icons.Default.Lock, contentDescription = "Locked")
                    } else {
                        Icon(
                            Icons.Default.LockOpen,
                            contentDescription = "Unlocked",
                            tint = Color(0xFF10B981)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                SelectionContainer {
                    Text(
                        text = result,
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
                    )
                }
            }
        }

        if (isLocked) {

            Button(
                onClick = onUnlock,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {

                Icon(Icons.Default.PlayCircle, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Watch Ad to Unlock Full Result",
                    fontWeight = FontWeight.Bold
                )
            }
        }

        if (!isLocked) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                CopyButton(
                    text = result,
                    modifier = Modifier.weight(1f),
                    label = "Copy"
                )

                OutlinedButton(
                    onClick = { onShare(result) },
                    modifier = Modifier.weight(1f)
                ) {

                    Icon(Icons.Default.Share, contentDescription = null)

                    Spacer(modifier = Modifier.width(6.dp))

                    Text("Share")
                }
            }

            OutlinedButton(
                onClick = onSave,
                modifier = Modifier.fillMaxWidth(),
                enabled = !isSaved
            ) {

                Icon(
                    imageVector = if (isSaved) Icons.Default.CheckCircle
                    else Icons.Default.BookmarkAdd,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(if (isSaved) "Saved to History ✓" else "Save to History")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

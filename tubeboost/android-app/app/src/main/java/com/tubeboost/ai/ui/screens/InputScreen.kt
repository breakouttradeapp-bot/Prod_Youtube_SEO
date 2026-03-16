package com.tubeboost.ai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tubeboost.ai.ui.theme.*
import com.tubeboost.ai.utils.Constants

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputScreen(
    type: String,
    onGenerate: (String) -> Unit,
    onBack: () -> Unit
) {
    var topic by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    val isValid = topic.trim().length >= 2

    val (emoji, title, hint, gradient) = remember(type) {
        when (type) {
            Constants.TYPE_VIRAL -> ScreenMeta("🔥", "Viral Video Ideas", "e.g. cricket world cup, cooking tips", listOf(ViralStart, ViralEnd))
            Constants.TYPE_TAGS -> ScreenMeta("🏷️", "YouTube Tags", "e.g. travel vlog india, tech review", listOf(TagsStart, TagsEnd))
            Constants.TYPE_HASHTAGS -> ScreenMeta("#️⃣", "Hashtag Generator", "e.g. fitness motivation, street food", listOf(HashtagsStart, HashtagsEnd))
            else -> ScreenMeta("📝", "Description Writer", "e.g. morning routine, smartphone tips", listOf(DescriptionStart, DescriptionEnd))
        }
    }

    val suggestions = remember(type) {
        when (type) {
            Constants.TYPE_VIRAL -> listOf("cricket world cup", "tech unboxing", "cooking recipes")
            Constants.TYPE_TAGS -> listOf("mobile photography", "stock market india", "yoga for beginners")
            Constants.TYPE_HASHTAGS -> listOf("travel india", "fitness tips", "coding tutorials")
            else -> listOf("morning routine 2024", "budget travel tips", "learn Python")
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = emoji, fontSize = 20.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = title, fontWeight = FontWeight.SemiBold)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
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
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Header card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.linearGradient(gradient),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(20.dp)
            ) {
                Column {
                    Text(
                        text = "What's your video about?",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Enter your topic and AI will generate optimized content instantly.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }
            }

            // Input field
            OutlinedTextField(
                value = topic,
                onValueChange = { if (it.length <= 200) topic = it },
                label = { Text("Enter your topic") },
                placeholder = { Text(hint, color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        focusManager.clearFocus()
                        if (isValid) onGenerate(topic.trim())
                    }
                ),
                singleLine = false,
                maxLines = 3,
                supportingText = {
                    Text("${topic.length}/200 characters")
                }
            )

            // Quick suggestions
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Quick suggestions:",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    suggestions.forEach { suggestion ->
                        SuggestionChip(
                            onClick = { topic = suggestion },
                            label = { Text(suggestion, style = MaterialTheme.typography.labelSmall) }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Generate button
            Button(
                onClick = {
                    focusManager.clearFocus()
                    onGenerate(topic.trim())
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = isValid,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = gradient.first()
                )
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Generate with AI",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

private data class ScreenMeta(
    val emoji: String,
    val title: String,
    val hint: String,
    val gradient: List<Color>
)

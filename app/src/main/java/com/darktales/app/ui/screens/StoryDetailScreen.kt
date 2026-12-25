package com.darktales.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.darktales.app.R
import com.darktales.app.data.AppStore
import com.darktales.app.data.Catalog
import com.darktales.app.data.StoryBlock
import com.darktales.app.ui.theme.Estedad
import com.darktales.app.ui.theme.LocalDarkTales
import com.darktales.app.ui.utils.timeAgo

@Composable
fun StoryDetailScreen(storyId: String, onBack: () -> Unit) {
    val p = LocalDarkTales.current
    val context = LocalContext.current
    val story = remember(storyId) { Catalog.byId(storyId) }
    var body by remember(storyId) {
        mutableStateOf(story?.blocks?.takeIf { it.isNotEmpty() })
    }
    LaunchedEffect(storyId) {
        val s = story ?: return@LaunchedEffect
        if (body == null) {
            Catalog.ensureBody(s)
            body = s.blocks
        }
    }
    var isFavorite by remember { mutableStateOf(AppStore.isFavorite(storyId)) }
    var toast by remember { mutableStateOf<String?>(null) }
    val bookmarkSavedMsg = stringResource(R.string.bookmark_saved)

    LaunchedEffect(storyId) {
        if (AppStore.saveHistory()) AppStore.markRead(storyId)
    }
    toast?.let { msg ->
        LaunchedEffect(msg) {
            android.widget.Toast.makeText(context, msg, android.widget.Toast.LENGTH_SHORT).show()
            toast = null
        }
    }

    if (story == null) {
        Column(
            Modifier.fillMaxSize().background(p.bg),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(120.dp))
            Text(stringResource(R.string.default_error_message), color = p.textSecondary)
        }
        return
    }

    val category = Catalog.categories.firstOrNull { it.id == story.cat }
    val font = remember { AppStore.fontSize() }
    val line = remember { AppStore.lineSpacing() }
    val bodySize = when (font) {
        AppStore.FontSize.SMALL -> 14.sp
        AppStore.FontSize.MEDIUM -> 16.sp
        AppStore.FontSize.LARGE -> 18.sp
    }
    val headingSize = when (font) {
        AppStore.FontSize.SMALL -> 16.sp
        AppStore.FontSize.MEDIUM -> 18.sp
        AppStore.FontSize.LARGE -> 20.sp
    }
    val lineH = when (line) {
        AppStore.LineSpacing.TIGHT -> 1.5f
        AppStore.LineSpacing.MEDIUM -> 1.85f
        AppStore.LineSpacing.WIDE -> 2.3f
    }
    val paraGap = when (line) {
        AppStore.LineSpacing.TIGHT -> 10.dp
        AppStore.LineSpacing.MEDIUM -> 16.dp
        AppStore.LineSpacing.WIDE -> 26.dp
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(p.bg)
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Box(Modifier.fillMaxWidth().height(330.dp)) {
                Image(
                    painterResource(story.imageRes), null,
                    Modifier.fillMaxSize(), contentScale = ContentScale.Crop,
                )
                Box(Modifier.fillMaxSize().background(p.detailScrim))
                Column(
                    Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 24.dp, start = 20.dp, end = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        story.title,
                        style = androidx.compose.material3.MaterialTheme.typography.titleLarge.copy(fontSize = 23.sp),
                        textAlign = TextAlign.Center,
                        color = p.textPrimary
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)) {
                        MetaChipSmall(R.drawable.ic_clock,
                            stringResource(R.string.minutes_short, story.readingTimeMinutes))
                        MetaChipSmall(R.drawable.ic_eye, story.views)
                        if (category != null) {
                            MetaChipSmall(R.drawable.ic_occult,
                                Catalog.categoryTitle(story.cat, Catalog.currentLang), p.accentBright)
                        }
                    }
                }
            }

            Column(Modifier.padding(20.dp)) {
                val blocks = body
                if (blocks == null) {
                    Spacer(Modifier.height(90.dp))
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = p.accent, modifier = Modifier.size(34.dp))
                    }
                    Spacer(Modifier.height(90.dp))
                } else if (blocks.isEmpty()) {
                    Spacer(Modifier.height(60.dp))
                    Text(
                        stringResource(R.string.default_error_message),
                        color = p.textSecondary,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                } else {
                    blocks.forEach { block ->
                    when (block) {
                        is StoryBlock.Heading -> {
                            Spacer(Modifier.height(18.dp))
                            Text(
                                block.text,
                                fontFamily = Estedad, fontWeight = FontWeight.Bold,
                                fontSize = headingSize,
                                color = p.textPrimary
                            )
                            Spacer(Modifier.height(10.dp))
                        }
                        is StoryBlock.Para -> {
                            Text(
                                block.text,
                                fontSize = bodySize,
                                lineHeight = (bodySize.value * lineH).sp,
                                color = p.textPrimary
                            )
                            Spacer(Modifier.height(paraGap))
                        }
                    }
                    }
                }
            }
        }

        // top bar
        Row(
            Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painterResource(R.drawable.ic_chevron_right), null,
                Modifier
                    .size(34.dp)
                    .clickable { onBack() },
                tint = Color.White
            )
            Spacer(Modifier.weight(1f))
            Icon(
                painterResource(if (isFavorite) R.drawable.ic_bookmark_filled else R.drawable.ic_bookmark),
                null,
                Modifier.size(30.dp).clickable {
                    AppStore.toggleFavorite(storyId)
                    isFavorite = AppStore.isFavorite(storyId)
                    if (!isFavorite) toast = bookmarkSavedMsg
                },
                tint = Color.White
            )
            Spacer(Modifier.width(14.dp))
            val shareIntent = remember(storyId) {
                android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(android.content.Intent.EXTRA_TEXT,
                        "${story.title}\n\n${story.text.take(400)}…")
                }
            }
            Icon(
                painterResource(R.drawable.ic_share), null,
                Modifier.size(28.dp).clickable {
                    context.startActivity(
                        android.content.Intent.createChooser(shareIntent, story.title)
                    )
                },
                tint = Color.White
            )
        }
    }
}

@Composable
private fun MetaChipSmall(iconRes: Int, label: String, labelColor: Color = LocalDarkTales.current.textPrimary) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(painterResource(iconRes), null, Modifier.size(13.dp), tint = labelColor)
        Spacer(Modifier.width(5.dp))
        Text(label, color = labelColor, fontSize = 11.sp, fontWeight = FontWeight.Medium)
    }
}

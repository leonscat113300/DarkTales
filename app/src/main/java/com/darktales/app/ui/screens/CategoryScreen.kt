package com.darktales.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.darktales.app.R
import com.darktales.app.data.Catalog
import com.darktales.app.ui.components.EmptyState
import com.darktales.app.ui.components.StoryCard
import com.darktales.app.ui.theme.Estedad
import com.darktales.app.ui.theme.LocalDarkTales

@Composable
fun CategoryScreen(catId: String, onOpenStory: (String) -> Unit, onBack: () -> Unit) {
    val p = LocalDarkTales.current
    val stories = remember(catId) { Catalog.byCat(catId) }
    val title = Catalog.categoryTitle(catId, Catalog.currentLang)

    Column(
        Modifier
            .fillMaxSize()
            .background(p.bg)
            .statusBarsPadding()
    ) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painterResource(R.drawable.ic_chevron_right), null,
                Modifier.size(26.dp).clickable { onBack() },
                tint = p.textPrimary
            )
            Spacer(Modifier.width(12.dp))
            Text(
                title,
                fontFamily = Estedad, fontWeight = FontWeight.Bold,
                fontSize = 20.sp, color = p.textPrimary
            )
            Spacer(Modifier.weight(1f))
            Text(
                stringResource(R.string.story_count_format, stories.size),
                fontSize = 12.sp, color = p.textSecondary
            )
        }
        if (stories.isEmpty()) {
            EmptyState(R.drawable.ic_skull,
                stringResource(R.string.no_results), stringResource(R.string.no_results_hint))
        } else {
            LazyColumn(
                Modifier.fillMaxSize(),
                contentPadding = PaddingValues(vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(stories, key = { it.id }) { story ->
                    StoryCard(story) { onOpenStory(story.id) }
                }
                item { Spacer(Modifier.height(14.dp)) }
            }
        }
    }
}

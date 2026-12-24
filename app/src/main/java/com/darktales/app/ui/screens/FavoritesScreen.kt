package com.darktales.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.darktales.app.R
import com.darktales.app.data.AppStore
import com.darktales.app.data.Catalog
import com.darktales.app.ui.components.EmptyState
import com.darktales.app.ui.components.StoryCard
import com.darktales.app.ui.theme.Estedad
import com.darktales.app.ui.theme.LocalDarkTales

@Composable
fun FavoritesScreen(onOpenStory: (String) -> Unit) {
    val p = LocalDarkTales.current
    var version by remember { mutableStateOf(0) }
    val favIds = remember(version) { AppStore.favorites() }
    val stories = remember(version) {
        favIds.mapNotNull { Catalog.byId(it) }
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(p.bg)
            .statusBarsPadding()
    ) {
        Text(
            stringResource(R.string.nav_favorites),
            fontFamily = Estedad, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            fontSize = 20.sp, color = p.textPrimary,
            modifier = Modifier.padding(20.dp)
        )
        if (stories.isEmpty()) {
            EmptyState(R.drawable.ic_bookmark,
                stringResource(R.string.favorites_empty), stringResource(R.string.favorites_empty_hint))
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 0.dp, vertical = 4.dp)
            ) {
                items(stories, key = { it.id }) { story ->
                    StoryCard(story) { onOpenStory(story.id) }
                }
                item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}

package com.darktales.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.darktales.app.R
import com.darktales.app.data.AppStore
import com.darktales.app.data.Catalog
import com.darktales.app.ui.components.EmptyState
import com.darktales.app.ui.components.StoryCard
import com.darktales.app.ui.theme.Estedad
import com.darktales.app.ui.theme.LocalDarkTales
import androidx.compose.ui.platform.LocalContext
import com.darktales.app.ui.utils.timeAgo

@Composable
fun HistoryScreen(onOpenStory: (String) -> Unit) {
    val p = LocalDarkTales.current
    var version by remember { mutableStateOf(0) }
    val records = remember(version) { AppStore.history() }
    val items = remember(version) {
        records.mapNotNull { rec -> Catalog.byId(rec.storyId)?.let { rec to it } }
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(p.bg)
            .statusBarsPadding()
    ) {
        Row(
            Modifier.fillMaxWidth().padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                stringResource(R.string.drawer_history),
                fontFamily = Estedad, fontWeight = FontWeight.Bold,
                fontSize = 20.sp, color = p.textPrimary,
                modifier = Modifier.weight(1f)
            )
            if (items.isNotEmpty()) {
                Icon(
                    painterResource(R.drawable.ic_trash), null,
                    Modifier.padding(6.dp).width(22.dp).height(22.dp),
                    tint = p.textSecondary
                )
                Text(
                    stringResource(R.string.clear_history),
                    fontSize = 12.sp, color = p.textSecondary
                )
            }
        }
        if (items.isEmpty()) {
            EmptyState(R.drawable.ic_clock,
                stringResource(R.string.history_empty), stringResource(R.string.history_empty_hint))
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 0.dp, vertical = 4.dp)
            ) {
                items(items, key = { it.second.id }) { (rec, story) ->
                    Column {
                        StoryCard(story) { onOpenStory(story.id) }
                        Text(
                            timeAgo(LocalContext.current, rec.at),
                            fontSize = 10.sp, color = p.textSecondary,
                            modifier = Modifier.padding(horizontal = 26.dp)
                        )
                    }
                }
                item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}

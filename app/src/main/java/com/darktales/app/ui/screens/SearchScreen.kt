package com.darktales.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import com.darktales.app.data.Catalog
import com.darktales.app.ui.components.EmptyState
import com.darktales.app.ui.components.StoryCard
import com.darktales.app.ui.theme.Estedad
import com.darktales.app.ui.theme.LocalDarkTales

@Composable
fun SearchScreen(onOpenStory: (String) -> Unit) {
    val p = LocalDarkTales.current
    var query by remember { mutableStateOf("") }
    val all = remember { Catalog.load() }
    val results = remember(query) {
        if (query.isBlank()) emptyList()
        else all.filter {
            it.text.contains(query.trim()) || it.title.contains(query.trim())
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(p.bg)
            .statusBarsPadding()
            .padding(20.dp)
    ) {
        Text(
            stringResource(R.string.search_results),
            fontFamily = Estedad, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            fontSize = 20.sp, color = p.textPrimary
        )
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text(stringResource(R.string.search_hint), color = p.textSecondary, fontSize = 13.sp) },
            singleLine = true,
            shape = androidx.compose.foundation.shape.RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = p.card,
                unfocusedContainerColor = p.card,
                focusedBorderColor = p.accent,
                unfocusedBorderColor = androidx.compose.ui.graphics.Color.Transparent,
                cursorColor = p.accentBright,
                focusedTextColor = p.textPrimary,
                unfocusedTextColor = p.textPrimary
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))
        if (query.isBlank()) {
            EmptyState(R.drawable.ic_search,
                stringResource(R.string.search_hint), stringResource(R.string.no_results_hint))
        } else if (results.isEmpty()) {
            EmptyState(R.drawable.ic_skull,
                stringResource(R.string.no_results), stringResource(R.string.no_results_hint))
        } else {
            Text(
                stringResource(R.string.search_results) + ": " + results.size,
                fontSize = 12.sp, color = p.textSecondary
            )
            Spacer(Modifier.height(10.dp))
            LazyColumn(
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                items(results, key = { it.id }) { story ->
                    StoryCard(story) { onOpenStory(story.id) }
                }
            }
        }
    }
}

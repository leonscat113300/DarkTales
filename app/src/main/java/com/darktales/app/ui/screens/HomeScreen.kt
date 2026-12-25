package com.darktales.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.darktales.app.R
import com.darktales.app.data.AppStore
import com.darktales.app.data.Catalog
import com.darktales.app.ui.components.CategoryCard
import com.darktales.app.ui.components.HeroCarousel
import com.darktales.app.ui.components.SectionTitle
import com.darktales.app.ui.components.StoryCard
import com.darktales.app.ui.theme.Estedad
import com.darktales.app.ui.theme.LocalDarkTales

@Composable
fun HomeScreen(onOpenStory: (String) -> Unit, onOpenCategory: (String) -> Unit) {
    val p = LocalDarkTales.current
    val stories = remember { Catalog.load() }
    val popular = remember(stories) { stories.take(8) }
    val recent = remember(stories) {
        val h = AppStore.lastRead()?.storyId
        val byId = h?.let { stories.filter { s -> s.id != it } } ?: stories
        byId.take(6)
    }

    LazyColumn(
        Modifier.fillMaxSize().background(p.bg),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(Modifier.height(26.dp))
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painterResource(R.drawable.img_logo_wordmark), null,
                    Modifier.height(30.dp), contentScale = ContentScale.Fit
                )
            }
            Text(
                stringResource(R.string.app_subtitle),
                Modifier.padding(horizontal = 22.dp, vertical = 6.dp),
                color = p.textSecondary, fontSize = 12.sp
            )
        }
        item { HeroCarousel(onOpenCategory) }
        item { SectionTitle(stringResource(R.string.section_categories)) }
        items(Catalog.categories) { cat ->
            CategoryCard(cat, Catalog.byCat(cat.id).size) { onOpenCategory(cat.id) }
        }
        item { SectionTitle(stringResource(R.string.section_popular)) }
        items(popular, key = { it.id }) { story ->
            StoryCard(story) { onOpenStory(story.id) }
        }
        item { SectionTitle(stringResource(R.string.section_new)) }
        items(recent, key = { it.id }) { story ->
            StoryCard(story) { onOpenStory(story.id) }
        }
        item { Spacer(Modifier.height(20.dp)) }
    }
}

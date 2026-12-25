package com.darktales.app.ui.components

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.darktales.app.R
import com.darktales.app.data.Category
import com.darktales.app.data.Story
import com.darktales.app.ui.theme.LocalDarkTales
import com.darktales.app.ui.theme.Estedad

@Composable
fun SectionTitle(text: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth().padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(4.dp, 18.dp).clip(RoundedCornerShape(2.dp))
                .background(LocalDarkTales.current.accent)
        )
        Spacer(Modifier.width(10.dp))
        Text(
            text,
            style = androidx.compose.material3.MaterialTheme.typography.titleMedium.copy(
                fontFamily = Estedad, fontSize = 17.sp, fontWeight = FontWeight.Bold
            ),
            color = LocalDarkTales.current.textPrimary
        )
    }
}

@Composable
private fun titleMedium() = androidx.compose.material3.MaterialTheme.typography.titleMedium

@Composable
fun StoryCard(story: Story, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = LocalDarkTales.current.card)
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(
                painterResource(story.imageRes), null,
                Modifier.size(86.dp, 118.dp).clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    story.title,
                    color = LocalDarkTales.current.textPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    maxLines = 2, overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    story.desc,
                    color = LocalDarkTales.current.textSecondary,
                    fontSize = 12.sp, lineHeight = 18.sp,
                    maxLines = 2, overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(R.drawable.ic_clock), null,
                        Modifier.size(13.dp), tint = LocalDarkTales.current.textSecondary)
                    Spacer(Modifier.width(4.dp))
                    Text(stringResource(R.string.minutes_short, story.readingTimeMinutes),
                        color = LocalDarkTales.current.textSecondary, fontSize = 11.sp)
                    Spacer(Modifier.width(14.dp))
                    Icon(painterResource(R.drawable.ic_eye), null,
                        Modifier.size(13.dp), tint = LocalDarkTales.current.textSecondary)
                    Spacer(Modifier.width(4.dp))
                    Text(story.views,
                        color = LocalDarkTales.current.textSecondary, fontSize = 11.sp)
                }
            }
        }
    }
}

@Composable
fun CategoryCard(category: Category, count: Int, onClick: () -> Unit) {
    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .height(120.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
    ) {
        Image(
            painterResource(category.imageRes), null,
            Modifier.fillMaxSize(), contentScale = ContentScale.Crop
        )
        Box(
            Modifier.fillMaxSize().background(
                androidx.compose.ui.graphics.Brush.horizontalGradient(
                    listOf(Color(0xCC0B0A0F), Color(0x440B0A0F))
                )
            )
        )
        Column(
            Modifier.align(Alignment.CenterStart).padding(horizontal = 18.dp)
        ) {
            Text(
                stringResource(category.titleRes),
                color = LocalDarkTales.current.textPrimary,
                fontWeight = FontWeight.Bold, fontSize = 18.sp,
                fontFamily = Estedad
            )
            Spacer(Modifier.height(6.dp))
            Text(
                stringResource(R.string.story_count_format, count),
                color = LocalDarkTales.current.textSecondary, fontSize = 12.sp
            )
        }
    }
}

@Composable
fun EmptyState(iconRes: Int, title: String, hint: String) {
    Column(
        Modifier.fillMaxWidth().padding(vertical = 60.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(painterResource(iconRes), null, Modifier.size(56.dp),
            tint = LocalDarkTales.current.textSecondary)
        Spacer(Modifier.height(16.dp))
        Text(title, color = LocalDarkTales.current.textPrimary,
            fontWeight = FontWeight.Bold, fontSize = 16.sp,
            textAlign = TextAlign.Center)
        Spacer(Modifier.height(8.dp))
        Text(hint, color = LocalDarkTales.current.textSecondary,
            fontSize = 12.sp, textAlign = TextAlign.Center)
    }
}

@Composable
fun MetaChip(iconRes: Int, label: String, labelColor: Color = LocalDarkTales.current.textPrimary) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0x33141018))
            .padding(horizontal = 10.dp, vertical = 5.dp)
    ) {
        Icon(painterResource(iconRes), null, Modifier.size(13.dp), tint = labelColor)
        Spacer(Modifier.width(6.dp))
        Text(label, color = labelColor, fontSize = 11.sp,
            fontWeight = FontWeight.Medium)
    }
}

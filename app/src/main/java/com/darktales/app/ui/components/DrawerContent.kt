package com.darktales.app.ui.components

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.darktales.app.ui.theme.Estedad
import com.darktales.app.ui.theme.LocalDarkTales

@Composable
fun DrawerContent(
    onPopular: () -> Unit,
    onHistory: () -> Unit,
    onAbout: () -> Unit,
    onExit: () -> Unit
) {
    val p = LocalDarkTales.current
    Column(
        Modifier
            .fillMaxSize()
            .background(p.surface)
            .padding(20.dp)
    ) {
        Spacer(Modifier.height(28.dp))
        Image(
            painterResource(R.drawable.img_logo_full), null,
            Modifier.size(96.dp).align(Alignment.CenterHorizontally),
            contentScale = ContentScale.Fit
        )
        Spacer(Modifier.height(10.dp))
        Text(
            stringResource(R.string.app_display_name),
            fontFamily = Estedad, fontWeight = FontWeight.Bold,
            fontSize = 20.sp, color = p.textPrimary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Text(
            stringResource(R.string.drawer_tagline),
            fontSize = 11.sp, color = p.textSecondary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(Modifier.height(28.dp))
        DrawerItem(R.drawable.ic_skull, stringResource(R.string.drawer_popular), onPopular)
        Spacer(Modifier.height(6.dp))
        DrawerItem(R.drawable.ic_clock, stringResource(R.string.drawer_history), onHistory)
        Spacer(Modifier.height(6.dp))
        DrawerItem(R.drawable.ic_info, stringResource(R.string.drawer_about), onAbout)
        Spacer(Modifier.height(6.dp))
        DrawerItem(R.drawable.ic_tombstone, stringResource(R.string.exit_title), onExit)
        Spacer(Modifier.weight(1f))
        Text(
            stringResource(R.string.version_text),
            fontSize = 10.sp, color = p.textSecondary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(Modifier.height(14.dp))
    }
}

@Composable
private fun DrawerItem(iconRes: Int, label: String, onClick: () -> Unit) {
    val p = LocalDarkTales.current
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painterResource(iconRes), null, Modifier.size(20.dp), tint = p.accentBright)
        Spacer(Modifier.width(14.dp))
        Text(label, color = p.textPrimary, fontSize = 14.sp,
            fontWeight = FontWeight.Medium)
    }
}

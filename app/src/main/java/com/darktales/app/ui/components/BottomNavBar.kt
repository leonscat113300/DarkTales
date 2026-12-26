package com.darktales.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.darktales.app.R
import com.darktales.app.ui.theme.LocalDarkTales

data class NavItem(val route: String, val iconRes: Int, val labelRes: Int)

val bottomNavItems = listOf(
    NavItem("home", R.drawable.ic_home, R.string.nav_home),
    NavItem("favorites", R.drawable.ic_heart, R.string.nav_favorites),
    NavItem("history", R.drawable.ic_clock, R.string.nav_history),
    NavItem("settings", R.drawable.ic_tune, R.string.nav_settings)
)

@Composable
fun BottomNavBar(current: String, onSelect: (String) -> Unit) {
    val p = LocalDarkTales.current
    Row(
        Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(p.card)
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        bottomNavItems.forEach { item ->
            val selected = current == item.route
            Column(
                Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .clickable { onSelect(item.route) }
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    painterResource(item.iconRes), null,
                    Modifier.size(22.dp),
                    tint = if (selected) p.accentBright else p.textSecondary
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    stringResource(item.labelRes),
                    fontSize = 10.sp,
                    color = if (selected) p.accentBright else p.textSecondary
                )
            }
        }
    }
}

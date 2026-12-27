package com.darktales.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
fun AboutScreen() {
    val p = LocalDarkTales.current
    Column(
        Modifier
            .fillMaxSize()
            .background(p.bg)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(30.dp))
        Image(
            painterResource(R.drawable.img_logo_full), null,
            Modifier.size(110.dp),
            contentScale = ContentScale.Fit
        )
        Spacer(Modifier.height(16.dp))
        Text(
            stringResource(R.string.app_display_name),
            fontFamily = Estedad, fontWeight = FontWeight.Bold,
            fontSize = 22.sp, color = p.textPrimary
        )
        Text(
            stringResource(R.string.version_text),
            fontSize = 11.sp, color = p.textSecondary
        )
        Spacer(Modifier.height(22.dp))
        Text(
            stringResource(R.string.about_body),
            fontSize = 13.sp, lineHeight = 24.sp,
            color = p.textPrimary
        )
        Spacer(Modifier.height(18.dp))
        Text(
            stringResource(R.string.drawer_tagline),
            fontSize = 12.sp, color = p.textSecondary
        )
        Spacer(Modifier.height(40.dp))
    }
}

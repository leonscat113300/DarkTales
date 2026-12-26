package com.darktales.app.ui.screens

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.core.os.LocaleListCompat
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.darktales.app.R
import com.darktales.app.data.AppStore
import com.darktales.app.data.MusicPlayer
import com.darktales.app.ui.theme.Estedad
import com.darktales.app.ui.theme.LocalDarkTales

@Composable
fun SettingsScreen(onThemeChanged: (Boolean) -> Unit = {}) {
    val p = LocalDarkTales.current
    var font by remember { mutableStateOf(AppStore.fontSize()) }
    var line by remember { mutableStateOf(AppStore.lineSpacing()) }
    var saveHistory by remember { mutableStateOf(AppStore.saveHistory()) }
    var dark by remember { mutableStateOf(AppStore.darkTheme()) }
    var music by remember { mutableStateOf(AppStore.musicEnabled()) }
    var lang by remember { mutableStateOf(AppStore.language()) }
    val context = LocalContext.current

    Column(
        Modifier
            .fillMaxSize()
            .background(p.bg)
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text(
            stringResource(R.string.nav_settings),
            fontFamily = Estedad, fontWeight = FontWeight.Bold,
            fontSize = 20.sp, color = p.textPrimary
        )

        SettingsGroup(stringResource(R.string.font_pref), stringResource(R.string.font_desc)) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf(
                    AppStore.FontSize.SMALL to stringResource(R.string.font_small),
                    AppStore.FontSize.MEDIUM to stringResource(R.string.font_medium),
                    AppStore.FontSize.LARGE to stringResource(R.string.font_large)
                ).forEach { (value, label) ->
                    Pill(selected = font == value, label = label) {
                        font = value; AppStore.setFontSize(value)
                    }
                }
            }
        }

        SettingsGroup(stringResource(R.string.line_pref), stringResource(R.string.line_desc)) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf(
                    AppStore.LineSpacing.TIGHT to stringResource(R.string.line_tight),
                    AppStore.LineSpacing.MEDIUM to stringResource(R.string.line_medium),
                    AppStore.LineSpacing.WIDE to stringResource(R.string.line_wide)
                ).forEach { (value, label) ->
                    Pill(selected = line == value, label = label) {
                        line = value; AppStore.setLineSpacing(value)
                    }
                }
            }
        }

        SettingsGroup(stringResource(R.string.theme_pref), stringResource(R.string.theme_desc)) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf(true to stringResource(R.string.theme_dark),
                       false to stringResource(R.string.theme_light)).forEach { (value, label) ->
                    Pill(selected = dark == value, label = label) {
                        dark = value; AppStore.setDarkTheme(value); onThemeChanged(value)
                    }
                }
            }
        }

        SettingsGroup(stringResource(R.string.language_pref), stringResource(R.string.language_desc)) {
            // v4.0.0: the APK language is fixed at build time — show the active language only
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf(lang to (if (lang == "fa") stringResource(R.string.language_fa)
                               else stringResource(R.string.language_en))).forEach { (value, label) ->
                    Pill(selected = true, label = label) {
                        lang = value
                        AppStore.setLanguage(value)
                        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(value))
                    }
                }
            }
        }

        SettingsGroup(stringResource(R.string.music_pref), stringResource(R.string.music_desc)) {
            Switch(
                checked = music,
                onCheckedChange = {
                    music = it
                    AppStore.setMusicEnabled(it)
                    if (it) MusicPlayer.start(context) else MusicPlayer.stop()
                },
                colors = SwitchDefaults.colors(
                    checkedTrackColor = p.accent,
                    checkedThumbColor = p.textPrimary,
                    uncheckedTrackColor = p.card,
                    uncheckedThumbColor = p.textSecondary
                )
            )
        }

        SettingsGroup(stringResource(R.string.save_history_pref), stringResource(R.string.save_history_desc)) {
            Switch(
                checked = saveHistory,
                onCheckedChange = { saveHistory = it; AppStore.setSaveHistory(it) },
                colors = SwitchDefaults.colors(
                    checkedTrackColor = p.accent,
                    checkedThumbColor = p.textPrimary,
                    uncheckedTrackColor = p.card,
                    uncheckedThumbColor = p.textSecondary
                )
            )
        }
    }
}

@Composable
private fun SettingsGroup(title: String, desc: String, content: @Composable () -> Unit) {
    val p = LocalDarkTales.current
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(p.card)
            .padding(16.dp)
    ) {
        Text(title, color = p.textPrimary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Text(desc, color = p.textSecondary, fontSize = 11.sp)
        Spacer(Modifier.height(12.dp))
        content()
    }
}

@Composable
private fun Pill(selected: Boolean, label: String, onClick: () -> Unit) {
    val p = LocalDarkTales.current
    Text(
        label,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        color = if (selected) p.textPrimary else p.textSecondary,
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (selected) p.accent else p.surface)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 9.dp)
    )
}

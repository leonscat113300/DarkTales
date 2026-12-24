package com.darktales.app

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.os.LocaleListCompat
import com.darktales.app.data.AppStore
import com.darktales.app.data.Catalog
import com.darktales.app.data.MusicPlayer
import com.darktales.app.ui.nav.AppRoot
import com.darktales.app.ui.theme.DarkTalesTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppStore.init(applicationContext)
        // per-app language (Persian default, English switchable in Settings)
        val lang = AppStore.language()
        AppCompatDelegate.setApplicationLocales(
            LocaleListCompat.forLanguageTags(lang)
        )
        window.decorView.layoutDirection = View.LAYOUT_DIRECTION_LOCALE

        setContent {
            var dark by remember { mutableStateOf(AppStore.darkTheme()) }
            var loaded by remember { mutableStateOf(Catalog.isReady && Catalog.currentLang == AppStore.language()) }

            LaunchedEffect(Unit) {
                if (!loaded) {
                    withContext(Dispatchers.IO) { Catalog.load(AppStore.language()) }
                    loaded = true
                }
            }

            DarkTalesTheme(darkTheme = dark) {
                if (loaded) {
                    AppRoot(onExit = {
                        Toast.makeText(this, getString(R.string.exit_message), Toast.LENGTH_LONG).show()
                        finishAffinity()
                    })
                } else {
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(
                                if (dark) com.darktales.app.ui.theme.Background
                                else com.darktales.app.ui.theme.LightPalette.bg
                            )
                    ) {
                        Image(
                            painterResource(R.drawable.img_logo_full), null,
                            Modifier
                                .size(120.dp)
                                .align(Alignment.Center),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        MusicPlayer.start(this)
    }

    override fun onStop() {
        super.onStop()
        MusicPlayer.stop()
    }
}

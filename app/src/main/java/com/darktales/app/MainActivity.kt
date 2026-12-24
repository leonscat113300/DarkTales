package com.darktales.app

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.darktales.app.data.AppStore
import com.darktales.app.data.Catalog
import com.darktales.app.data.MusicPlayer
import com.darktales.app.ui.nav.AppRoot
import com.darktales.app.ui.theme.DarkTalesTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.layoutDirection = View.LAYOUT_DIRECTION_RTL
        AppStore.init(applicationContext)

        setContent {
            var dark by remember { mutableStateOf(AppStore.darkTheme()) }
            var loaded by remember { mutableStateOf(Catalog.isReady) }

            LaunchedEffect(Unit) {
                if (!loaded) {
                    withContext(Dispatchers.IO) { Catalog.load() }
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

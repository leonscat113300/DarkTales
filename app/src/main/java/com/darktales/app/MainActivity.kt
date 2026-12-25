package com.darktales.app

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.os.LocaleListCompat
import com.darktales.app.data.AppStore
import com.darktales.app.data.Catalog
import com.darktales.app.data.MusicPlayer
import com.darktales.app.ui.nav.AppRoot
import com.darktales.app.ui.theme.DarkTalesTheme
import com.darktales.app.ui.theme.Estedad
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppStore.init(applicationContext)
        // per-app language (default comes from the APK build: Farsi or English)
        val lang = AppStore.language()
        AppCompatDelegate.setApplicationLocales(
            LocaleListCompat.forLanguageTags(lang)
        )
        window.decorView.layoutDirection = View.LAYOUT_DIRECTION_LOCALE

        setContent {
            var dark by remember { mutableStateOf(AppStore.darkTheme()) }
            var splashDone by remember { mutableStateOf(false) }
            var loaded by remember { mutableStateOf(Catalog.isReady && Catalog.currentLang == AppStore.language()) }

            LaunchedEffect(Unit) {
                if (!loaded) {
                    withContext(Dispatchers.IO) { Catalog.load(AppStore.language()) }
                    loaded = true
                }
            }

            DarkTalesTheme(darkTheme = dark) {
                if (!splashDone) {
                    // ---- scary logo splash, always shown at app start ----
                    var visible by remember { mutableStateOf(false) }
                    val alpha by animateFloatAsState(
                        targetValue = if (visible) 1f else 0f,
                        animationSpec = tween(900),
                        label = "splash"
                    )
                    LaunchedEffect(Unit) {
                        visible = true
                        delay(1700)
                        splashDone = true
                    }
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(
                                if (dark) com.darktales.app.ui.theme.Background
                                else com.darktales.app.ui.theme.LightPalette.bg
                            )
                    ) {
                        Column(
                            Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painterResource(R.drawable.img_logo_full), null,
                                Modifier
                                    .size(190.dp)
                                    .alpha(alpha),
                                contentScale = ContentScale.Fit
                            )
                            Spacer(Modifier.height(18.dp))
                            androidx.compose.material3.Text(
                                stringResource(R.string.app_name),
                                fontFamily = Estedad, fontWeight = FontWeight.Bold,
                                fontSize = 22.sp,
                                color = com.darktales.app.ui.theme.AccentBright,
                                modifier = Modifier.alpha(alpha)
                            )
                            Spacer(Modifier.height(6.dp))
                            androidx.compose.material3.Text(
                                stringResource(R.string.drawer_tagline),
                                fontFamily = Estedad,
                                fontSize = 12.sp,
                                color = com.darktales.app.ui.theme.TextSecondary,
                                modifier = Modifier.alpha(alpha)
                            )
                        }
                    }
                } else if (loaded) {
                    AppRoot(
                        onExit = {
                            Toast.makeText(this, getString(R.string.exit_message), Toast.LENGTH_LONG).show()
                            finishAffinity()
                        },
                        onDarkChanged = { dark = it }
                    )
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

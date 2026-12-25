package com.darktales.app.data

import android.content.Context
import android.media.MediaPlayer
import com.darktales.app.R

/**
 * Background horror ambience: a single looping MediaPlayer over
 * res/raw/ambient_dread.ogg (a ~90s seamless dark-ambient loop).
 * Playback is bound to the app lifecycle in MainActivity and can be
 * muted from Settings (AppStore.musicEnabled).
 */
object MusicPlayer {
    private var player: MediaPlayer? = null

    @Synchronized
    fun start(context: Context) {
        if (player != null) return
        if (!AppStore.musicEnabled()) return
        try {
            player = MediaPlayer.create(context, R.raw.ambient_dread)?.apply {
                isLooping = true
                setVolume(0.55f, 0.55f)
                start()
            }
        } catch (e: Exception) {
            player = null
        }
    }

    @Synchronized
    fun stop() {
        val p = player
        player = null
        if (p == null) return
        try { p.stop() } catch (_: Exception) {}
        try { p.release() } catch (_: Exception) {}
    }

    @Synchronized
    fun isPlaying(): Boolean = try { player?.isPlaying == true } catch (_: Exception) { false }
}

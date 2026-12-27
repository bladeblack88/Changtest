package com.changtest.app

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

/**
 * Minimal network-stream player. The catalog must supply a verified HTTP(S) URL;
 * this activity deliberately contains no hard-coded channels or stream sources.
 */
class StreamPlayerActivity : AppCompatActivity() {
    private var player: ExoPlayer? = null
    private lateinit var playerView: PlayerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val streamUrl = intent.getStringExtra(EXTRA_STREAM_URL)
        val uri = streamUrl?.let { runCatching { Uri.parse(it) }.getOrNull() }
        val scheme = uri?.scheme?.lowercase()
        if (uri == null || (scheme != "http" && scheme != "https") || uri.host.isNullOrBlank()) {
            Toast.makeText(this, "Не указан корректный интернет-поток", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        playerView = PlayerView(this).apply {
            useController = true
            keepScreenOn = true
        }
        setContentView(playerView)

        player = ExoPlayer.Builder(this).build().also { exoPlayer ->
            playerView.player = exoPlayer
            exoPlayer.setMediaItem(MediaItem.fromUri(uri))
            exoPlayer.prepare()
            exoPlayer.playWhenReady = true
        }
    }

    override fun onStop() {
        playerViewOrNull()?.player = null
        player?.release()
        player = null
        super.onStop()
    }

    private fun playerViewOrNull(): PlayerView? =
        if (::playerView.isInitialized) playerView else null

    companion object {
        const val EXTRA_STREAM_URL = "com.changtest.app.STREAM_URL"
    }
}

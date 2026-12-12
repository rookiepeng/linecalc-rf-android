package com.rookiedev.microwavetools

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import com.rookiedev.microwavetools.ui.TxLineApp
import com.rookiedev.microwavetools.ui.theme.TxLineTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Android 15+ is always edge-to-edge; the bar and cutout styling is in AppTheme. Not using
        // enableEdgeToEdge() because it calls window APIs that Google Play reports as deprecated.
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            WindowCompat.setDecorFitsSystemWindows(window, false)
        }
        setContent {
            TxLineTheme {
                TxLineApp()
            }
        }
    }
}

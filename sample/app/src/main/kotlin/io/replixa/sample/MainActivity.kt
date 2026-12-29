// SPDX-License-Identifier: MIT
// Replixa Android SDK sample app. Copyright (c) [YEAR] Replixa FZE. See LICENSE-SAMPLES.

package io.replixa.sample

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.replixa.android.Replixa
import io.replixa.android.ReplixaChat
import io.replixa.core.ReplixaUser
import kotlinx.coroutines.launch

/**
 * The host app's own screen with two ways to show the chat: as the SDK's Activity ([Replixa.openChat]) or embedded
 * as a composable ([ReplixaChat]). The SDK draws no floating button; the app decides where the entry point goes.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            if (SampleApp.isConfigured) SampleScreen() else MissingKeyScreen()
        }
    }
}

@Composable
private fun SampleScreen() {
    var embedded by rememberSaveable { mutableStateOf(false) }
    if (embedded) {
        // The composable takes the whole screen, draws edge to edge and handles the keyboard itself.
        BackHandler { embedded = false }
        ReplixaChat(onClose = { embedded = false })
        return
    }

    val context = androidx.compose.ui.platform.LocalContext.current
    val scope = rememberCoroutineScope()
    val unread by Replixa.unreadCount.collectAsState()
    val colors = sampleColors()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .safeDrawingPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        BasicText("Replixa sample", style = TextStyle(color = colors.text, fontSize = 24.sp))
        BasicText(
            "SDK ${Replixa.VERSION} · unread messages: $unread",
            style = TextStyle(color = colors.secondaryText, fontSize = 14.sp),
        )

        SampleButton("Open chat (Activity)", colors) { Replixa.openChat(context) }
        SampleButton("Open chat (embedded composable)", colors) { embedded = true }
        SampleButton("Identify a test user", colors) {
            scope.launch {
                // Test persona. In your app, pass your signed-in user and a signature computed on YOUR server;
                // without a signature the details are stored as unverified.
                val result = runCatching {
                    Replixa.identify(ReplixaUser(userId = "sample-user-1", email = "mona@example.com", name = "Mona Hassan"))
                }
                val text = result.fold({ "Identified (verified: ${it.verified})" }, { "Identify failed: ${it.message}" })
                Toast.makeText(context, text, Toast.LENGTH_SHORT).show()
            }
        }
        SampleButton("Log out (reset)", colors) {
            Replixa.reset()
            Toast.makeText(context, "Visitor forgotten", Toast.LENGTH_SHORT).show()
        }
    }
}

@Composable
private fun MissingKeyScreen() {
    val colors = sampleColors()
    Box(
        Modifier
            .fillMaxSize()
            .background(colors.background)
            .safeDrawingPadding()
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        BasicText(
            "Put your widget key in SampleApp.WIDGET_KEY (Replixa dashboard, install settings) and add the " +
                "application ID io.replixa.sample to your workspace's mobile apps.",
            style = TextStyle(color = colors.text, fontSize = 16.sp),
        )
    }
}

@Composable
private fun SampleButton(label: String, colors: SampleColors, onClick: () -> Unit) {
    Box(
        Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(colors.button)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.CenterStart,
    ) {
        BasicText(label, style = TextStyle(color = colors.buttonText, fontSize = 16.sp))
    }
}

/** The host app's own colours (the chat itself takes its colours from your workspace settings). */
private class SampleColors(
    val background: Color,
    val text: Color,
    val secondaryText: Color,
    val button: Color,
    val buttonText: Color,
)

@Composable
private fun sampleColors(): SampleColors {
    val dark = isSystemInDarkTheme()
    return remember(dark) {
        if (dark) {
            SampleColors(Color(0xFF101214), Color(0xFFF2F3F5), Color(0xFFA8ADB4), Color(0xFF2A2E33), Color(0xFFF2F3F5))
        } else {
            SampleColors(Color(0xFFFFFFFF), Color(0xFF14171A), Color(0xFF5B6168), Color(0xFFEDEFF2), Color(0xFF14171A))
        }
    }
}

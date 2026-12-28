// SPDX-License-Identifier: MIT
// Replixa Android SDK sample app. Copyright (c) [YEAR] Replixa FZE. See LICENSE-SAMPLES.

package io.replixa.sample

import android.app.Application
import io.replixa.android.Replixa
import io.replixa.core.ReplixaOptions

class SampleApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // configure() throws IllegalArgumentException for a key that is not "wk_" + 8 to 32 hex characters, so the
        // sample only calls it once you have put your own key in WIDGET_KEY.
        if (isConfigured) {
            Replixa.configure(
                this,
                websiteId = WIDGET_KEY,
                options = ReplixaOptions(
                    // Used only when your workspace has no welcome message of its own.
                    welcomeMessage = "Hi! This is the Replixa sample app. Ask us anything.",
                ),
            )
        }
    }

    companion object {
        /** Your workspace's widget key, from the Replixa dashboard (install settings). It is public, not a secret. */
        const val WIDGET_KEY = "YOUR_WIDGET_KEY"

        val isConfigured: Boolean get() = WIDGET_KEY != "YOUR_WIDGET_KEY"
    }
}

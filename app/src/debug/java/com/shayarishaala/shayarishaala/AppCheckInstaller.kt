package com.shayarishaala.shayarishaala

import com.google.firebase.Firebase
import com.google.firebase.appcheck.appCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory

/**
 * Debug builds aren't installed from Play, so Play Integrity would reject them. The debug provider
 * prints a token to Logcat (tag DebugAppCheckProvider) on first run; add it in Firebase Console >
 * App Check > Apps > Manage debug tokens. Never ship this provider: it is in debug builds only.
 */
internal fun installAppCheck() {
    Firebase.appCheck.installAppCheckProviderFactory(DebugAppCheckProviderFactory.getInstance())
}

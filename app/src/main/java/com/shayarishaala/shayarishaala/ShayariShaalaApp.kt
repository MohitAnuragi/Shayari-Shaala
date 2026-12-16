package com.shayarishaala.shayarishaala

import android.app.Application
import com.google.firebase.Firebase
import com.google.firebase.initialize

class ShayariShaalaApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // App Check must be installed before the first Kalam AI request
        Firebase.initialize(this)
        installAppCheck()
    }
}

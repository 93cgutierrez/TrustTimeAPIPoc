package com.example.trustedtimeapipoc

import android.app.Application
import android.util.Log
import com.google.android.gms.time.TrustedTime
import com.google.android.gms.time.TrustedTimeClient

class TrustTimeApiApp: Application() {

    private val _TAG: String? = TrustTimeApiApp::class.java.simpleName
    companion object {
        var trustedTimeClient: TrustedTimeClient? = null
    }

    override fun onCreate() {
        super.onCreate()
        // Initialize any libraries or components here
        // For example, if you are using Hilt for dependency injection:
        // HiltAndroidApp
        // Or if you are using any other libraries, initialize them here
        TrustedTime.createClient(this)
            .addOnSuccessListener { client ->
                trustedTimeClient = client
            }.addOnFailureListener { exception ->
                Log.e(_TAG, "Failed to create TrustedTimeClient", exception)
                trustedTimeClient = null
            }
        }
}
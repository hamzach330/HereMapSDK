package com.hamza.heremapsdk

import android.app.Application
import com.here.sdk.core.engine.AuthenticationMode
import com.here.sdk.core.engine.SDKNativeEngine
import com.here.sdk.core.engine.SDKOptions

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        val id = BuildConfig.HERE_ACCESS_KEY_ID
        val secret = BuildConfig.HERE_ACCESS_KEY_SECRET
        require(id.isNotBlank() && secret.isNotBlank()) {
            "HERE credentials missing. Add HERE_ACCESS_KEY_ID/SECRET to gradle.properties."
        }

        val auth = AuthenticationMode.withKeySecret(id, secret)
        val options = SDKOptions(auth)

        // Initialize once for the process.
        SDKNativeEngine.makeSharedInstance(this, options)
    }
}
package com.carriez.flutter_hbb

import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.core.content.ContextCompat

// TerraSmart Destek: keeps the tablet registered with the ID server without anyone
// touching it. MainService runs, and so registers, from boot, from an update and from the
// moment the accessibility service connects; screen capture is asked for only when someone
// connects or the operator starts sharing.
object TerraSmartRegistration {
    private const val TAG = "TerraSmartRegistration"
    const val ACTION_REGISTER = "tr.com.terrasmart.rustdesk.REGISTER"

    // Android 12+ lets an app start a foreground service from the background only in some
    // cases. The ones used here: a boot or package-replaced broadcast, a bound accessibility
    // service (the system binds it with BIND_ALLOW_BACKGROUND_ACTIVITY_STARTS), a visible
    // activity, and the battery optimisation exemption given at tablet set-up.
    fun start(context: Context, reason: String) {
        if (MainService.isServing) return
        val intent = Intent(context, MainService::class.java).setAction(ACTION_REGISTER)
        try {
            ContextCompat.startForegroundService(context, intent)
            Log.i(TAG, "Registering with the ID server: $reason")
        } catch (e: IllegalStateException) { // ForegroundServiceStartNotAllowedException
            Log.w(TAG, "Android did not let the service start ($reason): $e")
        }
    }
}

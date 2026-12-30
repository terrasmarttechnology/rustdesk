package com.carriez.flutter_hbb

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

const val DEBUG_BOOT_COMPLETED = "com.carriez.flutter_hbb.DEBUG_BOOT_COMPLETED"

class BootReceiver : BroadcastReceiver() {
    private val logTag = "tagBootReceiver"

    override fun onReceive(context: Context, intent: Intent) {
        Log.d(logTag, "onReceive ${intent.action}")

        // TerraSmart Destek: always register, whatever the "Start on boot" option says and
        // without its permissions; both broadcasts may start a foreground service.
        when (intent.action) {
            Intent.ACTION_BOOT_COMPLETED, DEBUG_BOOT_COMPLETED ->
                TerraSmartRegistration.start(context, "boot")
            Intent.ACTION_MY_PACKAGE_REPLACED ->
                TerraSmartRegistration.start(context, "app updated")
        }
    }
}

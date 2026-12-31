package com.carriez.flutter_hbb

import android.os.Build
import android.os.Environment

// TerraSmart Destek: upstream keeps remote file transfer inside the app's own folder, which
// other apps cannot read. Android's "All files access" opens the whole shared storage to it.
// Tablet set-up gives it over adb; elsewhere someone turns it on once in Android's settings
// (a device owner such as Headwind cannot). Without it, upstream's folder stays in use.
object TerraSmartFiles {
    // The shared storage's path while the access is on, else null. Asked for every request, so
    // turning the access on or off needs no restart.
    fun sharedStorage(): String? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && Environment.isExternalStorageManager()) {
            Environment.getExternalStorageDirectory().path
        } else {
            null
        }
}

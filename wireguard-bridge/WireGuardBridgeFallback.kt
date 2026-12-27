package wireguard.bridge

import android.os.Build

object WireGuardBridgeFallback {
    const val NATIVE_LIB_NAME = "morphewireguard"

    fun isLegacyAndroid10OrBelow(): Boolean = Build.VERSION.SDK_INT <= Build.VERSION_CODES.Q

    fun tryLoadNativeLibrary(): Boolean {
        return try {
            System.loadLibrary(NATIVE_LIB_NAME)
            true
        } catch (_: Throwable) {
            false
        }
    }

    // No-op fallback: returns null so callers can keep direct/existing transport without breaking Android 10+
    fun resolveFallbackEndpoint(): String? = null
}

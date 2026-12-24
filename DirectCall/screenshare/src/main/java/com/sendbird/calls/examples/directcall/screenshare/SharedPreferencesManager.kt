package com.sendbird.calls.examples.directcall.screenshare

import android.content.Context
import android.content.SharedPreferences

object SharedPreferencesManager {
    private lateinit var pref: SharedPreferences
    private const val PREFS_NAME = "SendBirdCallsPrefs"
    private const val KEY_TOKEN = "token"
    private const val KEY_REGISTERED_TOKEN = "registered_token"
    private const val KEY_USER_ID = "user_id"
    private const val KEY_ACCESS_TOKEN = "access_token"
    private const val KEY_APP_ID = "app_id"

    val appId: String?
        get() = pref.getString(KEY_APP_ID, null)

    val userId: String?
        get() = pref.getString(KEY_USER_ID, null)

    /**
     * The access token entered on the sign-in screen. The sample saves it to sign in again after the app restarts,
     * because it has no server. In production, your app must get the token of the signed-in user from your own
     * server, which issues it with the Platform API, and get a new one when it expires.
     */
    val accessToken: String?
        get() = pref.getString(KEY_ACCESS_TOKEN, null)

    fun saveUser(appId: String, userId: String, accessToken: String?) {
        pref.edit()
            .putString(KEY_APP_ID, appId)
            .putString(KEY_USER_ID, userId)
            .putString(KEY_ACCESS_TOKEN, accessToken)
            .apply()
    }

    fun clearUser() {
        pref.edit()
            .remove(KEY_APP_ID)
            .remove(KEY_USER_ID)
            .remove(KEY_ACCESS_TOKEN)
            .apply()
    }

    /** The FCM token of this device. */
    var token: String?
        get() = pref.getString(KEY_TOKEN, null)
        set(value) = pref.edit().putString(KEY_TOKEN, value).apply()

    var registeredToken: String?
        get() = pref.getString(KEY_REGISTERED_TOKEN, null)
        set(value) = pref.edit().putString(KEY_REGISTERED_TOKEN, value).apply()

    fun init(context: Context) {
        pref = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        // Never reuse credentials from an older install without a known app ID.
        if (appId == null && userId != null) clearUser()
    }
}
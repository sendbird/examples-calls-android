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

    var userId: String?
        get() = pref.getString(KEY_USER_ID, null)
        set(value) = pref.edit().putString(KEY_USER_ID, value).apply()

    /**
     * The access token entered on the sign-in screen. The sample saves it to sign in again after the app restarts,
     * because it has no server. In production, your app must get the token of the signed-in user from your own
     * server, which issues it with the Platform API, and get a new one when it expires.
     */
    var accessToken: String?
        get() = pref.getString(KEY_ACCESS_TOKEN, null)
        set(value) = pref.edit().putString(KEY_ACCESS_TOKEN, value).apply()

    /** The FCM token of this device. */
    var token: String?
        get() = pref.getString(KEY_TOKEN, null)
        set(value) = pref.edit().putString(KEY_TOKEN, value).apply()

    var registeredToken: String?
        get() = pref.getString(KEY_REGISTERED_TOKEN, null)
        set(value) = pref.edit().putString(KEY_REGISTERED_TOKEN, value).apply()

    fun init(context: Context) {
        pref = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }
}
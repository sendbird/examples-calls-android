package com.sendbird.calls.examples.directcall.screenshare

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import com.sendbird.calls.AuthenticateParams
import com.sendbird.calls.SendBirdCall
import com.sendbird.calls.SendBirdException
import com.sendbird.calls.User
import com.sendbird.calls.handler.AuthenticateHandler

class AuthenticateActivity : AppCompatActivity() {
    lateinit var applicationIdEt: EditText
    lateinit var userIdEt: EditText
    lateinit var accessTokenEt: EditText

    private lateinit var signInButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_authenticate)
        applicationIdEt = findViewById<EditText>(R.id.et_application_id).apply {
            setText(SharedPreferencesManager.appId ?: BaseApplication.APP_ID)
        }
        userIdEt = findViewById(R.id.et_user_id)
        accessTokenEt = findViewById(R.id.et_access_token)
        signInButton = findViewById(R.id.btn_sign_in)
        signInButton.setOnClickListener(this::onSignInButtonClicked)
        authenticateAutomatically()
    }

    private fun setFormEnabled(enabled: Boolean) {
        applicationIdEt.isEnabled = enabled
        userIdEt.isEnabled = enabled
        accessTokenEt.isEnabled = enabled
        signInButton.isEnabled = enabled
    }

    private fun authenticateAutomatically() {
        SharedPreferencesManager.userId?.let {
            setFormEnabled(false)
            SendBirdCall.authenticate(AuthenticateParams(it).setAccessToken(SharedPreferencesManager.accessToken), object : AuthenticateHandler {
                override fun onResult(user: User?, e: SendBirdException?) {
                    if (e == null) {
                        goToMainActivity()
                    } else {
                        if (e.code in refusedCredentials) {
                            SharedPreferencesManager.clearUser()
                            SharedPreferencesManager.registeredToken = null
                            showToast("Sign in again with a valid user ID and access token.")
                        } else {
                            showToast(e.message ?: "Automatic sign-in failed. Try again.")
                        }
                        setFormEnabled(true)
                    }
                }
            })
        }
    }

    private fun onSignInButtonClicked(view: View) {
        val appId = applicationIdEt.text?.toString()
        val userId = userIdEt.text?.toString()
        val accessToken = accessTokenEt.text?.toString()?.trim()?.ifEmpty { null }

        if (appId.isNullOrEmpty()) {
            showToast("App ID is empty.")
            return
        }

        if (userId.isNullOrEmpty()) {
            showToast("User ID is empty.")
            return
        }

        if (!SendBirdCall.init(applicationContext, appId)) {
            showToast("Check your App ID and try again.")
            return
        }
        setFormEnabled(false)
        SendBirdCall.authenticate(AuthenticateParams(userId).setAccessToken(accessToken), object : AuthenticateHandler {
            override fun onResult(user: User?, e: SendBirdException?) {
                if (e != null) {
                    setFormEnabled(true)
                    showToast(e.message ?: e.toString())
                    return
                }

                SharedPreferencesManager.saveUser(appId, userId, accessToken)
                goToMainActivity()
            }
        })
    }

    private fun goToMainActivity() {
        FcmTokenManager.refreshToken()
        val intent = Intent(applicationContext, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}

// Expired token, deactivated or missing user, invalid token, or revoked session.
private val refusedCredentials = setOf(400109, 400300, 400301, 400302, 400310)

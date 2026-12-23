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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_authenticate)
        applicationIdEt = findViewById<EditText>(R.id.et_application_id).apply {
            setText(SharedPreferencesManager.appId ?: BaseApplication.APP_ID)
        }
        userIdEt = findViewById(R.id.et_user_id)
        accessTokenEt = findViewById(R.id.et_access_token)
        findViewById<Button>(R.id.btn_sign_in).setOnClickListener(this::onSignInButtonClicked)
        authenticateAutomatically()
    }

    private fun authenticateAutomatically() {
        SharedPreferencesManager.userId?.let {
            SendBirdCall.authenticate(AuthenticateParams(it).setAccessToken(SharedPreferencesManager.accessToken), object : AuthenticateHandler {
                override fun onResult(user: User?, e: SendBirdException?) {
                    if (e == null) {
                        goToMainActivity()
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
        SendBirdCall.authenticate(AuthenticateParams(userId).setAccessToken(accessToken), object : AuthenticateHandler {
            override fun onResult(user: User?, e: SendBirdException?) {
                if (e != null) {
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
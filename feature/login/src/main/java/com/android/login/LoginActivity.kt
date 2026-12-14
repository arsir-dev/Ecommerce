package com.android.login

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import com.android.loginscreen.LoginScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LoginScreen(
                onLoginSucces = { token ->
                    Log.d("AUTH_TOKEN", "Berhasil login, token: $token")
                    Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()
                    navigateToHome(token)
                }
            )
        }
    }

    private fun navigateToHome(token: String) {
        try {
            val intent = Intent().apply {
                setClassName(packageName, "com.android.home.HomeActivity")
                putExtra("EXTRA_TOKEN", token)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
            finish()
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(
                this,
                "Login sukses! Halaman Home belum dibuat.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}

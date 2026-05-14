package com.navya.aksharadeepaturor.ui

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.navya.aksharadeepaturor.MainActivity
import com.navya.aksharadeepaturor.R

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Hide action bar on splash
        supportActionBar?.hide()

        // Wait 2 seconds then go to Login or Main
        Handler(Looper.getMainLooper()).postDelayed({
            val prefs = getSharedPreferences("AksharaPrefs", MODE_PRIVATE)
            val isLoggedIn = prefs.getString("user_name", null) != null

            if (isLoggedIn) {
                startActivity(Intent(this, MainActivity::class.java))
            } else {
                startActivity(Intent(this, LoginActivity::class.java))
            }
            finish()
        }, 2000)
    }
}
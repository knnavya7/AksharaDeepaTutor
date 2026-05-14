package com.navya.aksharadeepaturor.ui

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.navya.aksharadeepaturor.MainActivity
import com.navya.aksharadeepaturor.R

class LoginActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        prefs = getSharedPreferences("AksharaPrefs", MODE_PRIVATE)

        // If already logged in, go directly to MainActivity
        if (prefs.getString("user_name", null) != null) {
            goToMain()
            return
        }

        setContentView(R.layout.activity_login)

        findViewById<Button>(R.id.btnStart).setOnClickListener {
            val name = findViewById<EditText>(R.id.etName).text.toString().trim()
            val cls = findViewById<EditText>(R.id.etClass).text.toString().trim()

            if (name.isEmpty() || cls.isEmpty()) {
                Toast.makeText(this, "Please enter your name and class!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            prefs.edit()
                .putString("user_name", name)
                .putString("user_class", cls)
                .apply()

            goToMain()
        }
    }

    private fun goToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
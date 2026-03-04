package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)



        val etEmail = findViewById<EditText>(R.id.etLoginEmail)
        val etPassword = findViewById<EditText>(R.id.etLoginPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvGoToRegistration = findViewById<TextView>(R.id.tvGoToRegistration)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            if (email.isEmpty()) {
                etEmail.error = "ইমেইল দিন"
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                etPassword.error = "পাসওয়ার্ড দিন"
                return@setOnClickListener
            }


            if (email == "admin@test.com" && password == "admin") {
                Toast.makeText(this, "লগইন সফল হয়েছে!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "ভুল ইমেইল বা পাসওয়ার্ড", Toast.LENGTH_SHORT).show()
            }
        }

        tvGoToRegistration.setOnClickListener {
            val intent = Intent(this, registrar::class.java)
            startActivity(intent)
        }
    }
}
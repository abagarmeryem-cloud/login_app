package com.example.myapplication1

import android.os.Bundle
import androidx.activity.ComponentActivity
import android.widget.TextView

class LoginActivity : ComponentActivity() {

    lateinit var welcome: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        welcome = findViewById(R.id.txtWelcome)

        val username = intent.getStringExtra("username")

        welcome.text = "Bienvenue $username"
    }
}
package com.example.myapplication1

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import android.content.Intent
import androidx.activity.ComponentActivity
class MainActivity : ComponentActivity() {
    lateinit var username: EditText
    lateinit var password: EditText
    lateinit var submit: Button
    lateinit var textusername: String
    lateinit var textpassword: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        username=findViewById(R.id.txtUsername)
        password=findViewById(R.id.txtPassword)
        submit=findViewById(R.id.btn_submit)

        submit.setOnClickListener {
            textusername=username.text.toString()
            textpassword=password.text.toString()

            val dialog= AlertDialog.Builder(this)

            dialog.setTitle("authentification App")
            dialog.setPositiveButton("OK",null)
            dialog.setNegativeButton("cancel",null)

            if (textusername == "admin" ){
                dialog.setMessage("Login successful, welcome $textusername")
                dialog.setIcon(android.R.drawable.ic_dialog_info)

                dialog.setPositiveButton("OK") { _, _ ->
                    val intent = Intent(this, LoginActivity::class.java)
                    intent.putExtra("username", textusername)
                    startActivity(intent)
                }
            }else{
                dialog.setMessage("Login failed!!")
                dialog.setIcon(android.R.drawable.ic_dialog_alert)
            }
            dialog.show()
        }
    }
}
package com.example.lifecyclelab

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.Toast



class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val email= findViewById<EditText>(R.id.etEmail)
        val password= findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        var rememberme=findViewById<Button>(R.id.my_checkbox)

        btnLogin.setOnClickListener {
            Toast.makeText(this,"Email: ${email.text},Password: ${password.text},Remember me: ${rememberme.text}",Toast.LENGTH_SHORT).show()
        }
    }


}



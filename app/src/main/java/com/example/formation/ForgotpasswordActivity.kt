package com.example.formation

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class ForgotpasswordActivity : AppCompatActivity() {
    lateinit var btnverif: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgotpassword)
        btnverif= findViewById(R.id.resetPasswordButton)


        btnverif.setOnClickListener {
            val intent = Intent(this, VerifActivity2::class.java)
            startActivity(intent)
        }
    }
}
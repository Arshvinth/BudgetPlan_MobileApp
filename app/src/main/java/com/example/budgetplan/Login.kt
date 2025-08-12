package com.example.budgetplan

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        window.statusBarColor = ContextCompat.getColor(this, R.color.TopBlue)
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.Login)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val SignUpTextBtnL: TextView = findViewById(R.id.SignUpTextBtnL)
        SignUpTextBtnL.setOnClickListener{
            val intent = Intent(this, SignUp::class.java);
            startActivity(intent);
        }

        val LoginBtnL: TextView = findViewById(R.id.LoginBtnL)
        LoginBtnL.setOnClickListener{
            val intent = Intent(this, Login::class.java);
            startActivity(intent);
        }

    }
}
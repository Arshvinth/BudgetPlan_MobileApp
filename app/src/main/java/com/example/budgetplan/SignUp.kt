package com.example.budgetplan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SignUp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        window.statusBarColor = ContextCompat.getColor(this, R.color.TopBlue);
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.SignUP)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val loginBtn: TextView = findViewById(R.id.LoginNav)
        loginBtn.setOnClickListener{
            val intent = Intent(this, Login::class.java);
            startActivity(intent);
        }

        val SigUpBtn: TextView = findViewById(R.id.SignUpNav)
        SigUpBtn.setOnClickListener{
            val intent = Intent(this, SignUp::class.java);
            startActivity(intent);
        }

        val SignUpBtnS: Button = findViewById(R.id.SignUpBtnS)
        SignUpBtnS.setOnClickListener{
            val intent = Intent(this, HomePage::class.java);
            startActivity(intent);
        }

    }
}
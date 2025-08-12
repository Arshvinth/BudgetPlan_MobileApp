package com.example.budgetplan

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class Profile : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        window.statusBarColor = ContextCompat.getColor(this, R.color.TopBlue)

        setContentView(R.layout.activity_profile)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.Profile)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val updateBtnP: Button = findViewById(R.id.updateBtnP)
        updateBtnP.setOnClickListener{
            val intent = Intent(this, HomePage::class.java);
            startActivity(intent);
        }

        val HomeTab1: ImageButton = findViewById(R.id.HomeTab1)
        HomeTab1.setOnClickListener{
            val intent = Intent(this, HomePage::class.java);
            startActivity(intent);
        }

        val BudgetTab: ImageButton = findViewById(R.id.BudgetTab)
        BudgetTab.setOnClickListener{
            val intent = Intent(this, Budget::class.java);
            startActivity(intent);
        }

        val NotificationTab: ImageButton = findViewById(R.id.NotificationTab)
        NotificationTab.setOnClickListener{
            val intent = Intent(this, Notification::class.java);
            startActivity(intent);
        }

        val AchieveTextBtn: TextView = findViewById(R.id.AchieveTextBtn)
        AchieveTextBtn.setOnClickListener{
            val intent = Intent(this, Achievements::class.java);
            startActivity(intent);
        }


    }
}
package com.example.budgetplan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Expenses : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        window.statusBarColor = ContextCompat.getColor(this, R.color.Expense)
        setContentView(R.layout.activity_expenses)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.Expenses)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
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

        val ProfileTab: ImageButton = findViewById(R.id.ProfileTab)
        ProfileTab.setOnClickListener{
            val intent = Intent(this, Profile::class.java);
            startActivity(intent);
        }

        val IncomeBtnI: Button = findViewById(R.id.IncomeBtnI)
        IncomeBtnI.setOnClickListener{
            val intent = Intent(this, Income::class.java);
            startActivity(intent);
        }

        val ExpenseBtnE: Button = findViewById(R.id.ExpenseBtnE)
        ExpenseBtnE.setOnClickListener{
            val intent = Intent(this, Expenses::class.java);
            startActivity(intent);
        }
    }
}
package com.example.databasedetails

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val btnViewUsers = findViewById<Button>(R.id.btnViewUsers)

        btnViewUsers.setOnClickListener {
            startActivity(Intent(this, ViewUsersActivity::class.java))
        }
    }
}
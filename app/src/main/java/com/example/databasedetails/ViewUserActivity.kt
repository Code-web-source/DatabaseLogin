package com.example.databasedetails

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ViewUsersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_user)

        val txtUsers = findViewById<TextView>(R.id.txtUsers)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)
        val btnDelete = findViewById<Button>(R.id.btnDelete)
        val btnBackHome = findViewById<Button>(R.id.btnBackHome)

        val db = DBHelper(this)
        val cursor = db.getAllData()

        var data = ""

        if (cursor.count == 0) {

            Toast.makeText(
                this,
                "No Records Found",
                Toast.LENGTH_SHORT
            ).show()

            txtUsers.text = "No Personal Details Available"

        } else {

            while (cursor.moveToNext()) {

                data += "UID : ${cursor.getInt(0)}\n"
                data += "Name : ${cursor.getString(1)}\n"
                data += "Email : ${cursor.getString(2)}\n"
                data += "\n-------------------------\n\n"
            }

            txtUsers.text = data
        }

        cursor.close()

        // UPDATE DETAILS

        btnUpdate.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    UpdateActivity::class.java
                )
            )
        }

        // DELETE DETAILS

        btnDelete.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    DeleteActivity::class.java
                )
            )
        }

        // BACK TO HOME

        btnBackHome.setOnClickListener {

            Toast.makeText(
                this,
                "Returning to Create Account Page",
                Toast.LENGTH_SHORT
            ).show()

            startActivity(
                Intent(
                    this,
                    MainActivity::class.java
                )
            )

            finish()
        }
    }


}

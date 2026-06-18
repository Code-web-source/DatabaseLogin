package com.example.databasedetails

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class DeleteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_delete)

        val etUid =
            findViewById<TextInputEditText>(R.id.etUid)

        val btnDelete =
            findViewById<MaterialButton>(R.id.btnDelete)

        val dbHelper = DBHelper(this)

        btnDelete.setOnClickListener {

            val uidText =
                etUid.text.toString().trim()

            if (uidText.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please Enter UID",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val uid = uidText.toInt()

                val result =
                    dbHelper.deleteData(uid)

                if (result) {

                    Toast.makeText(
                        this,
                        "Record Deleted Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    val intent = Intent(
                        this,
                        ViewUsersActivity::class.java
                    )

                    startActivity(intent)
                    finish()

                } else {

                    Toast.makeText(
                        this,
                        "UID Not Found",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}
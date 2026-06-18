package com.example.databasedetails

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class UpdateActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_update)

        val etUid = findViewById<TextInputEditText>(R.id.etUid)
        val etName = findViewById<TextInputEditText>(R.id.etName)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)

        val btnUpdate = findViewById<MaterialButton>(R.id.btnUpdate)

        val dbHelper = DBHelper(this)

        btnUpdate.setOnClickListener {

            val uidText = etUid.text.toString().trim()
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()

            if (uidText.isEmpty() || name.isEmpty() || email.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                try {

                    val uid = uidText.toInt()

                    val result = dbHelper.updateData(
                        uid,
                        name,
                        email
                    )

                    if (result) {

                        Toast.makeText(
                            this,
                            "Record Updated Successfully",
                            Toast.LENGTH_SHORT
                        ).show()

                        etUid.text?.clear()
                        etName.text?.clear()
                        etEmail.text?.clear()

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

                } catch (e: Exception) {

                    Toast.makeText(
                        this,
                        "Enter a valid UID",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}
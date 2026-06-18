package com.example.databasedetails

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etUid =
            findViewById<TextInputEditText>(R.id.etUid)

        val etName =
            findViewById<TextInputEditText>(R.id.etName)

        val etEmail =
            findViewById<TextInputEditText>(R.id.etEmail)

        val btnRegister =
            findViewById<MaterialButton>(R.id.btnRegister)

        val dbHelper = DBHelper(this)

        btnRegister.setOnClickListener {

            val uidText =
                etUid.text.toString().trim()

            val name =
                etName.text.toString().trim()

            val email =
                etEmail.text.toString().trim()

            if (
                uidText.isEmpty() ||
                name.isEmpty() ||
                email.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val uid = uidText.toInt()

                val result =
                    dbHelper.insertData(
                        uid,
                        name,
                        email
                    )

                if (result) {

                    Toast.makeText(
                        this,
                        "Account Created Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    etUid.text?.clear()
                    etName.text?.clear()
                    etEmail.text?.clear()

                    val intent =
                        Intent(
                            this,
                            LoginPage::class.java
                        )

                    startActivity(intent)
                    finish()

                } else {

                    Toast.makeText(
                        this,
                        "Data Not Saved",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }


}

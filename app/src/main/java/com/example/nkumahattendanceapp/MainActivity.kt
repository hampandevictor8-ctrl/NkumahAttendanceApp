package com.example.nkumahattendanceapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "AppLifecycle"
    }

    private lateinit var studentId: EditText
    private lateinit var password: EditText
    private lateinit var loginButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d(TAG, "MainActivity: onCreate() called")

        setContentView(R.layout.activity_main)

        studentId = findViewById(R.id.etStudentId)
        password = findViewById(R.id.etPassword)
        loginButton = findViewById(R.id.btnLogin)

        loginButton.setOnClickListener {

            val id = studentId.text.toString().trim()
            val pass = password.text.toString().trim()

            if (id.isEmpty()) {
                studentId.error = "Please enter your Student ID"
                studentId.requestFocus()
                return@setOnClickListener
            }

            if (pass.isEmpty()) {
                password.error = "Please enter your password"
                password.requestFocus()
                return@setOnClickListener
            }

            // Temporary login for the assignment
            if (id == "student" && pass == "1234") {

                Toast.makeText(
                    this,
                    "Login successful",
                    Toast.LENGTH_SHORT
                ).show()

                val intent = Intent(this, HomeActivity::class.java)
                intent.putExtra("STUDENT_ID", id)
                startActivity(intent)

            } else {

                Toast.makeText(
                    this,
                    "Invalid Student ID or Password",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "MainActivity: onStart() called")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "MainActivity: onResume() called")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "MainActivity: onPause() called")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "MainActivity: onStop() called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "MainActivity: onDestroy() called")
    }
}

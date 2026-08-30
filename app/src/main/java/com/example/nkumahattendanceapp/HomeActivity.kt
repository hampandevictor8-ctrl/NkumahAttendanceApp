package com.example.nkumahattendanceapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "HomeLifecycle"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d(TAG, "HomeActivity: onCreate() called")

        setContentView(R.layout.activity_home)

        val studentId = intent.getStringExtra("STUDENT_ID") ?: "Student"

        val welcomeText = findViewById<TextView>(R.id.tvWelcome)
        val logoutButton = findViewById<Button>(R.id.btnLogout)
        val timetableButton = findViewById<Button>(R.id.btnTimetable)
        val noticesButton = findViewById<Button>(R.id.btnNotices)

        welcomeText.text = "Welcome, $studentId!"

        timetableButton.setOnClickListener {
            startActivity(Intent(this, TimetableActivity::class.java))
        }

        noticesButton.setOnClickListener {
            startActivity(Intent(this, NoticesActivity::class.java))
        }

        logoutButton.setOnClickListener {

            val intent = Intent(this, MainActivity::class.java)

            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)

            finish()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "HomeActivity: onStart() called")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "HomeActivity: onResume() called")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "HomeActivity: onPause() called")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "HomeActivity: onStop() called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "HomeActivity: onDestroy() called")
    }
}
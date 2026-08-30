package com.example.nkumahattendanceapp

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class TimetableActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_timetable)

        val btnBack = findViewById<Button>(R.id.btnBackTimetable)
        btnBack.setOnClickListener {
            finish()
        }
    }
}

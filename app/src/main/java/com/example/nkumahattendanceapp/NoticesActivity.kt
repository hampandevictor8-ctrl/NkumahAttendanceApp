package com.example.nkumahattendanceapp

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class NoticesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notices)

        val btnBack = findViewById<Button>(R.id.btnBackNotices)
        btnBack.setOnClickListener {
            finish()
        }
    }
}

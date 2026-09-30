package com.example.week05_basicwidgets

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnExample31).setOnClickListener {
            startActivity(Intent(this, Example31Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample32).setOnClickListener {
            startActivity(Intent(this, Example32Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample33).setOnClickListener {
            startActivity(Intent(this, Example33Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample34).setOnClickListener {
            startActivity(Intent(this, Example34Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample35).setOnClickListener {
            startActivity(Intent(this, Example35Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample36).setOnClickListener {
            startActivity(Intent(this, Example36Activity::class.java))
        }
    }
}

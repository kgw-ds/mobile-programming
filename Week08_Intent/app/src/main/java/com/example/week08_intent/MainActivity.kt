package com.example.week08_intent

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnExample64).setOnClickListener {
            startActivity(Intent(this, Example64Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample65).setOnClickListener {
            startActivity(Intent(this, Example65Activity::class.java))
        }
    }
}

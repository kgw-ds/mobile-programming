package com.example.week06_layout

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnExample41).setOnClickListener {
            startActivity(Intent(this, Example41Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample42).setOnClickListener {
            startActivity(Intent(this, Example42Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample43).setOnClickListener {
            startActivity(Intent(this, Example43Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample44).setOnClickListener {
            startActivity(Intent(this, Example44Activity::class.java))
        }
    }
}

package com.example.week09_menu

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnExample71).setOnClickListener {
            startActivity(Intent(this, Example71Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample72).setOnClickListener {
            startActivity(Intent(this, Example72Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample73).setOnClickListener {
            startActivity(Intent(this, Example73Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample74).setOnClickListener {
            startActivity(Intent(this, Example74Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample75).setOnClickListener {
            startActivity(Intent(this, Example75Activity::class.java))
        }
    }
}

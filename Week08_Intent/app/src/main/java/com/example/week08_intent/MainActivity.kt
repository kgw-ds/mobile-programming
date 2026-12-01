package com.example.week08_intent

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

// 8주차 실습 예제 목록 화면: 버튼을 누르면 각 예제 화면으로 이동
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnExample61).setOnClickListener {
            startActivity(Intent(this, Example61Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample62).setOnClickListener {
            startActivity(Intent(this, Example62Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample63).setOnClickListener {
            startActivity(Intent(this, Example63Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample64).setOnClickListener {
            startActivity(Intent(this, Example64Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample65).setOnClickListener {
            startActivity(Intent(this, Example65Activity::class.java))
        }
    }
}

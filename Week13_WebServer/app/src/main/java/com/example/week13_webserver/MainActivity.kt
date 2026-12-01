package com.example.week13_webserver

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

// 13주차 실습 예제 목록 화면: 버튼을 누르면 각 예제 화면으로 이동
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnExample141).setOnClickListener {
            startActivity(Intent(this, Example141Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample142).setOnClickListener {
            startActivity(Intent(this, Example142Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample143).setOnClickListener {
            startActivity(Intent(this, Example143Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample144).setOnClickListener {
            startActivity(Intent(this, Example144Activity::class.java))
        }
    }
}

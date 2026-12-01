package com.example.week07_event

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

// 7주차 실습 예제 목록 화면: 버튼을 누르면 각 예제 화면으로 이동
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnExample51).setOnClickListener {
            startActivity(Intent(this, Example51Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample52).setOnClickListener {
            startActivity(Intent(this, Example52Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample53).setOnClickListener {
            startActivity(Intent(this, Example53Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample54).setOnClickListener {
            startActivity(Intent(this, Example54Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample55).setOnClickListener {
            startActivity(Intent(this, Example55Activity::class.java))
        }
    }
}

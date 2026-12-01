package com.example.week11_advancedwidget

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

// 11주차 실습 예제 목록 화면: 버튼을 누르면 각 예제 화면으로 이동
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnExample91).setOnClickListener {
            startActivity(Intent(this, Example91Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample92).setOnClickListener {
            startActivity(Intent(this, Example92Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample93).setOnClickListener {
            startActivity(Intent(this, Example93Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample94).setOnClickListener {
            startActivity(Intent(this, Example94Activity::class.java))
        }
    }
}

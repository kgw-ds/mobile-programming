package com.example.week10_dialog

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

// 10주차 실습 예제 목록 화면: 버튼을 누르면 각 예제 화면으로 이동
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnExample81).setOnClickListener {
            startActivity(Intent(this, Example81Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample82).setOnClickListener {
            startActivity(Intent(this, Example82Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample83).setOnClickListener {
            startActivity(Intent(this, Example83Activity::class.java))
        }
    }
}

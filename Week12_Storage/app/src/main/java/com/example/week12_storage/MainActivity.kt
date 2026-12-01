package com.example.week12_storage

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

// 12주차 실습 예제 목록 화면: 버튼을 누르면 각 예제 화면으로 이동
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnExample101).setOnClickListener {
            startActivity(Intent(this, Example101Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample102).setOnClickListener {
            startActivity(Intent(this, Example102Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample103).setOnClickListener {
            startActivity(Intent(this, Example103Activity::class.java))
        }
        findViewById<Button>(R.id.btnExample104).setOnClickListener {
            startActivity(Intent(this, Example104Activity::class.java))
        }
    }
}

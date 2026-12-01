package com.example.week08_intent

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

// 예제 6-5 인텐트 필터를 이용해 이메일 보내기
class Example65Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example65)

        val etTo = findViewById<EditText>(R.id.editTextTo)
        val etSubject = findViewById<EditText>(R.id.editTextSubject)
        val etBody = findViewById<EditText>(R.id.editTextBody)

        findViewById<Button>(R.id.buttonSend).setOnClickListener {
            // ACTION_SEND 인텐트: 인텐트 필터에 SEND 액션을 등록한 앱(Gmail 등)이 받을 수 있음
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_EMAIL, arrayOf(etTo.text.toString()))
                putExtra(Intent.EXTRA_SUBJECT, etSubject.text.toString())
                putExtra(Intent.EXTRA_TEXT, etBody.text.toString())
            }

            // 처리할 수 있는 앱 목록을 보여주고 사용자가 선택
            startActivity(Intent.createChooser(intent, "메일 보내기"))
        }
    }
}

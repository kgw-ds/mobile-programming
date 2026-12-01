package com.example.week08_intent

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// 예제 6-4 암시적 인텐트로 웹 페이지 이동하기
class Example64Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example64)

        val etUrl = findViewById<EditText>(R.id.editTextUrl)

        findViewById<Button>(R.id.buttonWeb).setOnClickListener {
            var url = etUrl.text.toString().trim()

            if (url.isEmpty()) {
                Toast.makeText(this, "웹 URL을 입력하세요", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // www.hanbit.co.kr 처럼 입력해도 열리도록 http(s):// 가 없으면 붙여줌
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://$url"
            }

            // 암시적 인텐트: 액션(ACTION_VIEW)과 데이터(URL)만 지정하면
            // 이를 처리할 수 있는 앱(브라우저)이 실행됨
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            try {
                startActivity(intent)
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(this, "웹 페이지를 열 수 있는 앱이 없습니다", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

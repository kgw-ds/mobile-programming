package com.example.week07_event

import android.os.Bundle
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// 예제 5-3 라디오 버튼을 적용하여 동물 그림자 찾기 퀴즈 만들기
// 고양이와 같은 모양의 그림자 → 정답은 2번
class Example53Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example53)

        val rgShadow = findViewById<RadioGroup>(R.id.radioGroupShadow)

        // 라디오 버튼 선택이 바뀔 때마다 호출
        rgShadow.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == R.id.radioButton2) {
                Toast.makeText(this, "맞았습니다.", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "틀렸습니다.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

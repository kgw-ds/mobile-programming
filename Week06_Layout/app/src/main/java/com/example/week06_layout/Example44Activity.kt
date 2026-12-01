package com.example.week06_layout

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// 예제 4-4 테이블 레이아웃을 적용하여 그림 개수 세기
class Example44Activity : AppCompatActivity() {

    // 그림 속 정답 개수: 거북이 2마리, 물고기 5마리
    private val answerA = 2
    private val answerB = 5

    private lateinit var etObjA: EditText
    private lateinit var etObjB: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example44)

        etObjA = findViewById(R.id.editTextA)
        etObjB = findViewById(R.id.editTextB)
    }

    // 버튼 클릭 시 호출되는 메서드
    fun onClickChoice(view: View?) {
        // 입력된 값을 정수로 변환하여 변수에 저장
        val partA = etObjA.text.toString().toIntOrNull()
        val partB = etObjB.text.toString().toIntOrNull()

        if (partA == null || partB == null) {
            Toast.makeText(this, "개수를 모두 입력하세요", Toast.LENGTH_SHORT).show()
            return
        }

        if (partA == answerA && partB == answerB) {
            Toast.makeText(this, "맞았습니다", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "틀렸습니다", Toast.LENGTH_SHORT).show()
        }
    }
}

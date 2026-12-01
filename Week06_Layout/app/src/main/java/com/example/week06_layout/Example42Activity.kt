package com.example.week06_layout

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// 예제 4-2 선형 레이아웃을 적용하여 비교 연산 맞히기
class Example42Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example42)
    }

    // 비교 연산자 버튼 클릭 시 호출되는 메서드
    // 그림: 왼쪽 고양이 6마리, 오른쪽 고양이 9마리 → 정답은 '<'
    fun onClickChoice(view: View) {
        when (view.id) {
            R.id.imageViewLess ->
                Toast.makeText(this, "맞았습니다", Toast.LENGTH_SHORT).show()
            else ->
                Toast.makeText(this, "틀렸습니다", Toast.LENGTH_SHORT).show()
        }
    }
}

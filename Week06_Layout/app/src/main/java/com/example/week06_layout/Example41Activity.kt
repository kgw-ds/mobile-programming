package com.example.week06_layout

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// 예제 4-1 제약 레이아웃을 적용하여 주사위 숫자 연산하기
class Example41Activity : AppCompatActivity() {

    // 주사위 이미지 리소스 배열 선언
    private val diceNumber = intArrayOf(
        R.drawable.dice1, R.drawable.dice2,
        R.drawable.dice3, R.drawable.dice4,
        R.drawable.dice5, R.drawable.dice6
    )

    private var numA = 0
    private var numB = 0

    private lateinit var ivDiceA: ImageView
    private lateinit var ivDiceB: ImageView
    private lateinit var etSum: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example41)

        ivDiceA = findViewById(R.id.imageViewDiceA)
        ivDiceB = findViewById(R.id.imageViewDiceB)
        etSum = findViewById(R.id.editTextSum)

        // 주사위 값 랜덤으로 설정 (1~6)
        numA = (1..6).random()
        numB = (1..6).random()

        // 주사위 값에 맞는 이미지 출력
        ivDiceA.setImageResource(diceNumber[numA - 1])
        ivDiceB.setImageResource(diceNumber[numB - 1])
    }

    // <결과보기> 버튼 클릭 시 호출되는 메서드
    fun onClickResult(view: View) {
        val answer = etSum.text.toString().toIntOrNull()

        if (answer == null) {
            Toast.makeText(this, "합계를 입력하세요", Toast.LENGTH_SHORT).show()
            return
        }

        if (answer == numA + numB) {
            Toast.makeText(this, "맞았습니다", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "틀렸습니다", Toast.LENGTH_SHORT).show()
        }
    }
}

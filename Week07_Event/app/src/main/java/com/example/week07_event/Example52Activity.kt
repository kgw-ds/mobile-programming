package com.example.week07_event

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// 예제 5-2 체크박스를 적용하여 소방관 용품 찾기 퀴즈 만들기
// 정답: 소방차 + 장갑 (핸드믹서, 청진기는 오답)
class Example52Activity : AppCompatActivity() {

    private val names = arrayOf("소방차", "핸드믹서", "청진기", "장갑")
    private val answers = booleanArrayOf(true, false, false, true)

    private lateinit var checkBoxes: Array<CheckBox>
    private lateinit var btnResult: Button
    private lateinit var tvResult: TextView

    // 결과를 보여준 상태인지 여부 (true면 버튼이 <재시작하기>)
    private var isFinished = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example52)

        checkBoxes = arrayOf(
            findViewById(R.id.checkBox1),
            findViewById(R.id.checkBox2),
            findViewById(R.id.checkBox3),
            findViewById(R.id.checkBox4)
        )
        btnResult = findViewById(R.id.buttonResult)
        tvResult = findViewById(R.id.textViewResult)

        btnResult.setOnClickListener {
            if (isFinished) restart() else showResult()
        }
    }

    // <결과보기>: 선택한 물건 이름을 토스트로, 정답 여부를 버튼 아래에 출력
    private fun showResult() {
        val selected = names.filterIndexed { i, _ -> checkBoxes[i].isChecked }

        if (selected.isEmpty()) {
            Toast.makeText(this, "소방관의 용품을 선택해주세요", Toast.LENGTH_SHORT).show()
            return
        }

        val list = selected.joinToString(", ")
        Toast.makeText(this, "$list${objectParticle(list)} 선택했습니다.", Toast.LENGTH_SHORT).show()

        // 정답 체크박스만 모두 선택했을 때 정답
        val isCorrect = checkBoxes.indices.all { checkBoxes[it].isChecked == answers[it] }
        tvResult.text = if (isCorrect) "맞았습니다" else "틀렸습니다"

        // 결과를 보여준 뒤에는 체크를 바꾸지 못하게 하고 버튼을 <재시작하기>로 변경
        checkBoxes.forEach { it.isEnabled = false }
        btnResult.text = "재시작하기"
        isFinished = true
    }

    // <재시작하기>: 처음 상태로 되돌림
    private fun restart() {
        checkBoxes.forEach {
            it.isChecked = false
            it.isEnabled = true
        }
        tvResult.text = "소방관의 용품을 선택해주세요"
        btnResult.text = "결과보기"
        isFinished = false
    }

    // 마지막 글자에 받침이 있으면 '을', 없으면 '를'
    private fun objectParticle(word: String): String {
        val last = word.last()
        if (last !in '가'..'힣') return "을(를)"
        return if ((last - '가') % 28 != 0) "을" else "를"
    }
}

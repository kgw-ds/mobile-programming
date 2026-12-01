package com.example.week09_menu

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

// 예제 7-5 툴 바에 과일 개수 연산의 정답/오답 횟수 출력하기
class Example75Activity : AppCompatActivity() {

    // 과일 이미지와 값: 체리 3, 레몬 6, 사과 8, 바나나 1
    private val fruitImages = intArrayOf(R.drawable.fruit1, R.drawable.fruit2, R.drawable.fruit3, R.drawable.fruit4)
    private val fruitValues = intArrayOf(3, 6, 8, 1)

    private lateinit var ivFruits: Array<ImageView>
    private lateinit var tvOps: Array<TextView>
    private lateinit var etAnswer: EditText

    private var answer = 0
    private var correctCount = 0
    private var wrongCount = 0
    private var tvCorrectCount: TextView? = null
    private var tvWrongCount: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example75)

        // 레이아웃에 넣은 툴 바를 앱 바로 사용
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))

        ivFruits = arrayOf(
            findViewById(R.id.imageViewFruit1),
            findViewById(R.id.imageViewFruit2),
            findViewById(R.id.imageViewFruit3)
        )
        tvOps = arrayOf(findViewById(R.id.textViewOp1), findViewById(R.id.textViewOp2))
        etAnswer = findViewById(R.id.editTextAnswer)

        findViewById<Button>(R.id.buttonRestart).setOnClickListener { makeQuiz() }
        findViewById<Button>(R.id.buttonResult).setOnClickListener { checkAnswer() }

        makeQuiz()
    }

    // 과일 3개와 +/- 연산자를 랜덤으로 정해 문제 만들기
    private fun makeQuiz() {
        val picks = IntArray(3) { (0..3).random() }
        picks.forEachIndexed { i, f -> ivFruits[i].setImageResource(fruitImages[f]) }

        answer = fruitValues[picks[0]]
        for (i in 0 until 2) {
            val isPlus = (0..1).random() == 0
            tvOps[i].text = if (isPlus) "+" else "-"
            answer += if (isPlus) fruitValues[picks[i + 1]] else -fruitValues[picks[i + 1]]
        }
        etAnswer.setText("")
    }

    private fun checkAnswer() {
        val input = etAnswer.text.toString().toIntOrNull()
        if (input == null) {
            Toast.makeText(this, "답을 입력하세요", Toast.LENGTH_SHORT).show()
            return
        }

        if (input == answer) {
            correctCount++
            Toast.makeText(this, "맞았습니다", Toast.LENGTH_SHORT).show()
        } else {
            wrongCount++
            Toast.makeText(this, "틀렸습니다", Toast.LENGTH_SHORT).show()
        }
        updateCounts()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.toolbar_menu, menu)
        tvCorrectCount = menu.findItem(R.id.itemCorrect).actionView?.findViewById(R.id.textViewCorrectCount)
        tvWrongCount = menu.findItem(R.id.itemWrong).actionView?.findViewById(R.id.textViewWrongCount)
        updateCounts()
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.itemReset -> {
                correctCount = 0
                wrongCount = 0
                updateCounts()
            }
            // 종료: 이 예제 화면을 닫음 (통합 앱이라 예제 목록으로 돌아감)
            R.id.itemExit -> finish()
            else -> return super.onOptionsItemSelected(item)
        }
        return true
    }

    private fun updateCounts() {
        tvCorrectCount?.text = correctCount.toString()
        tvWrongCount?.text = wrongCount.toString()
    }
}

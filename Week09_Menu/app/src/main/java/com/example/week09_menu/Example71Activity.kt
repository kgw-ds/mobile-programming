package com.example.week09_menu

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

// 예제 7-1 옵션 메뉴를 적용한 사칙 연산 퀴즈 만들기
// 메뉴에서 연산을 고르면 "A ○ ? = C" 문제가 나오고, 위의 숫자 3개 중 ?에 들어갈 숫자를 고름
class Example71Activity : AppCompatActivity() {

    private val btnImages = intArrayOf(
        R.drawable.btn0, R.drawable.btn1, R.drawable.btn2, R.drawable.btn3, R.drawable.btn4,
        R.drawable.btn5, R.drawable.btn6, R.drawable.btn7, R.drawable.btn8, R.drawable.btn9
    )
    private val numImages = intArrayOf(
        R.drawable.num0, R.drawable.num1, R.drawable.num2, R.drawable.num3, R.drawable.num4,
        R.drawable.num5, R.drawable.num6, R.drawable.num7, R.drawable.num8, R.drawable.num9
    )

    // 연산자 이미지: op1 + / op2 - / op3 × / op4 % / op5 ? / op6 =
    private val opPlus = R.drawable.op1
    private val opMinus = R.drawable.op2
    private val opTimes = R.drawable.op3
    private val opMod = R.drawable.op4
    private val opQuestion = R.drawable.op5
    private val opEqual = R.drawable.op6

    private lateinit var layoutEquation: LinearLayout
    private lateinit var ivChoices: Array<ImageView>

    private var operator = '+'
    private var answer = 0
    private val choices = IntArray(3)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example71)

        // 레이아웃의 툴 바를 앱 바로 사용 → 옵션 메뉴가 툴 바에 표시됨
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))

        layoutEquation = findViewById(R.id.layoutEquation)
        ivChoices = arrayOf(
            findViewById(R.id.imageViewChoice1),
            findViewById(R.id.imageViewChoice2),
            findViewById(R.id.imageViewChoice3)
        )

        ivChoices.forEachIndexed { i, iv ->
            iv.setOnClickListener {
                if (choices[i] == answer) {
                    Toast.makeText(this, "맞았습니다", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "틀렸습니다", Toast.LENGTH_SHORT).show()
                }
            }
        }

        makeQuiz('+')
    }

    // 옵션 메뉴 생성: res/menu/option_menu.xml
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.option_menu, menu)
        return true
    }

    // 옵션 메뉴 항목을 선택했을 때
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.itemAdd -> makeQuiz('+')
            R.id.itemSub -> makeQuiz('-')
            R.id.itemMul -> makeQuiz('*')
            R.id.itemMod -> makeQuiz('%')
            else -> return super.onOptionsItemSelected(item)
        }
        return true
    }

    private fun calc(a: Int, b: Int, op: Char): Int = when (op) {
        '+' -> a + b
        '-' -> a - b
        '*' -> a * b
        else -> a % b
    }

    // 문제 만들기: A ○ answer = result, 보기 3개 중 1개가 정답
    private fun makeQuiz(op: Char) {
        operator = op
        var a: Int
        var result: Int
        var wrongs: List<Int>

        while (true) {
            a = (0..9).random()
            answer = if (op == '%') (1..9).random() else (0..9).random()
            result = calc(a, answer, op)

            // 오답 보기 2개: 넣어도 결과가 같아지는 숫자는 제외해야 정답이 하나뿐
            val candidates = (0..9).filter { it != answer && !(op == '%' && it == 0) && calc(a, it, op) != result }
            if (candidates.size >= 2) {
                wrongs = candidates.shuffled().take(2)
                break
            }
        }

        val shuffled = (wrongs + answer).shuffled()
        for (i in 0 until 3) {
            choices[i] = shuffled[i]
            ivChoices[i].setImageResource(btnImages[shuffled[i]])
        }

        showEquation(a, result)
    }

    // 칠판에 "A ○ ? = 결과"를 숫자·연산자 이미지로 표시
    private fun showEquation(a: Int, result: Int) {
        val images = mutableListOf(numImages[a])
        images += when (operator) {
            '+' -> opPlus
            '-' -> opMinus
            '*' -> opTimes
            else -> opMod
        }
        images += opQuestion
        images += opEqual
        if (result < 0) images += opMinus
        Math.abs(result).toString().forEach { images += numImages[it - '0'] }

        layoutEquation.removeAllViews()
        val size = (36 * resources.displayMetrics.density).toInt()
        for (res in images) {
            val iv = ImageView(this)
            iv.layoutParams = LinearLayout.LayoutParams(size, LinearLayout.LayoutParams.MATCH_PARENT)
            iv.scaleType = ImageView.ScaleType.FIT_CENTER
            iv.setImageResource(res)
            layoutEquation.addView(iv)
        }
    }
}

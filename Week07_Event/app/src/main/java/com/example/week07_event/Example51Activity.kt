package com.example.week07_event

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// 예제 5-1 버튼 클릭 이벤트로 그림 퀴즈 만들기
// 달팽이에게 맞는 껍데기를 고르는 퀴즈 → 정답은 2번
class Example51Activity : AppCompatActivity() {

    private lateinit var ivSelected: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example51)

        ivSelected = findViewById(R.id.imageViewSelected)

        // 이벤트 리스너 객체를 만들어 보기 그림 4개에 등록
        val listener = AnswerClickListener()
        findViewById<ImageView>(R.id.imageViewAnswer1).setOnClickListener(listener)
        findViewById<ImageView>(R.id.imageViewAnswer2).setOnClickListener(listener)
        findViewById<ImageView>(R.id.imageViewAnswer3).setOnClickListener(listener)
        findViewById<ImageView>(R.id.imageViewAnswer4).setOnClickListener(listener)
    }

    // 이벤트 리스너 클래스: View.OnClickListener 인터페이스 구현
    inner class AnswerClickListener : View.OnClickListener {
        override fun onClick(view: View) {
            // 클릭한 보기 그림을 문제 그림 위에 표시
            val image = when (view.id) {
                R.id.imageViewAnswer1 -> R.drawable.answer1
                R.id.imageViewAnswer2 -> R.drawable.answer2
                R.id.imageViewAnswer3 -> R.drawable.answer3
                else -> R.drawable.answer4
            }
            ivSelected.setImageResource(image)
            ivSelected.visibility = View.VISIBLE

            // 정답 여부를 토스트로 출력
            if (view.id == R.id.imageViewAnswer2) {
                Toast.makeText(this@Example51Activity, "맞았습니다", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this@Example51Activity, "틀렸습니다", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

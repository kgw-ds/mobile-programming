package com.example.week09_menu

import android.os.Bundle
import android.view.ContextMenu
import android.view.MenuItem
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// 예제 7-2 컨텍스트 메뉴를 적용한 비교 연산 퀴즈 만들기
// 고양이: 왼쪽 4마리 > 오른쪽 3마리 / 강아지: 왼쪽 3마리 < 오른쪽 4마리
class Example72Activity : AppCompatActivity() {

    private lateinit var ivSign1: ImageView
    private lateinit var ivSign2: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example72)

        ivSign1 = findViewById(R.id.imageViewSign1)
        ivSign2 = findViewById(R.id.imageViewSign2)

        // 길게 누르면 컨텍스트 메뉴가 나타나도록 뷰 등록
        registerForContextMenu(ivSign1)
        registerForContextMenu(ivSign2)
    }

    // 컨텍스트 메뉴 생성: 어떤 뷰를 눌렀는지에 따라 다른 메뉴
    override fun onCreateContextMenu(menu: ContextMenu, v: View, menuInfo: ContextMenu.ContextMenuInfo?) {
        super.onCreateContextMenu(menu, v, menuInfo)
        if (v.id == R.id.imageViewSign1) {
            menu.setHeaderTitle("고양이 비교 메뉴")
            menuInflater.inflate(R.menu.cat_menu, menu)
        } else {
            menu.setHeaderTitle("강아지 비교 메뉴")
            menuInflater.inflate(R.menu.dog_menu, menu)
        }
    }

    // 컨텍스트 메뉴 항목 선택
    override fun onContextItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.catGreat -> check(ivSign1, R.drawable.sign_great, true)
            R.id.catSmall -> check(ivSign1, R.drawable.sign_small, false)
            R.id.catEqual -> check(ivSign1, R.drawable.sign_equal, false)
            R.id.dogGreat -> check(ivSign2, R.drawable.sign_great, false)
            R.id.dogSmall -> check(ivSign2, R.drawable.sign_small, true)
            R.id.dogEqual -> check(ivSign2, R.drawable.sign_equal, false)
            else -> return super.onContextItemSelected(item)
        }
        return true
    }

    private fun check(sign: ImageView, image: Int, isCorrect: Boolean) {
        sign.setImageResource(image)
        val msg = if (isCorrect) "맞았습니다" else "틀렸습니다"
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}

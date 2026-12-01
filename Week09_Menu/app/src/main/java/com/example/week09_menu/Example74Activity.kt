package com.example.week09_menu

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

// 예제 7-4 액션 바에 찬성/반대 액션 아이템 적용하기
class Example74Activity : AppCompatActivity() {

    private var yesCount = 0
    private var noCount = 0

    // 액션 아이템(yes_layout, no_layout) 안의 횟수 표시 텍스트뷰
    private var tvYesCount: TextView? = null
    private var tvNoCount: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example74)

        // 툴 바를 액션 바로 지정
        setSupportActionBar(findViewById<Toolbar>(R.id.toolbar))

        findViewById<Button>(R.id.buttonYes).setOnClickListener {
            yesCount++
            updateCounts()
        }
        findViewById<Button>(R.id.buttonNo).setOnClickListener {
            noCount++
            updateCounts()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.actionbar_menu, menu)

        // actionLayout으로 지정한 레이아웃에서 텍스트뷰 찾기
        tvYesCount = menu.findItem(R.id.itemYes).actionView?.findViewById(R.id.textViewYesCount)
        tvNoCount = menu.findItem(R.id.itemNo).actionView?.findViewById(R.id.textViewNoCount)
        updateCounts()
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.itemReset -> {
                yesCount = 0
                noCount = 0
                updateCounts()
            }
            // 종료: 이 예제 화면을 닫음 (통합 앱이라 예제 목록으로 돌아감)
            R.id.itemExit -> finish()
            else -> return super.onOptionsItemSelected(item)
        }
        return true
    }

    private fun updateCounts() {
        tvYesCount?.text = yesCount.toString()
        tvNoCount?.text = noCount.toString()
    }
}

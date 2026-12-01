package com.example.week07_event

import android.graphics.Color
import android.graphics.PorterDuff
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat

// 예제 5-5 스위치를 적용하여 고양이와 조명 조작하기
class Example55Activity : AppCompatActivity() {

    private lateinit var ivWindow: ImageView
    private lateinit var ivLamp: ImageView
    private lateinit var ivCat: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example55)

        ivWindow = findViewById(R.id.imageViewWindow)
        ivLamp = findViewById(R.id.imageViewLamp)
        ivCat = findViewById(R.id.imageViewCat)

        val swCat = findViewById<SwitchCompat>(R.id.switchCat)
        val swLight = findViewById<SwitchCompat>(R.id.switchLight)

        // 처음에는 조명이 꺼진 상태 → 창문을 어둡게
        setLight(false)

        // '고양이' 스위치: ON이면 고양이 보이기, OFF면 숨기기
        swCat.setOnCheckedChangeListener { _, isChecked ->
            ivCat.visibility = if (isChecked) View.VISIBLE else View.INVISIBLE
        }

        // '라이트' 스위치: ON이면 조명 켜기, OFF면 끄기
        swLight.setOnCheckedChangeListener { _, isChecked ->
            setLight(isChecked)
        }
    }

    private fun setLight(isOn: Boolean) {
        if (isOn) {
            ivLamp.setImageResource(R.drawable.light32)
            ivWindow.clearColorFilter()
        } else {
            ivLamp.setImageResource(R.drawable.light31)
            // 조명이 꺼지면 창문 그림 위에 회색을 덮어 어둡게 표현
            ivWindow.setColorFilter(Color.argb(150, 170, 170, 170), PorterDuff.Mode.SRC_ATOP)
        }
    }
}

package com.example.week07_event

import android.os.Bundle
import android.widget.ImageView
import android.widget.ToggleButton
import androidx.appcompat.app.AppCompatActivity

// 예제 5-4 토글 버튼을 적용하여 화면 속 조명을 켜고 끄기
class Example54Activity : AppCompatActivity() {

    private lateinit var ivRoom: ImageView
    private lateinit var ivLights: Array<ImageView>

    // 조명이 꺼졌을 때 / 켜졌을 때 이미지
    private val lightOff = intArrayOf(R.drawable.light11, R.drawable.light12, R.drawable.light13)
    private val lightOn = intArrayOf(R.drawable.light21, R.drawable.light22, R.drawable.light23)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example54)

        ivRoom = findViewById(R.id.imageViewRoom)
        ivLights = arrayOf(
            findViewById(R.id.imageViewLight1),
            findViewById(R.id.imageViewLight2),
            findViewById(R.id.imageViewLight3)
        )

        val tbLight = findViewById<ToggleButton>(R.id.toggleButtonLight)

        // 토글 버튼의 ON/OFF 상태가 바뀔 때 호출
        tbLight.setOnCheckedChangeListener { button, isChecked ->
            if (isChecked) {
                // ON: 밝은 방, 켜진 조명, ON 스위치
                ivRoom.setImageResource(R.drawable.bg2)
                ivLights.forEachIndexed { i, iv -> iv.setImageResource(lightOn[i]) }
                button.setBackgroundResource(R.drawable.on)
            } else {
                // OFF: 어두운 방, 꺼진 조명, OFF 스위치
                ivRoom.setImageResource(R.drawable.bg1)
                ivLights.forEachIndexed { i, iv -> iv.setImageResource(lightOff[i]) }
                button.setBackgroundResource(R.drawable.off)
            }
        }
    }
}

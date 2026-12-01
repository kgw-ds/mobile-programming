package com.example.week11_advancedwidget

// 예제 9-3 스피너 - 선택 항목 이미지 출력

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Example93Activity : AppCompatActivity() {
    var catsList = ArrayList<Example93MyItem>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_example93)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //데이터 소스 선언
        catsList.add(Example93MyItem("아비시안", R.drawable.abyssinian))
        catsList.add(Example93MyItem("샴", R.drawable.siamese))
        catsList.add(Example93MyItem("앙고라", R.drawable.angora))
        catsList.add(Example93MyItem("렉돌",R.drawable.regdol))
        catsList.add(Example93MyItem("뱅갈", R.drawable.bengal))
        catsList.add(Example93MyItem("스핑크스", R.drawable.sphinx))
        catsList.add(Example93MyItem("페르시안", R.drawable.persian))
        val spin : Spinner = findViewById(R.id.spinner)
        val image : ImageView = findViewById(R.id.imageView)
        //어댑터 설정
        val adapter = Example93MyAdapter(catsList)
        spin.adapter =  adapter
        //스피너의 항목 선택 이벤트 처리
        spin.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
                val itemValue = p0?.getItemAtPosition(p2) as Example93MyItem
                image.setImageResource(itemValue.image)
                Toast.makeText(applicationContext, itemValue.name, Toast.LENGTH_SHORT).show()
            }
            override fun onNothingSelected(p0: AdapterView<*>?) {
                TODO("Not yet implemented")
            }
        }
    }
}
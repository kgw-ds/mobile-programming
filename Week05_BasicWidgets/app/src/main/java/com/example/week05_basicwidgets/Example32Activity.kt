package com.example.week05_basicwidgets

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Example32Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example32)

        val textView = findViewById<TextView>(R.id.textView)
        textView.text = "Hello World!"
        textView.setTextColor(Color.parseColor("#03A9F4"))
        textView.typeface = Typeface.SERIF
        textView.textSize = 50f
    }
}

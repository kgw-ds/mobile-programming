package com.example.week05_basicwidgets

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Example33Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example33)
    }

    fun addNumbers(view: View) {
        val num1 = 200
        val num2 = 300
        val result = num1 + num2

        Toast.makeText(this, result.toString(), Toast.LENGTH_SHORT).show()
    }
}

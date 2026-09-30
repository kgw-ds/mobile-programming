package com.example.week05_basicwidgets

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Example34Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_example34)

        val editName = findViewById<EditText>(R.id.editName)
        val editPassword = findViewById<EditText>(R.id.editPassword)
        val editEmail = findViewById<EditText>(R.id.editEmail)
        val editBirth = findViewById<EditText>(R.id.editBirth)
        val editPhone = findViewById<EditText>(R.id.editPhone)

        val btnResult = findViewById<Button>(R.id.btnResult)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnResult.setOnClickListener {

            val name = editName.text.toString()
            val password = editPassword.text.toString()
            val email = editEmail.text.toString()
            val birth = editBirth.text.toString()
            val phone = editPhone.text.toString()

            txtResult.text = """
                이름: $name
                비밀번호: $password
                이메일: $email
                생일: $birth
                전화번호: $phone
            """.trimIndent()
        }
    }
}

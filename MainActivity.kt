package com.example.exam1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val username = findViewById<EditText>(R.id.username)
        val password = findViewById<EditText>(R.id.password)
        val btn = findViewById<Button>(R.id.btn)

        val user = findViewById<TextView>(R.id.user)
        val pass = findViewById<TextView>(R.id.pass)

        btn.setOnClickListener {
            val u = username.text.toString()
            val p = password.text.toString()

            user.text = "User: $u"
            pass.text = "Pass: $p"
        }
    }
}

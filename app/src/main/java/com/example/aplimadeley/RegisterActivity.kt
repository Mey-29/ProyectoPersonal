package com.example.aplimadeley

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.TextView


class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        setupLoginLink()
    }

    private fun setupLoginLink(){
     val textViewLogin = findViewById<TextView>( R.id.text_view_ir_a_login)
        textViewLogin.setOnClickListener {
        val intent = Intent(this, LoginActivity::class.java)

        startActivity(intent)

    }
    }
}
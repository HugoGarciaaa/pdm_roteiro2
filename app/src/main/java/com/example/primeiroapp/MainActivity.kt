package com.example.primeiroapp

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btn1 = findViewById<Button>(R.id.btn1)
        val btn2 = findViewById<Button>(R.id.btn2)
        val btn3 = findViewById<Button>(R.id.btn3)
        val btn4 = findViewById<Button>(R.id.btn4)
        val btn5 = findViewById<Button>(R.id.btn5)

        btn1.setOnClickListener {
            Toast.makeText(this, "Bem-vindo ao meu App! você clicou no botão 1 Verde", Toast.LENGTH_LONG).show()
        }

        btn2.setOnClickListener {
            Toast.makeText(this, "Bem-vindo ao meu App! você clicou no botão 2", Toast.LENGTH_LONG).show()
        }

        btn3.setOnClickListener {
            Toast.makeText(this, "Bem-vindo ao meu App! você clicou no botão 3", Toast.LENGTH_LONG).show()
        }

        btn4.setOnClickListener {
            Toast.makeText(this, "Bem-vindo ao meu App! você clicou no botão 4", Toast.LENGTH_LONG).show()
        }

        btn5.setOnClickListener {
            Toast.makeText(this, "Bem-vindo ao meu App! você clicou no botão 5", Toast.LENGTH_LONG).show()
        }
        }
}
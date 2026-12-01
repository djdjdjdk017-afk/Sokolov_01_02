package com.bignerdranch.android.sokolovia_01_02

import android.os.Bundle
import android.content.Intent
import android.widget.*
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvShapeName = findViewById<TextView>(R.id.tvShapeName)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val shapeName = intent.getStringExtra("SHAPE_NAME") ?: "Неизвестно"
        val result = intent.getStringExtra("RESULT") ?: "0"

        tvShapeName.text = shapeName
        tvResult.text = result

        btnBack.setOnClickListener {
            finish()
        }
    }
}
package com.stivenlopera.lorq2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Abrir MenActivity al pulsar el botón MEN
        val btnMen = findViewById<Button>(R.id.btnMen)
        btnMen.setOnClickListener {
            val intent = Intent(this, MenActivity::class.java)
            startActivity(intent)
        }

        val btnWomen = findViewById<Button>(R.id.btnWomen)
        btnWomen.setOnClickListener {
            val intent = Intent(this, WomenActivity::class.java)
            startActivity(intent)
        }
    }
}
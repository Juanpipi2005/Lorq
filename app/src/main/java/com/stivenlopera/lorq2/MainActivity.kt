package com.stivenlopera.lorq2

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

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

        // Configurar botón de Instagram
        findViewById<ImageView>(R.id.btnInstagram)?.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/lorq.co?igsh=MTc5YnFiNjZudWpjNQ=="))
            startActivity(intent)
        }

        // Configurar botón de Facebook
        findViewById<ImageView>(R.id.btnFacebook)?.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/share/19hhCqYxSd/?mibextid=wwXIfr"))
            startActivity(intent)
        }

        // Configurar botón de WhatsApp (FAB) con el número actualizado
        findViewById<FloatingActionButton>(R.id.fab_whatsapp)?.setOnClickListener {
            val url = "https://api.whatsapp.com/send?phone=573112143723"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }
}
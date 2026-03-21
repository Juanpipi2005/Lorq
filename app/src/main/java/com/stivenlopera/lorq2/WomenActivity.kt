package com.stivenlopera.lorq2

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.stivenlopera.lorq2.viewmodel.SearchViewModel

class WomenActivity : AppCompatActivity() {
    private lateinit var inputSearchWomen: EditText
    private var isProgrammaticUpdate = false

    // ViewModel persiste al rotar pantalla
    private val viewModel: SearchViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_women)

        inputSearchWomen = findViewById(R.id.inputSearchWomen)

        // Observar el texto guardado en el ViewModel
        viewModel.searchText.observe(this) { text ->
            val newText = text ?: ""
            if (inputSearchWomen.text.toString() != newText) {
                isProgrammaticUpdate = true
                inputSearchWomen.setText(newText)
                inputSearchWomen.setSelection(newText.length)
                isProgrammaticUpdate = false
            }
        }

        // Actualizar el ViewModel cuando el usuario escribe
        inputSearchWomen.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                if (isProgrammaticUpdate) return
                viewModel.updateText(s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Configurar botón de regresar
        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }

        // Configurar botón de Instagram
        findViewById<ImageView>(R.id.btnInstagram)?.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/lorq.co?igsh=MTc5YnFiNjZudWpjNQ=="))
            startActivity(intent)
        }
    }
}

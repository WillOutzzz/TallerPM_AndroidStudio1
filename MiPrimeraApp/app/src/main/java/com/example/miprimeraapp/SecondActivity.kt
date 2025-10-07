package com.example.miprimeraapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val nombre = intent.getStringExtra(MainActivity.EXTRA_NOMBRE)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        tvResultado.text = if (!nombre.isNullOrEmpty()) "Hola, $nombre" else "Hola, Invitado"
    }
}

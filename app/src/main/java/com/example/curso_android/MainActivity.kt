package com.example.curso_android

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity // <--- Importante: Esta es la librería correcta

class MainActivity : AppCompatActivity() { // <--- Hereda de AppCompatActivity
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Vinculamos el diseño XML
        setContentView(R.layout.profile)

    }
}
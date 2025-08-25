package com.example.proyectobase

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)

        val edNombre: EditText = findViewById(R.id.ed_nombre)
        val edApellido: EditText = findViewById(R.id.ed_apellido)
        val edFecha: EditText = findViewById(R.id.ed_fecha_nacimiento)
        val btnGuardar: Button = findViewById(R.id.btn_guardar)

        btnGuardar.setOnClickListener {
            val nombre = edNombre.text.toString()
            val apellido = edApellido.text.toString()
            val fecha = edFecha.text.toString()

            Toast.makeText(
                this,
                "Información guardada:\n$nombre $apellido - $fecha",
                Toast.LENGTH_LONG
            ).show()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

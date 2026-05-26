package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var txtNombre: EditText
    lateinit var txtEdad: EditText
    lateinit var btnGuardar: Button
    lateinit var txtDatos: TextView
    lateinit var db: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtNombre = findViewById(R.id.txtNombre)
        txtEdad = findViewById(R.id.txtEdad)
        btnGuardar = findViewById(R.id.btnGuardar)
        txtDatos = findViewById(R.id.txtDatos)

        db = DBHelper(this)

        btnGuardar.setOnClickListener {

            val nombre = txtNombre.text.toString()
            val edad = txtEdad.text.toString()

            if (nombre.isNotEmpty() && edad.isNotEmpty()) {

                val resultado = db.insertarDatos(nombre, edad)

                if (resultado) {

                    Toast.makeText(
                        this,
                        "Datos guardados",
                        Toast.LENGTH_SHORT
                    ).show()

                    txtNombre.text.clear()
                    txtEdad.text.clear()

                    mostrarDatos()

                } else {

                    Toast.makeText(
                        this,
                        "Error",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    fun mostrarDatos() {

        val cursor = db.mostrarDatos()

        var datos = ""

        while (cursor.moveToNext()) {

            datos +=
                "Nombre: ${cursor.getString(1)}\n" +
                "Edad: ${cursor.getString(2)}\n" +
                "─────────────────\n\n"
        }

        cursor.close()
        txtDatos.text = datos
    }
}

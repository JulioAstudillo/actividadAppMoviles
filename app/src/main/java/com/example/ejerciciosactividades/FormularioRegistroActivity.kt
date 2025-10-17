package com.example.ejerciciosactividades

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FormularioRegistroActivity : AppCompatActivity() {

    lateinit var edtNombre: EditText
    lateinit var edtCorreo: EditText
    lateinit var edtContrasenia: EditText
    lateinit var btnRegistrar: Button
    lateinit var preferences: SharedPreferences;


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_formulario_registro)

        var preferences = getSharedPreferences("registro", Context.MODE_PRIVATE)
        edtNombre = findViewById<EditText>(R.id.edtNombre)
        edtCorreo = findViewById<EditText>(R.id.edtCorreo)
        edtContrasenia = findViewById<EditText>(R.id.edtContrasenia)
        btnRegistrar = findViewById<Button>(R.id.btnRegistrar)
        btnRegistrar.setOnClickListener {
            // Guardar los datos en SharedPreferences
            var editor = preferences.edit()
            editor.putString("nombre", edtNombre.text.toString())
            editor.putString("correo", edtCorreo.text.toString())
            editor.putString("contrasenia", edtContrasenia.text.toString())
            editor.commit()



        }



    /*override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_formulario_registro)*/
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    fun mostrarDatos(){
        edtNombre.setText(preferences.getString("nombre", ""))
        edtCorreo.setText(preferences.getString("correo", ""))
        edtContrasenia.setText(preferences.getString("contrasenia", ""))
    }

}
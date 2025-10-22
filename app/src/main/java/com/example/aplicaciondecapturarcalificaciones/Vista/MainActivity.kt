package com.example.aplicaciondecapturarcalificaciones.vista

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.aplicaciondecapturarcalificaciones.R

class MainActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etMatricula: EditText
    private lateinit var etPromedio: EditText
    private lateinit var spCarrera: Spinner
    private lateinit var btnSiguiente: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNombre = findViewById(R.id.etNombre)
        etMatricula = findViewById(R.id.etMatricula)
        etPromedio = findViewById(R.id.etPromedio)
        spCarrera = findViewById(R.id.spCarrera)
        btnSiguiente = findViewById(R.id.btnSiguiente)

        val carreras = arrayOf("TIngeniería en TI", "Diseño Digital", "Administración")
        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, carreras)
        spCarrera.adapter = adaptador

        btnSiguiente.setOnClickListener {
            val nombre = etNombre.text.toString()
            val matricula = etMatricula.text.toString()
            val promedioTexto = etPromedio.text.toString()
            val carrera = spCarrera.selectedItem.toString()

            if (nombre.isEmpty() || matricula.isEmpty() || promedioTexto.isEmpty()) {
                Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val promedio = promedioTexto.toDoubleOrNull()
            if (promedio == null || promedio < 0 || promedio > 10) {
                Toast.makeText(this, "Ingresa un promedio válido (0 a 10)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, ResultadoActivity::class.java)
            intent.putExtra("nombre", nombre)
            intent.putExtra("matricula", matricula)
            intent.putExtra("carrera", carrera)
            intent.putExtra("promedio", promedio)
            startActivity(intent)
        }
    }
}

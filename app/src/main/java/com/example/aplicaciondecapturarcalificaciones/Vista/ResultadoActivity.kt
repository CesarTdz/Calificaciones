package com.example.aplicaciondecapturarcalificaciones.vista

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.aplicaciondecapturarcalificaciones.R
import com.example.aplicaciondecapturarcalificaciones.contract.InscripcionContract
import com.example.aplicaciondecapturarcalificaciones.modelo.Estudiante
import com.example.aplicaciondecapturarcalificaciones.presentador.InscripcionPresenter

class ResultadoActivity : AppCompatActivity(), InscripcionContract.View {

    private lateinit var tvNombre: TextView
    private lateinit var tvCarrera: TextView
    private lateinit var tvPromedio: TextView
    private lateinit var tvMontoBase: TextView
    private lateinit var tvTotal: TextView
    private lateinit var btnRegresar: Button

    private lateinit var presenter: InscripcionContract.Presenter
    private val montoBase = 1500.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        tvNombre = findViewById(R.id.tvNombre)
        tvCarrera = findViewById(R.id.tvCarrera)
        tvPromedio = findViewById(R.id.tvPromedio)
        tvMontoBase = findViewById(R.id.tvMontoBase)
        tvTotal = findViewById(R.id.tvTotal)
        btnRegresar = findViewById(R.id.btnRegresar)
        presenter = InscripcionPresenter(this)

        val nombre = intent.getStringExtra("nombre") ?: ""
        val matricula = intent.getStringExtra("matricula") ?: ""
        val carrera = intent.getStringExtra("carrera") ?: ""
        val promedio = intent.getDoubleExtra("promedio", 0.0)

        val estudiante = Estudiante(nombre, matricula, carrera, promedio)

        presenter.calcularMonto(estudiante)

        btnRegresar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    override fun mostrarResultado(estudiante: Estudiante, totalPagar: Double) {
        tvNombre.text = " ${estudiante.nombre}"
        tvCarrera.text = " ${estudiante.carrera}"
        tvPromedio.text = " ${"%.2f".format(estudiante.promedio)}"
        tvMontoBase.text = " $%.2f".format(montoBase)
        tvTotal.text = " $%.2f".format(totalPagar)
    }
}

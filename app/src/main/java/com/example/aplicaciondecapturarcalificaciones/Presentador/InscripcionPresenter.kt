package com.example.aplicaciondecapturarcalificaciones.presentador

import com.example.aplicaciondecapturarcalificaciones.contract.InscripcionContract
import com.example.aplicaciondecapturarcalificaciones.modelo.Estudiante

class InscripcionPresenter(private val view: InscripcionContract.View) : InscripcionContract.Presenter {

    private val montoBase = 1500.0

    override fun calcularMonto(estudiante: Estudiante) {
        var total = montoBase

        total -= when {
            estudiante.promedio >= 9.5 -> montoBase * 0.40
            estudiante.promedio >= 8.5 -> montoBase * 0.20
            else -> 0.0
        }

        view.mostrarResultado(estudiante, total)
    }
}

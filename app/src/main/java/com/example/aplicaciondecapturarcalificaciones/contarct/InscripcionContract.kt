package com.example.aplicaciondecapturarcalificaciones.contract

import com.example.aplicaciondecapturarcalificaciones.modelo.Estudiante

interface InscripcionContract {

    interface View {
        fun mostrarResultado(estudiante: Estudiante, totalPagar: Double)
    }

    interface Presenter {
        fun calcularMonto(estudiante: Estudiante)
    }
}

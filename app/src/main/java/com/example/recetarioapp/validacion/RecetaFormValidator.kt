package com.example.recetarioapp.validacion

object RecetaFormValidator {
    fun validarNombre(nombre: String): String? {
        return if (nombre.isBlank()) {
            "El nombre es obligatorio"
        } else { null }
    }
    fun validarTiempo(tiempo: String): String? {
        val minutos = tiempo.toIntOrNull()
        return when {
            minutos == null -> "Introduce un número válido"
            minutos <= 0 -> "El tiempo debe ser mayor que cero"
            else -> null
        }
    }

    // -1 = ninguna dificultad seleccionada
    fun validarDificultad(indice: Int): String? {
        return if (indice < 0) {
            "Elige una dificultad"
        } else { null }
    }

    // Convierte el texto a Double admitiendo coma decimal. Vacío -> null
    fun textoADouble(texto: String): Double? =
        texto.trim().replace(',', '.').toDoubleOrNull()

    fun validarMacro(texto: String): String? {
        if (texto.isBlank()) return null              // vacío = "no lo sé", es válido
        val valor = textoADouble(texto)
        return when {
            valor == null -> "Número no válido"
            valor < 0 -> "No puede ser negativo"
            else -> null
        }
    }

}


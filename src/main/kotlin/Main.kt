package org.example

import GestorPrestamos.validarUsuario


fun main() {

    println(" === BOOKSMART ===")
    println("Catalogo disponible:")
    GestorPrestamos.mostrarLibros()

    println("\nSeleccione Libros (numeros separados por coma) : ")
    val libros = readLine().toString()
    GestorPrestamos.mostrarOpcionesSeleccionadas(libros)

    while (true) {
        try {
            println("\nTipo de usuario (estudiante/docente/externo) : ")
            val tipo = readLine().toString()

            if (validarUsuario(tipo)) {
                println("\nValidando solicitud...")
                break
            } else {
                println("Por favor ingrese un tipo de usuario correcto.")
            }
        } catch (e: Exception) {
            println("Ocurrió un error al leer el tipo de usuario: ${e.message}")
        }
    }


    println("\nIngrese los días de retraso (0 si no hay): ")
    val diasRetraso = readLine()!!.toInt()

    println("=== RESUMEN DEL PRESTAMO ===")

    val subtotal  = GestorPrestamos.calcularSubtotal()
    val descuento = GestorPrestamos.calcularDescuento(subtotal)
    val multa     = GestorPrestamos.calcularMulta(diasRetraso)

    GestorPrestamos.mostrarResumen(subtotal, descuento, multa)

    println("\nEstado final: En prestamo")
    println("Tiempo estimado para retiro / activacion digital: 3 segundos.")

}
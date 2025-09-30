
import GestorPrestamos.librosSeleccionados
import GestorPrestamos.mostrarOpcionesSeleccionadas


object GestorPrestamos{

    val libro1 = LibroFisico(titulo="Estructura de Datos", autor="Goodrich", precioBase=12990.0, diasPrestados=7, referencia=false)
    val libro2 = LibroFisico(titulo="Odisea", autor="Homero", precioBase=15990.0, diasPrestados=0, referencia=true)
    val libro3 = LibroDigital(titulo="El señor de los Anillos" , autor = "J.R.R Tolkien", precioBase=20990.0, diasPrestados=10, drm =true)
    val libro4 = LibroDigital(titulo="Programación en Kotlin", autor="JetBrains", precioBase=9990.0, diasPrestados=10, drm=false)

    val catalogo = listOf(libro1, libro2, libro3, libro4)
    var librosSeleccionados = mutableListOf<Libro>()

    fun mostrarLibros(){
        var contador = 1
        for(it in GestorPrestamos.catalogo){
            println("$contador) ${it.descripcion()}")
            contador++
        }
    }

    fun mostrarOpcionesSeleccionadas(opciones: String) {
        // Dividir el string por comas
        val selecciones = opciones.split(",")

        // Mostrar cada viaje seleccionado
        selecciones.forEach { seleccion ->
            val indice = seleccion.trim().toIntOrNull()

            if (indice != null && indice in 1..GestorPrestamos.catalogo.size) {
                val viaje = GestorPrestamos.catalogo[indice - 1]
                GestorPrestamos.librosSeleccionados.add(viaje)
            } else {
                println("Opción '$seleccion' no válida")
            }
        }
        println("Usted ha seleccionado los siguientes libros:")
        for(it in GestorPrestamos.librosSeleccionados){
            println(it.descripcion())
        }
    }

    // Validación Tipo de Usuario

    var tipoUsuarioGlobal: String = ""
    var descuentoGlobal: Double = 0.0

    fun validarUsuario(tipoUsuario: String): Boolean {
        val tipo = tipoUsuario.lowercase()

        if (tipo == "estudiante") {
            tipoUsuarioGlobal = tipo
            descuentoGlobal = 0.1
            return true
        } else if (tipo == "docente") {
            tipoUsuarioGlobal = tipo
            descuentoGlobal = 0.15
            return true
        } else if (tipo == "externo") {
            tipoUsuarioGlobal = tipo
            descuentoGlobal = 0.0
            return true
        } else {
            println("Tipo de usuario no válido. Debe ser estudiante, docente o externo.")
            return false
        }
    }
//
//

    fun validarSolicitud(){
        println("\nValidando selección de libros...")

        for(libro in librosSeleccionados) {
            when(libro) {
                is LibroFisico -> {
                    if(libro.referencia) {
                        println("${libro.titulo} (Referencia) no fue seleccionado, no se puede prestar. OK")
                    }
                }
                is LibroDigital -> {
                    if(libro.drm) {
                        print("Verificación DRM para ${libro.titulo}... ")
                        Thread.sleep(3000) // demora 3 segundos para DRM=true
                        println("OK")
                    } else {
                        println("Verificación DRM para ${libro.titulo}... No requiere DRM") // DRM=false
                    }
                }
            }
        }
    }

    fun calcularSubtotal(): Double {
        return librosSeleccionados.sumOf { it.precioBase }
    }

    fun calcularDescuento(subtotal: Double): Double {
        return subtotal * descuentoGlobal
    }

    fun calcularMulta(diasRetraso: Int): Double {
        // 500 pesos por día por cada libro
        return diasRetraso * 500.0 * librosSeleccionados.size
    }

    fun mostrarResumen(subtotal: Double, descuento: Double, multa: Double) {
        val total = subtotal - descuento + multa


        println("\nLibros seleccionados:")
        for (libro in librosSeleccionados) {
            println(" - ${libro.descripcion()}")
        }

        println("\nSubtotal: $subtotal")
        println("Descuento ($tipoUsuarioGlobal): $descuento")
        println("Multa: $multa")
        println("\nTOTAL A PAGAR: $total")
    }





}
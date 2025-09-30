sealed class EstadoPrestamo
data class Pendiente (val mensaje: String) : EstadoPrestamo()
data class EnPrestamo(val mensaje: String) : EstadoPrestamo()
data class Devuelto(val mensaje: String) : EstadoPrestamo()
data class Error(val mensaje: String) : EstadoPrestamo()

fun manejarEstadoPrestamo(resultado : EstadoPrestamo){
    when(resultado){
        is Pendiente -> println("estado: ${resultado.mensaje}")
        is EnPrestamo -> println("estado: ${resultado.mensaje}")
        is Devuelto -> println("estado: ${resultado.mensaje}")
        is Error -> println("estado: ${resultado.mensaje}")
    }
}
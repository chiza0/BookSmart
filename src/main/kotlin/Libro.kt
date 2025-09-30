open class Libro(
    val titulo: String,
    val autor: String,
    val precioBase: Double,
    val TipoLibro: String,
    val diasPrestados: Int)
{
    open fun descripcion(): String {
        return "$titulo - $autor - $precioBase, $TipoLibro, $diasPrestados"
    }
}
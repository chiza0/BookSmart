class LibroFisico(
    titulo: String,
    autor: String,
    precioBase: Double,
    tipoLibro: String,
    diasPrestados: Int,
    val referencia: Boolean):

    Libro(titulo, autor, precioBase, tipoLibro, diasPrestados) {

    constructor(titulo: String, autor: String, precioBase: Double,diasPrestados: Int, referencia: Boolean):
            this(titulo, autor, precioBase, "Fisico",diasPrestados, referencia){}

    open override fun descripcion(): String {
        return "$titulo - $autor - $$precioBase - $TipoLibro - Dias prestados: $diasPrestados || Referencia : $referencia"
    }

}
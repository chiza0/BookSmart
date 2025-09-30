class LibroDigital(
    titulo: String,
    autor: String,
    precioBase: Double,
    tipoLibro: String,
    diasPrestados: Int,
    val drm: Boolean):

    Libro(titulo, autor, precioBase, tipoLibro, diasPrestados) {

    constructor(titulo: String, autor: String, precioBase: Double,diasPrestados: Int, drm: Boolean):
            this(titulo, autor, precioBase, "Digital",diasPrestados, drm){}

    open override fun descripcion(): String {
        return "$titulo - $autor - $$precioBase - $TipoLibro - $diasPrestados || DRM : $drm"
    }

}
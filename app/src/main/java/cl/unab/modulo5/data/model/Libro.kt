package cl.unab.modulo5.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Libro(
    val titulo: String,
    val categoria: String,
    val descripcion: String
) : Parcelable
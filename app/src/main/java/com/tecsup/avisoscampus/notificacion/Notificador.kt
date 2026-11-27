package com.tecsup.avisoscampus.notificacion
import android.content.Context
import com.tecsup.avisoscampus.model.Aviso
object Notificador {
 const val CANAL = "avisos"
 fun crearCanal(context: Context) { /* TODO Paso 1 */ }
 fun tienePermiso(context: Context): Boolean = false // TODO Paso 2
 fun mostrar(context: Context, aviso: Aviso): Boolean = false // TODO Paso 3
}

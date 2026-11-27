package com.tecsup.avisoscampus.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tecsup.avisoscampus.data.AvisosRepository
import com.tecsup.avisoscampus.model.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import kotlinx.coroutines.Job

class AvisosViewModel(
 private val repo: AvisosRepository
) : ViewModel() {

 val avisos: StateFlow<List<Aviso>> = repo.avisos

 private val _eventos = MutableSharedFlow<Aviso>()
 val eventos = _eventos.asSharedFlow()

 private val _permiso =
  MutableStateFlow<PermisoUi>(PermisoUi.SinPedir)

 val permiso = _permiso.asStateFlow()

 private val _mensaje = MutableStateFlow<String?>(null)
 val mensaje = _mensaje.asStateFlow()

 private var trabajo: Job? = null

 private val _faltan = MutableStateFlow<Int?>(null)
 val faltan: StateFlow<Int?> = _faltan.asStateFlow()

 private val _escuchandoAvion = MutableStateFlow(false)
 val escuchandoAvion: StateFlow<Boolean> =
  _escuchandoAvion.asStateFlow()

 fun permisoRespondido(concedido: Boolean) {
  _permiso.value = if (concedido) {
   PermisoUi.Concedido
  } else {
   PermisoUi.Denegado
  }
 }

 fun avisarAhora() {
  viewModelScope.launch {

   val aviso = repo.registrar(
    titulo = "Tarea lista",
    texto = "Tu entrega fue registrada",
    origen = Origen.BOTON
   )

   _eventos.emit(aviso)
  }
 }

 fun recordarEn(segundos: Int = 10) {

  if (trabajo?.isActive == true) return

  trabajo = viewModelScope.launch {
   try {

    for (i in segundos downTo 1) {
     _faltan.value = i
     delay(1000)
    }

    val aviso = repo.registrar(
     titulo = "Recordatorio",
     texto = "Revisa tu laboratorio pendiente",
     origen = Origen.RECORDATORIO
    )

    _eventos.emit(aviso)

   } finally {
    _faltan.value = null
   }
  }
 }

 fun cancelarRecordatorio() {
  trabajo?.cancel()
 }

 fun cambiarEscucha(valor: Boolean) {
  _escuchandoAvion.value = valor
 }

 fun alCambiarModoAvion(activo: Boolean) {

  if (!_escuchandoAvion.value) return

  viewModelScope.launch {

   val aviso = repo.registrar(
    titulo = "Modo avión",
    texto = if (activo) {
     "Activado"
    } else {
     "Desactivado"
    },
    origen = Origen.MODO_AVION
   )

   _eventos.emit(aviso)
  }
 }

 // TODO Paso 8: noSePudoMostrar
}
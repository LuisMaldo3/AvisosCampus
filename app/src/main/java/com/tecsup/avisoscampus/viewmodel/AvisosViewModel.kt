package com.tecsup.avisoscampus.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tecsup.avisoscampus.data.AvisosRepository
import com.tecsup.avisoscampus.model.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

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

 // TODO Paso 5: recordatorio y cancelación
 // TODO Paso 6: receptor del modo avión
 // TODO Paso 8: noSePudoMostrar
}
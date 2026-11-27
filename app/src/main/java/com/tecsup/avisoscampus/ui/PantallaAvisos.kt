package com.tecsup.avisoscampus.ui

import android.Manifest
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.tecsup.avisoscampus.model.PermisoUi
import com.tecsup.avisoscampus.notificacion.Notificador
import com.tecsup.avisoscampus.receiver.ModoAvionReceiver
import com.tecsup.avisoscampus.viewmodel.AvisosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAvisos(vm: AvisosViewModel) {

 val contexto = LocalContext.current
 val permiso by vm.permiso.collectAsState()
 val faltan by vm.faltan.collectAsState()
 val escuchando by vm.escuchandoAvion.collectAsState()

 val lanzador = rememberLauncherForActivityResult(
  ActivityResultContracts.RequestPermission()
 ) { concedido ->
  vm.permisoRespondido(concedido)
 }

 LaunchedEffect(Unit) {
  if (Notificador.tienePermiso(contexto)) {
   vm.permisoRespondido(true)
  }
 }

 LaunchedEffect(Unit) {
  vm.eventos.collect { aviso ->
   val mostrado = Notificador.mostrar(contexto, aviso)
   // TODO Paso 8
  }
 }

 DisposableEffect(escuchando) {

  if (escuchando) {

   val receptor = ModoAvionReceiver { activo ->
    vm.alCambiarModoAvion(activo)
   }

   ContextCompat.registerReceiver(
    contexto,
    receptor,
    IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED),
    ContextCompat.RECEIVER_NOT_EXPORTED
   )

   onDispose {
    contexto.unregisterReceiver(receptor)
   }

  } else {
   onDispose { }
  }
 }

 val estado = when (permiso) {
  PermisoUi.SinPedir -> "Sin pedir"
  PermisoUi.Concedido -> "Permitido"
  PermisoUi.Denegado -> "Denegado"
 }

 val colorEstado = when (permiso) {
  PermisoUi.SinPedir -> Color.Gray
  PermisoUi.Concedido -> Color(0xFF2E7D32)
  PermisoUi.Denegado -> Color(0xFFC62828)
 }

 Scaffold(
  topBar = {
   TopAppBar(
    title = { Text("AvisosCampus") },
    colors = TopAppBarDefaults.topAppBarColors(
     containerColor = MaterialTheme.colorScheme.primary,
     titleContentColor = MaterialTheme.colorScheme.onPrimary
    )
   )
  }
 ) { padding ->

  Column(
   modifier = Modifier
    .padding(padding)
    .fillMaxSize()
    .verticalScroll(rememberScrollState())
    .padding(16.dp),
   verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {

   Tarjeta("Permiso de notificaciones") {

    Text(
     text = "Estado: $estado",
     color = colorEstado
    )

    Button(
     onClick = {
      if (Build.VERSION.SDK_INT >= 33) {
       lanzador.launch(
        Manifest.permission.POST_NOTIFICATIONS
       )
      } else {
       vm.permisoRespondido(true)
      }
     }
    ) {
     Text("Permitir notificaciones")
    }
   }

   Tarjeta("Avisos") {

    Button(
     onClick = { vm.avisarAhora() }
    ) {
     Text("Mostrar aviso")
    }
   }

   Tarjeta("Recordatorio") {

    Row(
     horizontalArrangement =
      Arrangement.spacedBy(8.dp)
    ) {

     Button(
      onClick = { vm.recordarEn(10) },
      enabled = faltan == null
     ) {
      Text("Recordar en 10 s")
     }

     OutlinedButton(
      onClick = {
       vm.cancelarRecordatorio()
      },
      enabled = faltan != null
     ) {
      Text("Cancelar")
     }
    }

    faltan?.let { segundos ->
     Text(
      text = "Faltan $segundos s",
      color = MaterialTheme.colorScheme.primary,
      style = MaterialTheme.typography.titleMedium
     )
    }
   }

   Tarjeta("Receptor de anuncios") {

    Row(
     horizontalArrangement =
      Arrangement.SpaceBetween,
     verticalAlignment = Alignment.CenterVertically,
     modifier = Modifier.fillMaxWidth()
    ) {

     Text("Escuchar el modo avión")

     Switch(
      checked = escuchando,
      onCheckedChange = {
       vm.cambiarEscucha(it)
      }
     )
    }
   }

   Tarjeta("Historial") {
    Text("Sin avisos todavía")
    // TODO Paso 7
   }
  }
 }
}

@Composable
fun Tarjeta(
 titulo: String,
 contenido: @Composable ColumnScope.() -> Unit
) {
 Card(
  modifier = Modifier.fillMaxWidth(),
  colors = CardDefaults.cardColors(
   containerColor = MaterialTheme.colorScheme.surface
  ),
  elevation = CardDefaults.cardElevation(
   defaultElevation = 2.dp
  )
 ) {
  Column(
   modifier = Modifier.padding(16.dp),
   verticalArrangement = Arrangement.spacedBy(8.dp)
  ) {

   Text(
    text = titulo,
    style = MaterialTheme.typography.titleMedium,
    color = MaterialTheme.colorScheme.primary
   )

   contenido()
  }
 }
}
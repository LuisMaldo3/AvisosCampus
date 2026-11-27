package com.tecsup.avisoscampus.ui

import android.Manifest
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.tecsup.avisoscampus.model.PermisoUi
import com.tecsup.avisoscampus.notificacion.Notificador
import com.tecsup.avisoscampus.receiver.ModoAvionReceiver
import com.tecsup.avisoscampus.viewmodel.AvisosViewModel

private val Azul = Color(0xFF196B99)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAvisos(vm: AvisosViewModel) {

 val contexto = LocalContext.current

 val permiso by vm.permiso.collectAsState()
 val faltan by vm.faltan.collectAsState()
 val escuchando by vm.escuchandoAvion.collectAsState()
 val avisos by vm.avisos.collectAsState()
 val mensaje by vm.mensaje.collectAsState()

 val lanzador = rememberLauncherForActivityResult(
  ActivityResultContracts.RequestPermission()
 ) {
  vm.permisoRespondido(
   Notificador.tienePermiso(contexto)
  )
 }

 val lanzadorAjustes = rememberLauncherForActivityResult(
  ActivityResultContracts.StartActivityForResult()
 ) {
  vm.permisoRespondido(
   Notificador.tienePermiso(contexto)
  )
 }

 fun abrirAjustes() {

  val intent = Intent(
   Settings.ACTION_APP_NOTIFICATION_SETTINGS
  ).apply {
   putExtra(
    Settings.EXTRA_APP_PACKAGE,
    contexto.packageName
   )
  }

  lanzadorAjustes.launch(intent)
 }

 LaunchedEffect(Unit) {

  if (Notificador.tienePermiso(contexto)) {
   vm.permisoRespondido(true)
  }
 }

 LaunchedEffect(Unit) {

  vm.eventos.collect { aviso ->

   val mostrado = Notificador.mostrar(
    contexto,
    aviso
   )

   if (!mostrado) {
    vm.noSePudoMostrar()
   }
  }
 }

 DisposableEffect(escuchando, contexto) {

  if (escuchando) {

   val receptor = ModoAvionReceiver { activo ->
    vm.alCambiarModoAvion(activo)
   }

   ContextCompat.registerReceiver(
    contexto,
    receptor,
    IntentFilter(
     Intent.ACTION_AIRPLANE_MODE_CHANGED
    ),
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
  containerColor = Color(0xFFF9F8FC),
  topBar = {

   TopAppBar(
    title = {
     Text(
      text = "AvisosCampus",
      fontWeight = FontWeight.Bold
     )
    },
    colors = TopAppBarDefaults.topAppBarColors(
     containerColor = Azul,
     titleContentColor = Color.White
    )
   )
  }
 ) { padding ->

  Column(
   modifier = Modifier
    .padding(padding)
    .fillMaxSize()
    .verticalScroll(rememberScrollState())
    .padding(12.dp),
   verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {

   Tarjeta("Permiso de notificaciones") {

    Row(
     modifier = Modifier.fillMaxWidth(),
     horizontalArrangement = Arrangement.Center,
     verticalAlignment = Alignment.CenterVertically
    ) {

     Text("Estado:")

     Spacer(Modifier.width(8.dp))

     Surface(
      color = colorEstado.copy(alpha = 0.12f),
      shape = RoundedCornerShape(8.dp)
     ) {

      Text(
       text = estado,
       color = colorEstado,
       fontWeight = FontWeight.Bold,
       modifier = Modifier.padding(
        horizontal = 10.dp,
        vertical = 4.dp
       )
      )
     }
    }

    Button(
     modifier = Modifier.align(
      Alignment.CenterHorizontally
     ),
     colors = ButtonDefaults.buttonColors(
      containerColor = Azul
     ),
     onClick = {

      if (
       Notificador.tienePermiso(contexto)
      ) {

       vm.permisoRespondido(true)

      } else if (
       Build.VERSION.SDK_INT >= 33
      ) {

       lanzador.launch(
        Manifest.permission.POST_NOTIFICATIONS
       )

      } else {

       vm.permisoRespondido(false)
       abrirAjustes()
      }
     }
    ) {
     Text("Permitir notificaciones")
    }

    OutlinedButton(
     modifier = Modifier.align(
      Alignment.CenterHorizontally
     ),
     onClick = {
      abrirAjustes()
     }
    ) {
     Text(
      text = "Abrir ajustes",
      color = Azul
     )
    }
   }

   mensaje?.let { texto ->

    Card(
     modifier = Modifier.fillMaxWidth(),
     colors = CardDefaults.cardColors(
      containerColor = Color(0xFFFCE4E4)
     )
    ) {

     Text(
      text = texto,
      color = Color(0xFFB71C1C),
      modifier = Modifier.padding(16.dp),
      fontSize = 13.sp
     )
    }
   }

   Tarjeta("Avisos") {

    Button(
     modifier = Modifier.align(
      Alignment.CenterHorizontally
     ),
     colors = ButtonDefaults.buttonColors(
      containerColor = Azul
     ),
     onClick = {
      vm.avisarAhora()
     }
    ) {
     Text("Mostrar aviso")
    }
   }

   Tarjeta("Recordatorio") {

    Row(
     modifier = Modifier.fillMaxWidth(),
     horizontalArrangement = Arrangement.Center,
     verticalAlignment = Alignment.CenterVertically
    ) {

     Button(
      onClick = {
       vm.recordarEn(10)
      },
      enabled = faltan == null,
      colors = ButtonDefaults.buttonColors(
       containerColor = Azul
      )
     ) {
      Text("Recordar en 10 s")
     }

     Spacer(Modifier.width(8.dp))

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
      modifier = Modifier.align(
       Alignment.CenterHorizontally
      ),
      color = Azul,
      fontWeight = FontWeight.Bold
     )
    }
   }

   Tarjeta("Receptor de anuncios") {

    Row(
     modifier = Modifier.fillMaxWidth(),
     verticalAlignment = Alignment.CenterVertically
    ) {

     Column(
      modifier = Modifier.weight(1f)
     ) {

      Text(
       text = "Escuchar el modo avión",
       fontWeight = FontWeight.Medium
      )

      Text(
       text = "Avisa al activar o desactivar el modo avión del celular.",
       color = Color.Gray,
       fontSize = 11.sp
      )
     }

     Switch(
      checked = escuchando,
      onCheckedChange = {
       vm.cambiarEscucha(it)
      },
      colors = SwitchDefaults.colors(
       checkedTrackColor = Azul
      )
     )
    }
   }

   HistorialAvisos(avisos = avisos)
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
  shape = RoundedCornerShape(12.dp),
  colors = CardDefaults.cardColors(
   containerColor = Color.White,
   contentColor = Color(0xFF202124)
  ),
  elevation = CardDefaults.cardElevation(
   defaultElevation = 2.dp
  )
 ) {

  Column(
   modifier = Modifier.padding(12.dp),
   verticalArrangement = Arrangement.spacedBy(8.dp)
  ) {

   Text(
    text = titulo,
    color = Azul,
    fontWeight = FontWeight.Bold,
    fontSize = 15.sp
   )

   contenido()
  }
 }
}
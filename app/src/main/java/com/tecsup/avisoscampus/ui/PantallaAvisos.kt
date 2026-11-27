package com.tecsup.avisoscampus.ui

import android.Manifest
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.tecsup.avisoscampus.model.PermisoUi
import com.tecsup.avisoscampus.notificacion.Notificador
import com.tecsup.avisoscampus.receiver.CargadorReceiver
import com.tecsup.avisoscampus.receiver.ModoAvionReceiver
import com.tecsup.avisoscampus.viewmodel.AvisosViewModel

private val NavyPrimary = Color(0xFF0F2C59)
private val TurquoiseAccent = Color(0xFF00B4D8)
private val SuccessGreen = Color(0xFF2E7D32)
private val ErrorRed = Color(0xFFC62828)
private val WarningOrange = Color(0xFFE65100)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAvisos(vm: AvisosViewModel) {
 val contexto = LocalContext.current

 val permiso by vm.permiso.collectAsState()
 val faltan by vm.faltan.collectAsState()
 val escuchando by vm.escuchandoAvion.collectAsState()
 val escuchandoCargador by vm.escuchandoCargador.collectAsState()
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
  val intent = Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
   putExtra(Settings.EXTRA_APP_PACKAGE, contexto.packageName)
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
   val mostrado = Notificador.mostrar(contexto, aviso)
   if (!mostrado) {
    vm.noSePudoMostrar()
   }
  }
 }

 // RECEPTOR DEL MODO AVIÓN
 DisposableEffect(escuchando, contexto) {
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

 // RECEPTOR DEL CARGADOR
 DisposableEffect(escuchandoCargador, contexto) {
  if (escuchandoCargador) {
   val receptor = CargadorReceiver { conectado ->
    vm.alCambiarCargador(conectado)
   }
   val filtro = IntentFilter().apply {
    addAction(Intent.ACTION_POWER_CONNECTED)
    addAction(Intent.ACTION_POWER_DISCONNECTED)
   }
   ContextCompat.registerReceiver(
    contexto,
    receptor,
    filtro,
    ContextCompat.RECEIVER_NOT_EXPORTED
   )
   onDispose {
    contexto.unregisterReceiver(receptor)
   }
  } else {
   onDispose { }
  }
 }

 val (estadoTexto, colorEstado, iconEstado) = when (permiso) {
  PermisoUi.SinPedir -> Triple("Sin solicitar", WarningOrange, Icons.Default.Info)
  PermisoUi.Concedido -> Triple("Concedido", SuccessGreen, Icons.Default.CheckCircle)
  PermisoUi.Denegado -> Triple("Denegado", ErrorRed, Icons.Default.Cancel)
 }

 Scaffold(
  containerColor = Color(0xFFF4F7FC),
  topBar = {
   TopAppBar(
    title = {
     Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp)
     ) {
      Box(
       modifier = Modifier
        .size(36.dp)
        .clip(CircleShape)
        .background(Color.White.copy(alpha = 0.15f)),
       contentAlignment = Alignment.Center
      ) {
       Icon(
        imageVector = Icons.Default.NotificationsActive,
        contentDescription = null,
        tint = Color.White,
        modifier = Modifier.size(20.dp)
       )
      }
      Column {
       Text(
        text = "AvisosCampus",
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        color = Color.White
       )
       Text(
        text = "Centro de Alertas y Automatización",
        fontSize = 11.sp,
        color = Color.White.copy(alpha = 0.8f)
       )
      }
     }
    },
    actions = {
     // Status badge on TopBar
     Surface(
      color = colorEstado.copy(alpha = 0.2f),
      shape = RoundedCornerShape(20.dp),
      border = BorderStroke(1.dp, colorEstado.copy(alpha = 0.5f)),
      modifier = Modifier.padding(end = 12.dp)
     ) {
      Row(
       modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
       verticalAlignment = Alignment.CenterVertically,
       horizontalArrangement = Arrangement.spacedBy(6.dp)
      ) {
       Box(
        modifier = Modifier
         .size(8.dp)
         .clip(CircleShape)
         .background(colorEstado)
       )
       Text(
        text = estadoTexto,
        color = Color.White,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold
       )
      }
     }
    },
    colors = TopAppBarDefaults.topAppBarColors(
     containerColor = NavyPrimary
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
   verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {

   // 1. NOTIFICATION PERMISSION CARD
   CardSeccion(
    titulo = "Permisos del Sistema",
    icono = Icons.Default.Security,
    colorIcono = NavyPrimary
   ) {
    Row(
     modifier = Modifier.fillMaxWidth(),
     horizontalArrangement = Arrangement.SpaceBetween,
     verticalAlignment = Alignment.CenterVertically
    ) {
     Column(modifier = Modifier.weight(1f)) {
      Text(
       text = "Estado de notificaciones",
       fontWeight = FontWeight.Bold,
       fontSize = 14.sp,
       color = Color(0xFF1A1C1E)
      )
      Text(
       text = "Necesario para recibir avisos y alertas académicas.",
       fontSize = 12.sp,
       color = Color(0xFF555555)
      )
     }

     Surface(
      color = colorEstado.copy(alpha = 0.12f),
      shape = RoundedCornerShape(8.dp)
     ) {
      Row(
       modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
       verticalAlignment = Alignment.CenterVertically,
       horizontalArrangement = Arrangement.spacedBy(4.dp)
      ) {
       Icon(
        imageVector = iconEstado,
        contentDescription = null,
        tint = colorEstado,
        modifier = Modifier.size(14.dp)
       )
       Text(
        text = estadoTexto,
        color = colorEstado,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp
       )
      }
     }
    }

    Spacer(Modifier.height(4.dp))

    Row(
     modifier = Modifier.fillMaxWidth(),
     horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
     Button(
      modifier = Modifier.weight(1f),
      colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary),
      shape = RoundedCornerShape(10.dp),
      onClick = {
       if (Notificador.tienePermiso(contexto)) {
        vm.permisoRespondido(true)
       } else if (Build.VERSION.SDK_INT >= 33) {
        lanzador.launch(Manifest.permission.POST_NOTIFICATIONS)
       } else {
        vm.permisoRespondido(false)
        abrirAjustes()
       }
      }
     ) {
      Icon(
       imageVector = Icons.Default.Notifications,
       contentDescription = null,
       modifier = Modifier.size(16.dp)
      )
      Spacer(Modifier.width(6.dp))
      Text("Permitir", fontWeight = FontWeight.Bold)
     }

     OutlinedButton(
      modifier = Modifier.weight(1f),
      shape = RoundedCornerShape(10.dp),
      border = BorderStroke(1.dp, NavyPrimary),
      onClick = { abrirAjustes() }
     ) {
      Icon(
       imageVector = Icons.Default.Settings,
       contentDescription = null,
       tint = NavyPrimary,
       modifier = Modifier.size(16.dp)
      )
      Spacer(Modifier.width(6.dp))
      Text(text = "Ajustes", color = NavyPrimary, fontWeight = FontWeight.Bold)
     }
    }
   }

   // ERROR MESSAGE BANNER
   AnimatedVisibility(
    visible = mensaje != null,
    enter = fadeIn(),
    exit = fadeOut()
   ) {
    mensaje?.let { texto ->
     Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp),
      colors = CardDefaults.cardColors(containerColor = Color(0xFFFEE2E2)),
      border = BorderStroke(1.dp, ErrorRed.copy(alpha = 0.3f))
     ) {
      Row(
       modifier = Modifier.padding(14.dp),
       horizontalArrangement = Arrangement.spacedBy(12.dp),
       verticalAlignment = Alignment.CenterVertically
      ) {
       Icon(
        imageVector = Icons.Default.Warning,
        contentDescription = null,
        tint = ErrorRed,
        modifier = Modifier.size(24.dp)
       )
       Text(
        text = texto,
        color = Color(0xFF991B1B),
        fontSize = 13.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier.weight(1f)
       )
      }
     }
    }
   }

   // 2. QUICK NOTICES CARD
   CardSeccion(
    titulo = "Avisos Rápidos",
    icono = Icons.Default.Campaign,
    colorIcono = TurquoiseAccent
   ) {
    Row(
     modifier = Modifier.fillMaxWidth(),
     horizontalArrangement = Arrangement.SpaceBetween,
     verticalAlignment = Alignment.CenterVertically
    ) {
     Column(modifier = Modifier.weight(1f)) {
      Text(
       text = "Envío de notificación inmediata",
       fontWeight = FontWeight.Bold,
       fontSize = 14.sp,
       color = Color(0xFF1A1C1E)
      )
      Text(
       text = "Simula una entrega de tarea registrada.",
       fontSize = 12.sp,
       color = Color(0xFF555555)
      )
     }

     Button(
      colors = ButtonDefaults.buttonColors(containerColor = TurquoiseAccent),
      shape = RoundedCornerShape(10.dp),
      onClick = { vm.avisarAhora() }
     ) {
      Icon(
       imageVector = Icons.Default.Send,
       contentDescription = null,
       tint = Color.White,
       modifier = Modifier.size(16.dp)
      )
      Spacer(Modifier.width(6.dp))
      Text("Avisar", color = Color.White, fontWeight = FontWeight.Bold)
     }
    }
   }

   // 3. REMINDER CARD WITH ANIMATED COUNTDOWN
   CardSeccion(
    titulo = "Recordatorio Inteligente",
    icono = Icons.Default.Timer,
    colorIcono = WarningOrange
   ) {
    Row(
     modifier = Modifier.fillMaxWidth(),
     horizontalArrangement = Arrangement.SpaceBetween,
     verticalAlignment = Alignment.CenterVertically
    ) {
     Column(modifier = Modifier.weight(1f)) {
      Text(
       text = "Alerta de laboratorio pendiente",
       fontWeight = FontWeight.Bold,
       fontSize = 14.sp,
       color = Color(0xFF1A1C1E)
      )
      Text(
       text = "Programa una notificación urgente en 10 segundos.",
       fontSize = 12.sp,
       color = Color(0xFF555555)
      )
     }

     if (faltan == null) {
      Button(
       colors = ButtonDefaults.buttonColors(containerColor = WarningOrange),
       shape = RoundedCornerShape(10.dp),
       onClick = { vm.recordarEn(10) }
      ) {
       Icon(
        imageVector = Icons.Default.PlayArrow,
        contentDescription = null,
        tint = Color.White,
        modifier = Modifier.size(16.dp)
       )
       Spacer(Modifier.width(4.dp))
       Text("10s", color = Color.White, fontWeight = FontWeight.Bold)
      }
     } else {
      OutlinedButton(
       colors = ButtonDefaults.outlinedButtonColors(contentColor = ErrorRed),
       shape = RoundedCornerShape(10.dp),
       border = BorderStroke(1.dp, ErrorRed),
       onClick = { vm.cancelarRecordatorio() }
      ) {
       Icon(
        imageVector = Icons.Default.Stop,
        contentDescription = null,
        modifier = Modifier.size(16.dp)
       )
       Spacer(Modifier.width(4.dp))
       Text("Cancelar", fontWeight = FontWeight.Bold)
      }
     }
    }

    // Animated Countdown Indicator
    AnimatedVisibility(visible = faltan != null) {
     faltan?.let { segundos ->
      Surface(
       modifier = Modifier.fillMaxWidth(),
       color = Color(0xFFFFF7ED),
       shape = RoundedCornerShape(12.dp),
       border = BorderStroke(1.dp, WarningOrange.copy(alpha = 0.3f))
      ) {
       Row(
        modifier = Modifier.padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
       ) {
        Box(
         contentAlignment = Alignment.Center,
         modifier = Modifier.size(44.dp)
        ) {
         CircularProgressIndicator(
          progress = { segundos / 10f },
          modifier = Modifier.fillMaxSize(),
          color = WarningOrange,
          trackColor = WarningOrange.copy(alpha = 0.2f),
          strokeWidth = 4.dp
         )
         Text(
          text = "$segundos",
          fontWeight = FontWeight.Bold,
          fontSize = 13.sp,
          color = WarningOrange
         )
        }

        Column(modifier = Modifier.weight(1f)) {
         Text(
          text = "Recordatorio en curso...",
          fontWeight = FontWeight.Bold,
          fontSize = 13.sp,
          color = WarningOrange
         )
         Text(
          text = "La notificación urgente se disparará al finalizar la cuenta regresiva.",
          fontSize = 11.sp,
          color = Color(0xFF7C2D12)
         )
        }
       }
      }
     }
    }
   }

   // 4. AUTOMATION & RECEIVERS SECTION
   CardSeccion(
    titulo = "Receptores del Sistema",
    icono = Icons.Default.SettingsInputAntenna,
    colorIcono = Color(0xFF7952B3)
   ) {
    // Airplane Mode Switch
    Row(
     modifier = Modifier.fillMaxWidth(),
     verticalAlignment = Alignment.CenterVertically,
     horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
     Box(
      modifier = Modifier
       .size(38.dp)
       .clip(CircleShape)
       .background(Color(0xFF7952B3).copy(alpha = 0.12f)),
      contentAlignment = Alignment.Center
     ) {
      Icon(
       imageVector = Icons.Default.AirplanemodeActive,
       contentDescription = null,
       tint = Color(0xFF7952B3),
       modifier = Modifier.size(20.dp)
      )
     }

     Column(modifier = Modifier.weight(1f)) {
      Row(
       verticalAlignment = Alignment.CenterVertically,
       horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
       Text(
        text = "Modo Avión",
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        color = Color(0xFF1A1C1E)
       )
       Surface(
        color = if (escuchando) SuccessGreen.copy(alpha = 0.15f) else Color.Gray.copy(alpha = 0.15f),
        shape = RoundedCornerShape(6.dp)
       ) {
        Text(
         text = if (escuchando) "Activo" else "Inactivo",
         color = if (escuchando) SuccessGreen else Color.Gray,
         fontSize = 10.sp,
         fontWeight = FontWeight.Bold,
         modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
       }
      }
      Text(
       text = "Avisa automáticamente al activar o desactivar.",
       fontSize = 11.sp,
       color = Color(0xFF555555)
      )
     }

     Switch(
      checked = escuchando,
      onCheckedChange = { vm.cambiarEscucha(it) },
      colors = SwitchDefaults.colors(
       checkedThumbColor = Color.White,
       checkedTrackColor = Color(0xFF7952B3)
      )
     )
    }

    HorizontalDivider(color = Color(0xFFE2E8F0), thickness = 1.dp)

    // Charger Switch
    Row(
     modifier = Modifier.fillMaxWidth(),
     verticalAlignment = Alignment.CenterVertically,
     horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
     Box(
      modifier = Modifier
       .size(38.dp)
       .clip(CircleShape)
       .background(SuccessGreen.copy(alpha = 0.12f)),
      contentAlignment = Alignment.Center
     ) {
      Icon(
       imageVector = Icons.Default.BatteryChargingFull,
       contentDescription = null,
       tint = SuccessGreen,
       modifier = Modifier.size(20.dp)
      )
     }

     Column(modifier = Modifier.weight(1f)) {
      Row(
       verticalAlignment = Alignment.CenterVertically,
       horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
       Text(
        text = "Cargador Físico",
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        color = Color(0xFF1A1C1E)
       )
       Surface(
        color = if (escuchandoCargador) SuccessGreen.copy(alpha = 0.15f) else Color.Gray.copy(alpha = 0.15f),
        shape = RoundedCornerShape(6.dp)
       ) {
        Text(
         text = if (escuchandoCargador) "Activo" else "Inactivo",
         color = if (escuchandoCargador) SuccessGreen else Color.Gray,
         fontSize = 10.sp,
         fontWeight = FontWeight.Bold,
         modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
       }
      }
      Text(
       text = "Detecta conexión y desconexión de energía.",
       fontSize = 11.sp,
       color = Color(0xFF555555)
      )
     }

     Switch(
      checked = escuchandoCargador,
      onCheckedChange = { vm.cambiarEscuchaCargador(it) },
      colors = SwitchDefaults.colors(
       checkedThumbColor = Color.White,
       checkedTrackColor = SuccessGreen
      )
     )
    }
   }

   // 5. HISTORY SECTION
   HistorialAvisos(avisos = avisos)

   Spacer(Modifier.height(16.dp))
  }
 }
}

@Composable
fun CardSeccion(
 titulo: String,
 icono: ImageVector,
 colorIcono: Color,
 contenido: @Composable ColumnScope.() -> Unit
) {
 Card(
  modifier = Modifier.fillMaxWidth(),
  shape = RoundedCornerShape(16.dp),
  colors = CardDefaults.cardColors(
   containerColor = Color.White,
   contentColor = Color(0xFF1A1C1E)
  ),
  elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
 ) {
  Column(
   modifier = Modifier
    .fillMaxWidth()
    .padding(16.dp),
   verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
   Row(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalAlignment = Alignment.CenterVertically
   ) {
    Icon(
     imageVector = icono,
     contentDescription = null,
     tint = colorIcono,
     modifier = Modifier.size(22.dp)
    )
    Text(
     text = titulo,
     color = colorIcono,
     fontWeight = FontWeight.Bold,
     fontSize = 16.sp
    )
   }

   contenido()
  }
 }
}

package com.tecsup.avisoscampus.ui
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.tecsup.avisoscampus.notificacion.Notificador
import com.tecsup.avisoscampus.viewmodel.AvisosViewModel
@OptIn(ExperimentalMaterial3Api::class)
@Composable fun PantallaAvisos(vm: AvisosViewModel) {
 val contexto = LocalContext.current
 LaunchedEffect(Unit) {
  vm.eventos.collect { aviso ->
   val mostrado = Notificador.mostrar(contexto, aviso)
   // TODO Paso 8: avisar si no se mostró
  }
 }
 Scaffold(topBar = { TopAppBar(title = { Text("AvisosCampus") }, colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = MaterialTheme.colorScheme.onPrimary)) }) { padding ->
  Column(Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
   Tarjeta("Permiso de notificaciones") {
    Text("Estado: Sin pedir")
    Button(onClick = { /* TODO Paso 2 */ }) { Text("Permitir notificaciones") }
   }
   Tarjeta("Avisos") { Button(onClick = { /* TODO Paso 3 */ }) { Text("Mostrar aviso") } }
   Tarjeta("Recordatorio") { Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
    Button(onClick = { /* TODO Paso 5 */ }) { Text("Recordar en 10 s") }
    OutlinedButton(onClick = {}, enabled = false) { Text("Cancelar") }
   } }
   Tarjeta("Receptor de anuncios") { Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
    Text("Escuchar el modo avión"); Switch(checked = false, onCheckedChange = { /* TODO Paso 6 */ })
   } }
   Tarjeta("Historial") { Text("Sin avisos todavía") /* TODO Paso 7 */ }
  }
 }
}
@Composable fun Tarjeta(titulo: String, contenido: @Composable ColumnScope.() -> Unit) {
 Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
  Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
   Text(titulo, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
   contenido()
  }
 }
}

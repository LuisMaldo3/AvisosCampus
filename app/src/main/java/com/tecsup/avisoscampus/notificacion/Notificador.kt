package com.tecsup.avisoscampus.notificacion

import android.Manifest
import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.tecsup.avisoscampus.MainActivity
import com.tecsup.avisoscampus.R
import com.tecsup.avisoscampus.model.Aviso
import com.tecsup.avisoscampus.model.Origen

object Notificador {

 const val CANAL = "avisos"
 const val CANAL_URGENTE = "urgentes"

 fun crearCanal(context: Context) {

  if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

   val canalNormal = NotificationChannel(
    CANAL,
    "Avisos",
    NotificationManager.IMPORTANCE_DEFAULT
   ).apply {
    description = "Notificaciones normales"
   }

   val canalUrgente = NotificationChannel(
    CANAL_URGENTE,
    "Urgentes",
    NotificationManager.IMPORTANCE_HIGH
   ).apply {
    description = "Recordatorios importantes"
    enableVibration(true)
   }

   val manager = context.getSystemService(
    NotificationManager::class.java
   )

   manager.createNotificationChannels(
    listOf(canalNormal, canalUrgente)
   )
  }
 }

 fun tienePermiso(context: Context): Boolean {

  val habilitadas = NotificationManagerCompat
   .from(context)
   .areNotificationsEnabled()

  if (Build.VERSION.SDK_INT < 33) {
   return habilitadas
  }

  return habilitadas &&
          ContextCompat.checkSelfPermission(
           context,
           Manifest.permission.POST_NOTIFICATIONS
          ) == PackageManager.PERMISSION_GRANTED
 }

 @SuppressLint("MissingPermission")
 fun mostrar(context: Context, aviso: Aviso): Boolean {

  if (!tienePermiso(context)) {
   return false
  }

  val esUrgente =
   aviso.origen == Origen.RECORDATORIO

  val canal = if (esUrgente) {
   CANAL_URGENTE
  } else {
   CANAL
  }

  val prioridad = if (esUrgente) {
   NotificationCompat.PRIORITY_HIGH
  } else {
   NotificationCompat.PRIORITY_DEFAULT
  }

  val textoCompleto = when (aviso.origen) {

   Origen.BOTON ->
    "${aviso.texto}. Puedes consultar el historial de AvisosCampus."

   Origen.RECORDATORIO ->
    "${aviso.texto}. Recuerda completar tus actividades académicas y verificar tus entregas pendientes."

   Origen.MODO_AVION ->
    "${aviso.texto}. Este evento fue registrado en el historial de AvisosCampus."

   Origen.CARGADOR ->
    "${aviso.texto}. Se detectó un cambio en la conexión de alimentación del dispositivo."
  }

  val intent = Intent(
   context,
   MainActivity::class.java
  )

  val pendiente = PendingIntent.getActivity(
   context,
   0,
   intent,
   PendingIntent.FLAG_IMMUTABLE
  )

  val notificacion = NotificationCompat.Builder(
   context,
   canal
  )
   .setSmallIcon(R.drawable.ic_notificacion)
   .setContentTitle(aviso.titulo)
   .setContentText(aviso.texto)
   .setPriority(prioridad)
   .setStyle(
    NotificationCompat.BigTextStyle()
     .bigText(textoCompleto)
     .setBigContentTitle(aviso.titulo)
     .setSummaryText("AvisosCampus")
   )
   .setContentIntent(pendiente)
   .setAutoCancel(true)
   .build()

  return try {

   NotificationManagerCompat.from(context)
    .notify(aviso.id, notificacion)

   true

  } catch (e: SecurityException) {
   false
  }
 }
}
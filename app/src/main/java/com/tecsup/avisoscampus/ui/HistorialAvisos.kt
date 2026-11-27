package com.tecsup.avisoscampus.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tecsup.avisoscampus.model.Aviso
import com.tecsup.avisoscampus.model.Origen

@Composable
fun HistorialAvisos(avisos: List<Aviso>) {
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
   // Header row with title and count badge
   Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
   ) {
    Row(
     horizontalArrangement = Arrangement.spacedBy(8.dp),
     verticalAlignment = Alignment.CenterVertically
    ) {
     Icon(
      imageVector = Icons.Default.History,
      contentDescription = null,
      tint = Color(0xFF0F2C59),
      modifier = Modifier.size(22.dp)
     )
     Text(
      text = "Historial de Avisos",
      color = Color(0xFF0F2C59),
      fontWeight = FontWeight.Bold,
      fontSize = 16.sp
     )
    }

    Surface(
     color = Color(0xFF00B4D8).copy(alpha = 0.15f),
     shape = RoundedCornerShape(12.dp)
    ) {
     Text(
      text = "${avisos.size} registros",
      color = Color(0xFF0077B6),
      fontSize = 11.sp,
      fontWeight = FontWeight.Bold,
      modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
     )
    }
   }

   if (avisos.isEmpty()) {
    // Attractive empty state
    Box(
     modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 32.dp),
     contentAlignment = Alignment.Center
    ) {
     Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(8.dp)
     ) {
      Box(
       modifier = Modifier
        .size(56.dp)
        .clip(CircleShape)
        .background(Color(0xFFEBF1F6)),
       contentAlignment = Alignment.Center
      ) {
       Icon(
        imageVector = Icons.Default.NotificationsOff,
        contentDescription = null,
        tint = Color(0xFF42474E),
        modifier = Modifier.size(28.dp)
       )
      }
      Text(
       text = "Sin avisos todavía",
       fontWeight = FontWeight.Bold,
       fontSize = 15.sp,
       color = Color(0xFF1A1C1E)
      )
      Text(
       text = "Los avisos, recordatorios y eventos del sistema\naparecerán aquí en tiempo real.",
       fontSize = 12.sp,
       color = Color(0xFF555555),
       textAlign = androidx.compose.ui.text.style.TextAlign.Center
      )
     }
    }
   } else {
    Column(
     verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
     avisos.take(20).forEach { aviso ->
      val (colorOrigen, iconOrigen) = when (aviso.origen) {
       Origen.BOTON -> Pair(Color(0xFF0F2C59), Icons.Default.Notifications)
       Origen.RECORDATORIO -> Pair(Color(0xFFE65100), Icons.Default.Timer)
       Origen.MODO_AVION -> Pair(Color(0xFF7952B3), Icons.Default.AirplanemodeActive)
       Origen.CARGADOR -> Pair(Color(0xFF2E7D32), Icons.Default.BatteryChargingFull)
      }

      Surface(
       modifier = Modifier.fillMaxWidth(),
       color = Color(0xFFF8FAFD),
       shape = RoundedCornerShape(12.dp),
       border = BorderStroke(1.dp, Color(0xFFE2E8F0))
      ) {
       Row(
        modifier = Modifier
         .fillMaxWidth()
         .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
       ) {
        // Icon container
        Box(
         modifier = Modifier
          .size(40.dp)
          .clip(CircleShape)
          .background(colorOrigen.copy(alpha = 0.12f)),
         contentAlignment = Alignment.Center
        ) {
         Icon(
          imageVector = iconOrigen,
          contentDescription = null,
          tint = colorOrigen,
          modifier = Modifier.size(20.dp)
         )
        }

        Column(
         modifier = Modifier.weight(1f),
         verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
         Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
         ) {
          Surface(
           color = colorOrigen.copy(alpha = 0.12f),
           shape = RoundedCornerShape(6.dp)
          ) {
           Text(
            text = aviso.origen.texto,
            color = colorOrigen,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
           )
          }

          Text(
           text = aviso.hora,
           fontSize = 11.sp,
           color = Color(0xFF64748B),
           fontWeight = FontWeight.Medium
          )
         }

         Text(
          text = aviso.titulo,
          fontWeight = FontWeight.Bold,
          fontSize = 14.sp,
          color = Color(0xFF1A1C1E)
         )

         Text(
          text = aviso.texto,
          fontSize = 12.sp,
          color = Color(0xFF475569)
         )
        }
       }
      }
     }
    }
   }
  }
 }
}

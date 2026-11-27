
# PROMPTS.md - AvisosCampus

## Información

- Proyecto: AvisosCampus
- Laboratorio: 15 - Notificaciones
- Rama: mejora-ia
- Herramienta de IA: Gemini
- Estudiante: Luis Miguel Maldonado Linares

## Objetivo

Utilizar inteligencia artificial como herramienta de apoyo
para mejorar las funcionalidades y la interfaz de AvisosCampus,
respetando la arquitectura MVVM + Repository.

---

## Prompt 1: Canal de notificaciones urgentes

### Prompt completo

Actúa como un desarrollador experto en Android, Kotlin
y Jetpack Compose.

Implementa un segundo canal de notificaciones llamado Urgentes
con IMPORTANCE_HIGH para los recordatorios de AvisosCampus.

Conserva el canal Avisos con IMPORTANCE_DEFAULT para las
notificaciones normales.

Los recordatorios de 10 segundos deben utilizar el canal
Urgentes y mostrar una notificación de importancia alta.

Conserva NotificationCompat, PendingIntent, los permisos
de Android y la arquitectura MVVM + Repository.

No utilices Context, NotificationManager ni BroadcastReceiver
dentro del ViewModel.

No elimines ninguna funcionalidad existente.

Revisa el código y verifica que compile correctamente.

### Cambios incorporados en el proyecto

- Canal Avisos.
- Canal Urgentes.
- Selección del canal según el origen del aviso.
- Recordatorios identificados como urgentes.

---

## Prompt 2: Notificaciones con texto expandible

### Prompt completo

Actúa como un desarrollador experto en notificaciones Android.

Implementa NotificationCompat.BigTextStyle en AvisosCampus
para visualizar textos completos cuando el usuario expanda
una notificación.

Agrega contenido ampliado para los avisos del botón,
los recordatorios y los eventos del modo avión.

Conserva el título, el icono, el texto corto, los canales
Avisos y Urgentes, PendingIntent y setAutoCancel.

Mantén el control de permisos de notificaciones.

No modifiques innecesariamente el ViewModel ni el Repository.

Conserva todas las funcionalidades existentes.

Verifica que el proyecto compile correctamente.

### Cambios incorporados en el proyecto

- NotificationCompat.BigTextStyle.
- Texto ampliado según el origen de la notificación.
- Conservación de canales y permisos.
- Compatibilidad con PendingIntent.

---

## Prompt 3: Receptor físico del cargador

### Prompt completo

Actúa como un desarrollador experto en Android, Kotlin,
Jetpack Compose y BroadcastReceiver.

Implementa un receptor que detecte la conexión y desconexión
real del cargador físico del teléfono.

Utiliza los eventos nativos de Android:

- Intent.ACTION_POWER_CONNECTED
- Intent.ACTION_POWER_DISCONNECTED

Crea un archivo CargadorReceiver.kt dentro del paquete receiver.

Agrega un interruptor independiente llamado Escuchar el cargador.

Cuando el interruptor esté activado, la aplicación debe
escuchar los cambios reales de alimentación del dispositivo.

Al conectar el cargador, genera una notificación con:

Título: Cargador
Mensaje: Cargador conectado

Al desconectar el cargador, genera una notificación con:

Título: Cargador
Mensaje: Cargador desconectado

Registra ambos eventos en el historial de avisos.

Agrega un nuevo origen llamado CARGADOR en el modelo.

Utiliza un color verde para identificar los avisos del cargador
en el historial.

Registra el receptor mediante DisposableEffect y elimínalo
mediante unregisterReceiver dentro de onDispose.

No utilices simulaciones ni botones que simulen el cargador.

No utilices Context, NotificationManager ni BroadcastReceiver
dentro del ViewModel.

Conserva la arquitectura MVVM + Repository y todas las
funcionalidades de las fases anteriores.

Verifica que el proyecto compile correctamente.

### Cambios incorporados en el proyecto

- Nuevo origen CARGADOR.
- CargadorReceiver.kt.
- Estado independiente en el ViewModel.
- Interruptor Escuchar el cargador.
- Notificaciones de conexión y desconexión.
- Historial de eventos.
- Eliminación del receptor mediante onDispose.

---

## Prompt 4: Rediseño profesional de la interfaz

### Prompt completo

Actúa como un diseñador senior de UI/UX y desarrollador
experto en Android, Kotlin, Jetpack Compose y Material 3.

Rediseña completamente la interfaz de AvisosCampus para
que tenga una apariencia profesional, moderna, atractiva
y de calidad comercial, como una aplicación publicada
en Google Play.

### Diseño visual

- Utiliza azul marino como color principal.
- Utiliza azul turquesa como color de acento.
- Utiliza fondos blancos o azulados muy claros.
- No utilices colores grises en fondos, tarjetas ni componentes.
- Utiliza verde para los estados permitidos.
- Utiliza rojo para los errores.
- Utiliza naranja para recordatorios urgentes.
- Evita degradados innecesarios.
- Evita tarjetas repetitivas y espacios vacíos excesivos.
- Utiliza una cabecera profesional.
- Utiliza iconos vectoriales, no emojis.
- Implementa una jerarquía visual clara.
- Utiliza tipografía moderna y espaciado consistente.
- Evita diseños genéricos de inteligencia artificial.

### Distribución de la interfaz

1. Cabecera profesional con el nombre AvisosCampus.
2. Estado del permiso de notificaciones.
3. Acceso a los ajustes del dispositivo.
4. Sección de avisos rápidos.
5. Recordatorio con indicador circular animado.
6. Receptor del modo avión con icono e interruptor.
7. Receptor del cargador con icono e interruptor.
8. Historial organizado cronológicamente.
9. Estado vacío atractivo cuando no existan avisos.

### Animaciones e interacción

- Agrega transiciones suaves.
- Anima los interruptores.
- Anima la cuenta regresiva.
- Agrega feedback visual a los botones.
- Diseña estados activos, deshabilitados y de error.
- Adapta el diseño a diferentes tamaños de pantalla.
- Respeta la accesibilidad y el contraste.

### Funcionalidades obligatorias

Conserva:

- Permisos reales de Android.
- Canal Avisos.
- Canal Urgentes.
- NotificationCompat.
- BigTextStyle.
- PendingIntent.
- Recordatorio de 10 segundos.
- Cancelación del recordatorio.
- Receptor del modo avión.
- Receptor físico del cargador.
- Interruptores independientes.
- Historial de avisos.
- Manejo del permiso denegado.
- Acceso a los ajustes de Android.

No simules la conexión del cargador ni los permisos.

### Requisitos técnicos

- Kotlin.
- Jetpack Compose.
- Material 3.
- No utilizar XML para la interfaz.
- Mantener MVVM + Repository.
- No utilizar Context en el ViewModel.
- No utilizar NotificationManager en el ViewModel.
- No utilizar BroadcastReceiver en el ViewModel.
- Mantener unregisterReceiver dentro de onDispose.
- Evitar dependencias innecesarias.
- Modificar preferentemente UI y archivos del tema.

Analiza el proyecto, identifica los archivos necesarios
e implementa directamente el rediseño.

Verifica que el proyecto compile y corrige cualquier
error provocado por los cambios.

Quiero una aplicación realmente profesional, no solamente
un cambio de colores. Mejora la composición, las proporciones,
los iconos, los botones y toda la experiencia visual.

### Cambios solicitados

- Modernización de la interfaz.
- Nueva distribución de componentes.
- Paleta de colores profesional.
- Iconos vectoriales.
- Animaciones.
- Mejoras de accesibilidad.
- Historial visualmente organizado.

---

## Tabla de análisis de prompts

| Prompt que escribí | Qué respondió Gemini | Qué cambié o descarté | Por qué |
|---|---|---|---|
| Canal urgente | Pendiente de registrar respuesta real | Completar después de revisar Gemini | Mantener la separación de responsabilidades |
| BigTextStyle | Pendiente de registrar respuesta real | Completar después de revisar Gemini | Conservar los canales y permisos existentes |
| Receptor del cargador | Pendiente de registrar respuesta real | Completar después de revisar Gemini | Evitar simulaciones y fugas de memoria |
| Rediseño profesional | Pendiente de registrar respuesta real | Completar después de revisar Gemini | Mejorar la experiencia sin romper la lógica |

---

## Criterios de revisión

- El ViewModel no debe depender de Context.
- Los receptores deben eliminarse mediante onDispose.
- Los PendingIntent deben ser inmutables cuando corresponda.
- Las notificaciones deben respetar los permisos de Android.
- Los eventos del cargador deben ser reales.
- Las mejoras no deben eliminar funcionalidades anteriores.

## Pruebas pendientes de verificar

- [ ] Canal Urgentes.
- [ ] Notificación expandible.
- [ ] Cargador conectado.
- [ ] Cargador desconectado.
- [ ] Historial de avisos.
- [ ] Permiso denegado.
- [ ] Rediseño profesional.
- [ ] Compilación correcta.

## Conclusión

La inteligencia artificial sirve como herramienta de apoyo
para desarrollar nuevas funcionalidades y mejorar el diseño.

El desarrollador debe revisar, adaptar y comprobar el código
generado para garantizar que respete la arquitectura,
la seguridad y los requisitos del proyecto.

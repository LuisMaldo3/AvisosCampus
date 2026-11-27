
# AvisosCampus - Versión mejorada con IA

## Descripción

AvisosCampus es una aplicación móvil desarrollada en Kotlin,
Jetpack Compose y Material 3 que permite gestionar notificaciones
locales, programar recordatorios y detectar eventos del dispositivo.

Esta versión incorpora mejoras funcionales y visuales asistidas
por inteligencia artificial.

## Tecnologías utilizadas

- Kotlin
- Android Studio
- Jetpack Compose
- Material 3
- MVVM
- Repository
- StateFlow
- SharedFlow
- Corrutinas
- BroadcastReceiver
- NotificationCompat
- Gemini
- Git y GitHub

## Funcionalidades principales

- Solicitud de permisos de notificaciones.
- Notificaciones locales.
- Apertura de la aplicación mediante PendingIntent.
- Recordatorios de 10 segundos.
- Cancelación de recordatorios.
- Detección del modo avión.
- Historial de avisos.
- Manejo de permisos denegados.
- Acceso a los ajustes del dispositivo.

## Mejoras de la segunda fase

### Mejora 1: Canal de notificaciones urgentes

Se incorporaron dos canales de notificaciones:

- Avisos: notificaciones normales.
- Urgentes: recordatorios de importancia alta.

Los recordatorios utilizan IMPORTANCE_HIGH para destacar
las notificaciones importantes.

### Mejora 2: Notificaciones expandibles

Se implementó BigTextStyle para visualizar el contenido
completo de una notificación al expandirla.

### Mejora 3: Receptor del cargador

Se incorporó un BroadcastReceiver que detecta la conexión
y desconexión física del cargador del dispositivo.

Utiliza los eventos:

- ACTION_POWER_CONNECTED
- ACTION_POWER_DISCONNECTED

Cuenta con un interruptor independiente y registra
los eventos en el historial de avisos.

### Mejora 4: Rediseño profesional de la interfaz

Se propone modernizar la interfaz utilizando Jetpack Compose
y Material 3, mejorando la organización, los colores, los iconos,
la accesibilidad y las interacciones de la aplicación.

El rediseño debe conservar todas las funcionalidades existentes.

## Estructura de paquetes

```text
com.tecsup.avisoscampus/
├── AvisosApp.kt
├── MainActivity.kt
├── model/
│   └── Modelos.kt
├── data/
│   └── AvisosRepository.kt
├── notificacion/
│   └── Notificador.kt
├── receiver/
│   ├── ModoAvionReceiver.kt
│   └── CargadorReceiver.kt
├── viewmodel/
│   ├── AvisosViewModel.kt
│   └── AvisosViewModelFactory.kt
└── ui/
    ├── PantallaAvisos.kt
    ├── HistorialAvisos.kt
    └── theme/
```

## Arquitectura MVVM + Repository

```mermaid
flowchart TD
    A[PantallaAvisos] -->|Eventos| B[AvisosViewModel]
    B -->|StateFlow y SharedFlow| A
    B --> C[AvisosRepository]
    C --> D[AvisosRepositoryMemoria]
    A --> E[Notificador]
    E --> F[Sistema Android]
    G[ModoAvionReceiver] --> B
    H[CargadorReceiver] --> B
```

El ViewModel no utiliza Context, NotificationManager
ni BroadcastReceiver.

Los receptores se registran dinámicamente y se eliminan
mediante onDispose para evitar fugas de memoria.

## Capturas de las mejoras


### Notificación expandible

![img_1.png](img_1.png)<img src="capturas/texto-expandible.png" width="300">

### Cargador conectado - Cargador desconectado
![img_2.png](img_2.png)

### Interfaz profesional
![img_3.png](img_3.png)

## Para pensar

### 1. ¿Por qué una notificación necesita un canal y un permiso?

El canal organiza las notificaciones y el permiso permite
al usuario autorizar su envío. Si falta alguno cuando es
obligatorio, la notificación no se muestra.

### 2. ¿Por qué el ViewModel emite un evento?

Para mantener la separación de responsabilidades y evitar
que el ViewModel dependa del sistema Android.

### 3. ¿Qué pasa si dos notificaciones tienen el mismo ID?

La segunda notificación reemplaza o actualiza la primera.

### 4. ¿Por qué onReceive debe ser corto y eliminarse el receptor?

Para evitar bloqueos, registros innecesarios y fugas de memoria.

### 5. ¿Cuándo utilizar notificaciones locales o push?

Las locales se utilizan para eventos del dispositivo.
Las push se utilizan para recibir información desde servidores.

## Uso de inteligencia artificial

Los prompts utilizados, las respuestas obtenidas y las
decisiones técnicas se documentan en:

[PROMPTS.md](PROMPTS.md)

## Autor

Luis Miguel Maldonado Linares

- Instituto: Tecsup
- Carrera: Diseño y Desarrollo de Software
- Curso: Programación en Móviles
- Ciclo: 4to ciclo
- Laboratorio 15: Notificaciones
- Rama: mejora-ia

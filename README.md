
# AvisosCampus

## Descripción

AvisosCampus es una aplicación móvil desarrollada en Kotlin
con Jetpack Compose y Material 3. Permite generar notificaciones
locales, programar recordatorios, escuchar cambios del modo avión
y visualizar un historial de avisos.

## Tecnologías

- Kotlin
- Jetpack Compose
- Material 3
- MVVM
- Repository
- StateFlow y SharedFlow
- Corrutinas
- BroadcastReceiver
- NotificationCompat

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
│   └── ModoAvionReceiver.kt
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
```

El ViewModel administra la lógica de la aplicación y el Repository
almacena los avisos. La pantalla recibe los eventos y utiliza el
Notificador para mostrar las notificaciones.

## Capturas de pantalla

### 1. Notificación en el panel
![img.png](img.png)

### 2. Recordatorio

![img_2.png](img_2.png)

### 3. Modo avión

![img_5.png](img_5.png)

### 4. Historial de avisos

![img_3.png](img_3.png)

### 5. Permiso denegado

![img_4.png](img_4.png)

## Para pensar

### 1. ¿Por qué una notificación necesita un canal y un permiso? ¿Qué pasa si falta cada uno?

El canal permite organizar las notificaciones desde Android 8.
El permiso permite al usuario autorizar las notificaciones
desde Android 13. Si falta alguno cuando es obligatorio,
la notificación no se muestra.

### 2. ¿Por qué el ViewModel emite un evento y no muestra la notificación él mismo?

Porque el ViewModel no debe depender de Context ni del sistema
de notificaciones. La pantalla recibe el evento y llama al
Notificador, respetando la arquitectura MVVM.

### 3. ¿Qué pasa si usas el mismo ID en dos notificaciones?

La segunda notificación reemplaza o actualiza la primera.

### 4. ¿Por qué onReceive debe ser corto y por qué hay que quitar el receptor al salir?

Debe ser corto para evitar bloquear la aplicación.
Se debe eliminar el receptor para evitar fugas de memoria
y registros innecesarios.

### 5. ¿En qué casos usarías una notificación local y en cuáles una push de Firebase?

Las notificaciones locales se utilizan para recordatorios
y eventos del dispositivo. Las notificaciones push de Firebase
se utilizan para recibir mensajes y avisos desde un servidor remoto.

## Autor

Luis Miguel Maldonado Linares

- Instituto: Tecsup
- Carrera: Diseño y Desarrollo de Software
- Curso: Programación en Móviles
- Ciclo: 4to
- Laboratorio 15: Notificaciones
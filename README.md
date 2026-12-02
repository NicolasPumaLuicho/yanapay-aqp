# Yanapay AQP

> **Tu compañero quechua-hablante para descubrir Arequipa.**

[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?logo=kotlin)](https://kotlinlang.org)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=android)](https://developer.android.com/compose)
[![Gemini](https://img.shields.io/badge/IA-Gemini-8E75B2?logo=google)](https://ai.google.dev)

## ¿Qué es Yanapay AQP?

**Yanapay** (quechua: *ayuda* / *acompañamiento*) es una app Android de turismo para
Arequipa, Perú. Presenta un catálogo de 12 lugares con información cultural en **cuatro
idiomas** (español, inglés, quechua y aymara), mapa ilustrado, favoritos, armado de rutas
con duración estimada, widget de inicio y un **asistente con IA (Gemini)** que conversa
en tu idioma y te sugiere lugares para agregar a tu ruta con un solo toque.

- **Frase de impacto:** *"Yanapay AQP: descubre Arequipa hablando tu idioma."*

## Características principales

| Módulo | Descripción |
|---|---|
| Splash + Home | Lugar recomendado del día y acceso a "Mi ruta" |
| Explorar | Catálogo por categorías con buscador |
| Detalle | Horarios, precios, duración y mejor momento de visita |
| Mapa | Mapa ilustrado de Arequipa con fichas de lugares |
| Favoritos | Lugares guardados con estado vacío guiado |
| Mi ruta | Itinerario ordenado con duración total calculada |
| **Asistente IA** | Chat con Gemini: responde con el catálogo real y sugiere lugares |
| **Resumen IA** | Genera el itinerario del día de tu ruta con horarios y tips |
| Widget | Lugar recomendado del día en la pantalla de inicio |
| Multilenguaje | Español, inglés, quechua y aymara |
| Tema | Modo claro y oscuro con Material 3 |

## Stack tecnológico

- **Lenguaje:** Kotlin
- **UI:** Jetpack Compose + Material 3 (tema claro/oscuro), Glance (widget)
- **Arquitectura:** MVVM + UDF (Unidirectional Data Flow)
- **Asincronía:** Coroutines + StateFlow
- **Persistencia:** Room (favoritos y ruta) + DataStore (idioma y tema)
- **Red:** Retrofit + OkHttp (API de Gemini)
- **IA:** Google Gemini (`generateContent`) integrado al flujo principal
- **Navegación:** Navigation Compose (5 pestañas + detalle)
- **Pruebas:** JUnit (unitarias) y Compose UI Test (instrumentadas)

## Arquitectura (MVVM + UDF)

```
UI (Compose) ──eventos──► ViewModel (StateFlow) ──► Repository
   ▲                                                        │
   └──────────────── estado ◄─── Room / DataStore / Retrofit (Gemini API)
```

- La UI solo emite eventos y observa estado inmutable (`StateFlow` + `stateIn`).
- `MainViewModel` centraliza el estado: idioma, tema, favoritos, ruta, chat y resúmenes IA.
- `FavoritesRepository` y `RouteRepository` encapsulan Room; `AiRepository` encapsula
  la llamada a Gemini y el parseo de sugerencias.
- Migración automática de datos legacy: favoritos/ruta guardados en DataStore se
  importan una única vez a Room en el primer arranque.

## Componente de IA (Gemini)

La IA está integrada al flujo principal, no es un adorno:

1. **Chat guía (pestaña Yanapaq):** el usuario pregunta en su idioma. `AiRepository`
   construye un *system prompt* con el catálogo real de lugares (id, nombre, categoría,
   duración, precio, mejor momento), mantiene el historial de la conversación y pide al
   modelo que cierre cada respuesta con `SUGERENCIAS: id1, id2, id3`.
2. **Chips accionables:** los ids sugeridos se convierten en chips; un toque agrega el
   lugar a la ruta (escritura Room instantánea) y el chip cambia a estado "en tu ruta".
3. **Resumen de ruta:** con un botón, la ruta guardada en Room se envía a Gemini, que
   devuelve un itinerario con horarios desde las 9:00, precios y consejos.
4. **Manejo de errores:** clave inválida (401/403), red caída, error de servidor y
   respuesta vacía se traducen a mensajes claros con botón de reintento.
5. **Seguridad:** la `GEMINI_API_KEY` se lee de `local.properties` vía `BuildConfig` y
   nunca se sube al repositorio.

## Capturas

| | |
|---|---|
| ![Splash](docs/capturas/00_splash.png) | ![Home](docs/capturas/01_home.png) |
| ![Explorar](docs/capturas/03_explorar.png) | ![Mapa](docs/capturas/06_mapa.png) |
| ![Asistente IA](docs/capturas/19_asistente_chat.png) | ![Resumen IA](docs/capturas/20_resumen_ia.png) |

Más capturas en [`docs/capturas/`](docs/capturas) (21 imágenes: estados vacíos, tema
oscuro, los 4 idiomas, widget y diálogo de limpieza).

## Video demo

- `docs/video/yanapay_demo.mp4` (1:17)
- YouTube: *(enlace por agregar)*

## Vitrina XR Labs

- Ficha del proyecto: *(enlace por agregar al publicar en vitrina.xrlabs.lat)*

## Cómo ejecutar

1. Clona el repositorio y ábrelo en Android Studio (Ladybug o superior).
2. Copia `local.properties.example` a `local.properties` y define:
   ```properties
   sdk.dir=C\\:\\\\ruta\\\\al\\\\Android\\\\Sdk
   GEMINI_API_KEY=tu_clave_de_aistudio_google_com
   ```
3. Sincroniza Gradle y ejecuta la configuración `app` en un emulador o dispositivo
   con API 26+.

## Estructura del proyecto

```
app/src/main/java/com/example/yanapayaqp/
├── data/
│   ├── local/        # Entidades, DAO y base de datos Room
│   ├── remote/       # Modelos y servicio Retrofit (Gemini)
│   ├── repo/         # Favorites, Route y Ai repositories
│   ├── Models.kt     # Idiomas, categorías y modelos de UI
│   ├── Places.kt     # Catálogo de lugares (4 idiomas)
│   └── UserPrefs.kt  # DataStore (idioma, tema, migración)
├── ui/
│   ├── components/   # Componentes compartidos
│   ├── navigation/   # Grafo de navegación y pestañas
│   ├── screens/      # Home, Explorar, Mapa, Favoritos, Ruta, Ajustes, Asistente
│   └── theme/        # Tema Material 3
├── widget/           # Widget Glance "lugar del día"
└── MainViewModel.kt  # Estado global (MVVM + UDF)
```

## Pruebas

- `./gradlew test` — pruebas unitarias de modelos y catálogo
- `./gradlew connectedAndroidTest` — prueba instrumentada de navegación
- Reportes de evidencia en [`docs/evidencias/pruebas/`](docs/evidencias/pruebas)

## Créditos

- Fotografías: [Ricardo Zúñiga](https://unsplash.com/es/@ricardozuniga) (Unsplash) y
  imágenes libres de derecho; ver `data/Credits.kt`.
- Datos culturales: fuentes públicas de turismo de Arequipa.

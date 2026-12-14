# Counter (app_tres)

Aplicación Android de ejemplo, desarrollada con **Jetpack Compose** y Material 3, que muestra un contador. Al pulsar el botón circular se suma 1; una pulsación larga reinicia el contador a 0. Forma parte del curso de Jetpack Compose.

- **Paquete / applicationId:** `com.irwing.counter`
- **Nombre de la app:** Counter
- **Lenguaje:** Kotlin
- **UI:** Jetpack Compose (Material 3) + `constraintlayout-compose`
- **minSdk:** 28 · **targetSdk / compileSdk:** 37
- **Versión:** 1.0 (versionCode 1)

## Funcionamiento

- **Toque corto** en el botón: incrementa el contador en 1.
- **Pulsación larga** en el botón: reinicia el contador a 0.
- El número se muestra en tipografía `displayLarge`, centrado sobre el botón.

## Contenido de la app

### `MainActivity.kt`
Actividad principal. Activa `enableEdgeToEdge()`, aplica el tema `CounterTheme` dentro de un `Scaffold` y muestra la vista `MainView`.

### `MainScreen.kt` — Vista principal (`MainView`)
- Mantiene el estado del contador con `remember { mutableIntStateOf(0) }`.
- Usa `ConstraintLayout` para colocar el texto del contador encima del botón y centrar ambos en pantalla.
- Incluye una `@Preview` para ver la pantalla en Android Studio.

### `Buttons.kt` — Botón circular (`ButtonStyle`)
- Botón de 128 dp (`BtnSize`) con forma circular, borde y fondo de degradado radial.
- El degradado y el borde cambian de color mientras el botón está presionado (`collectIsPressedAsState`).
- Gestiona `combinedClickable` para distinguir `onClick` (toque corto) y `onLongClick` (pulsación larga).
- Muestra el texto `+1`, tomado de `strings.xml`.

### `ui/theme/`
- `Color.kt`: paleta de rojos (`Red200`, `Red500`, `Red700`, `Red900`) usada por el botón.
- `Dimens.kt`: constantes de espaciado (`CommonPadding*`) y tamaños (`BtnSize`, `ImgSize`).
- `Theme.kt` y `Type.kt`: definen el tema `CounterTheme` y la tipografía `Typography`.

### `res/`
- `values/strings.xml`: `app_name` = "Counter" y `button_sum` = "+1".
- Íconos del launcher (`mipmap-*`) y fondo/primer plano vectoriales (`drawable/ic_launcher_*`).

## Estructura

```
app_tres/
├── app/
│   ├── build.gradle.kts
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/irwing/counter/
│       │   │   ├── MainActivity.kt
│       │   │   ├── MainScreen.kt
│       │   │   ├── Buttons.kt
│       │   │   └── ui/theme/
│       │   └── res/            # strings, colores, temas, íconos
│       ├── test/               # pruebas unitarias (ExampleUnitTest)
│       └── androidTest/        # pruebas instrumentadas (ExampleInstrumentedTest)
├── gradle/libs.versions.toml   # catálogo de versiones
└── settings.gradle.kts
```

## Dependencias principales

- Compose BOM, Compose UI, Material 3 y Compose UI Graphics
- `androidx.activity:activity-compose`
- `androidx.constraintlayout:constraintlayout-compose` (1.1.1)
- `androidx.core:core-ktx` y `lifecycle-runtime-ktx`
- Pruebas: JUnit 4, Espresso y `compose-ui-test-junit4`

## Requisitos y ejecución

1. Abrir la carpeta `app_tres` con Android Studio.
2. Sincronizar el proyecto con Gradle.
3. Ejecutar el módulo `app` en un emulador o dispositivo con Android 9 (API 28) o superior.

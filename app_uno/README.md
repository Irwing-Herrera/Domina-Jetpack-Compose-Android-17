# Layouts (app_uno)

Aplicación Android de ejemplo, desarrollada con **Jetpack Compose** y Material 3, que muestra los distintos tipos de layouts disponibles en Compose. Forma parte del curso de Jetpack Compose y sirve para experimentar con cómo se posicionan, alinean y desplazan los elementos en pantalla.

- **Paquete / applicationId:** `com.irwing.layouts`
- **Nombre de la app:** Layouts
- **Lenguaje:** Kotlin
- **UI:** Jetpack Compose (Material 3)
- **minSdk:** 28 · **targetSdk / compileSdk:** 37
- **Versión:** 1.0 (versionCode 1)

## Contenido de la app

### `MainActivity.kt`
Actividad principal. Activa `enableEdgeToEdge()`, aplica el tema `LayoutsTheme` dentro de un `Scaffold` y, en el estado actual, renderiza la pantalla **`LinearView`**. Las demás pantallas (`ImageLogo`, `TextTest`, `BoxView`, `ConstraintView`) están comentadas para poder cambiar de ejemplo rápidamente.

### `LinearScreen.kt` — Layout lineal (`Column` / `Row`)
Pantalla con scroll vertical compuesta por:
- Un texto centrado horizontalmente.
- Un texto que ocupa todo el ancho disponible, con padding y fondo azul.
- Ocho elementos de texto de ejemplo (`TextTest`) apilados verticalmente.
- Una fila (`Row`) con scroll horizontal, alineada al final, con cuatro elementos `TextTest`.

Ilustra el uso de `Column`, `Row`, `Arrangement.spacedBy`, `verticalScroll`, `horizontalScroll` y `fillMaxWidth`.

### `BoxScreen.kt` — Layout apilado (`Box`)
Pantalla en la que los elementos se superponen en un mismo contenedor:
- Un logo (`ImageLogo`) y un `TextTest`, superpuestos en la esquina superior izquierda (posición por defecto del `Box`).
- Un texto centrado con `Alignment.Center`.
- Un `Box` inferior de 100 dp de alto con dos íconos (Play y Compartir) alineados abajo a la derecha.

Ilustra el uso de `Box`, `align` y `contentAlignment`.

### `ConstraintScreen.kt` — Layout con restricciones (`ConstraintLayout`)
Pantalla que posiciona cada elemento mediante referencias a otros elementos, usando `ConstraintLayout` de `constraintlayout-compose`:
- Un texto centrado en el padre.
- Una imagen en la esquina superior derecha.
- Un logo que ocupa el espacio entre el inicio del padre y la imagen anterior (`Dimension.fillToConstraints`).
- Dos íconos (Play y Compartir) anclados a la esquina inferior del logo.

### `Components.kt` — Componentes reutilizables
- `ImageLogo()`: muestra el recurso `amazon_logo` con ancho completo y 100 dp de alto.
- `TextTest(modifier)`: texto "Hola Mundo" en blanco, con fondo circular del color primario del tema. Se reutiliza en varias pantallas.
- Funciones `@Preview` para ver cada componente en Android Studio.

### `ui/theme/`
- `Color.kt`, `Theme.kt` y `Type.kt`: definen el tema `LayoutsTheme` (colores, tipografías y esquema de Material 3).

## Estructura

```
app_uno/
├── app/
│   ├── build.gradle.kts
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/irwing/layouts/
│       │   │   ├── MainActivity.kt
│       │   │   ├── LinearScreen.kt
│       │   │   ├── BoxScreen.kt
│       │   │   ├── ConstraintScreen.kt
│       │   │   ├── Components.kt
│       │   │   └── ui/theme/
│       │   └── res/            # strings, colores, temas, íconos
│       ├── test/               # pruebas unitarias (ExampleUnitTest)
│       └── androidTest/        # pruebas instrumentadas (ExampleInstrumentedTest)
├── gradle/libs.versions.toml   # catálogo de versiones
└── settings.gradle.kts
```

## Dependencias principales

- Compose BOM, Compose UI, Material 3 y Material Icons (core y extended)
- `androidx.activity:activity-compose`
- `androidx.constraintlayout:constraintlayout-compose` (1.1.1)
- `androidx.core:core-ktx` y `lifecycle-runtime-ktx`
- Pruebas: JUnit 4, Espresso y `compose-ui-test-junit4`

## Requisitos y ejecución

1. Abrir la carpeta `app_uno` con Android Studio.
2. Sincronizar el proyecto con Gradle.
3. Ejecutar el módulo `app` en un emulador o dispositivo con Android 9 (API 28) o superior.

Para cambiar el ejemplo que se muestra, editar `MainActivity.kt` y descomentar la pantalla deseada (`BoxView`, `ConstraintView`, etc.), dejando comentada la que no se quiera ver.

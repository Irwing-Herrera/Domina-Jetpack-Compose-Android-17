# Calculator

Aplicación de calculadora para Android hecha con **Jetpack Compose** y **Material 3**. Permite realizar operaciones básicas (suma, resta, multiplicación y división) con números decimales, usando una interfaz con botones táctiles.

## Características

- Operaciones básicas: `+`, `-`, `x` (multiplicación) y `/` (división).
- Soporte para números decimales mediante el botón `.`.
- Botón `=` para resolver la operación.
- Botón `CLEAR` para limpiar la operación y el resultado.
- Botón de borrado (⌫) para eliminar el último carácter ingresado.
- Encadenamiento de operaciones: al presionar un operador después de un resultado, el resultado se usa como primer operando.
- Mensajes en un `Snackbar` cuando la expresión o los números son incorrectos (por ejemplo, una expresión incompleta o un número mal formado).
- Resultados mostrados con dos decimales (`%.2f`).

## Capturas

<!-- Agrega aquí capturas de pantalla de la app, por ejemplo: -->
<!-- ![Pantalla principal](docs/screenshot.png) -->

## Tecnologías

| Área | Tecnología |
|------|------------|
| Lenguaje | Kotlin 2.2.10 |
| UI | Jetpack Compose (BOM `2026.02.01`), Material 3, Material Icons Extended |
| Arquitectura | Estado local con `remember` / `mutableStateOf` (Compose) |
| Build | Gradle 9.6.0 (wrapper), Android Gradle Plugin 9.5.3, Version Catalog (`gradle/libs.versions.toml`) |
| Actividad | `ComponentActivity` + `enableEdgeToEdge()` (`activity-compose` 1.13.0) |
| Pruebas | JUnit 4, Espresso, Compose UI Test (plantillas por defecto) |

## Requisitos

- **Android Studio** compatible con AGP 9.5.x (se recomienda la versión más reciente).
- **JDK 11** como mínimo para compilar (`sourceCompatibility` / `targetCompatibility` = 11). Gradle puede descargar el toolchain automáticamente gracias a `foojay-resolver-convention`.
- **Android SDK** con `compileSdk 37`.
- Dispositivo o emulador con **Android 7.0 (API 24)** o superior.

## Configuración

1. Clona el repositorio y abre la carpeta `app-calculator` en Android Studio.
2. Android Studio genera automáticamente el archivo `local.properties` con la ruta de tu SDK (`sdk.dir=...`). No lo subas al control de versiones.
3. Sincroniza el proyecto con Gradle (**File → Sync Project with Gradle Files**).

## Ejecución

Desde Android Studio, selecciona la configuración `app` y pulsa **Run ▶**.

También puedes compilar desde la terminal:

```bash
# Compilar la versión debug
./gradlew assembleDebug

# Ejecutar pruebas unitarias
./gradlew test

# Ejecutar pruebas instrumentadas (requiere emulador o dispositivo conectado)
./gradlew connectedAndroidTest
```

El APK generado queda en `app/build/outputs/apk/debug/`.

## Estructura del proyecto

```
app-calculator/
├── app/
│   ├── build.gradle.kts              # Configuración del módulo (SDKs, dependencias, release)
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/example/calculator/
│       │   │   ├── MainActivity.kt       # Punto de entrada; configura tema, Scaffold y Snackbar
│       │   │   ├── Constants.kt          # Operadores y punto decimal
│       │   │   └── ui/
│       │   │       ├── Operations.kt     # Lógica: detectar operador, dividir y resolver la expresión
│       │   │       ├── components/
│       │   │       │   └── Buttons.kt    # Botones reutilizables (numéricos, operadores y alternos)
│       │   │       ├── theme/            # Colores, tipografía, dimensiones y tema Material 3
│       │   │       └── view/
│       │   │           └── MainScreen.kt # Pantalla principal (MainView) y manejo de la entrada
│       │   ├── res/                      # Strings, colores, temas, iconos
│       │   └── keepRules/rules.keep      # Reglas de R8 / ProGuard
│       ├── test/                         # Pruebas unitarias (JUnit)
│       └── androidTest/                  # Pruebas instrumentadas (Espresso / Compose)
├── gradle/
│   └── libs.versions.toml            # Catálogo de versiones de dependencias
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

### Componentes principales

- **`MainActivity`**: habilita edge-to-edge, aplica `CalculatorTheme` y crea el `Scaffold` con un `SnackbarHost` para mostrar mensajes de error.
- **`MainView`** (`ui/view/MainScreen.kt`): contiene el estado de la calculadora (`operationValue` y `resultValue`), el layout de la pantalla y la lógica de cada botón.
- **`Operations`** (`ui/Operations.kt`): resuelve la expresión. Detecta el operador (`x`, `/`, `+` o `-`), separa los operandos y calcula el resultado. Si algo falla, emite un mensaje de error.
- **`Buttons.kt`**: funciones `NumericButton`, `OperationButton` y `AlterButton` sobre un `CalculatorButton` base, con colores según el tipo de botón.
- **`Constants`**: símbolos de operadores (`"x"`, `"/"`, `"+"`, `"-"`) y el punto decimal.

## Limitaciones conocidas

- La expresión se resuelve **un operador a la vez** (dos operandos). Por ejemplo, `2+3x4` no se evalúa con precedencia; para encadenar operaciones, pulsa `=` o un operador tras el resultado.
- El resultado se muestra siempre con dos decimales.
- La calculadora no tiene paréntesis ni funciones científicas.

## Autor

Irwing Herrera

## Licencia

Proyecto de práctica. Agrega aquí la licencia si decides publicarlo.

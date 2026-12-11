# Components (app_dos)

Aplicación Android de ejemplo, desarrollada con **Jetpack Compose** y Material 3, que muestra cómo construir una tarjeta de oferta (estilo Black Friday) con componentes comunes: tarjetas, botones, campos de texto, imágenes remotas y una combinación de `ConstraintLayout` con `Column`. Forma parte del curso de Jetpack Compose y sirve para practicar la composición de componentes reutilizables y el manejo de estado.

- **Paquete / applicationId:** `com.irwing.components`
- **Nombre de la app:** Components
- **Lenguaje:** Kotlin (Kotlin 2.4.20)
- **UI:** Jetpack Compose (BOM `2026.02.01`) y Material 3
- **Build:** Android Gradle Plugin 9.5.3 · Gradle 9.6.0 (wrapper) · JVM toolchain 25
- **minSdk:** 28 · **targetSdk / compileSdk:** 37
- **Versión:** 1.0 (versionCode 1)

## Funcionalidades

- Tarjeta de oferta **"Black Friday!"** con logo de Microsoft, descripción, botón **Buy** y botón **Skip**.
- Al pulsar **Buy** se muestra un `Snackbar` con la acción **Record**; al pulsar esa acción se muestra un `Toast`.
- El botón **Skip** oculta o muestra una segunda tarjeta idéntica (de tipo `ElevatedCard`).
- Tarjeta de formulario con:
  - Imagen remota cargada con **Glide** (`GlideImage`) que se actualiza según la URL ingresada.
  - Campo **Image URL** con validación (`URLUtil.isValidUrl`), botón para limpiar y mensajes de error.
  - Campo **email** con teclado de tipo correo.
  - Campo de contraseña con botón para mostrar u ocultar el texto.
- La pantalla completa es desplazable verticalmente (`verticalScroll`).

## Contenido del proyecto

### `MainActivity.kt`
Actividad principal. Activa `enableEdgeToEdge()`, aplica el tema `ComponentsTheme` y coloca la pantalla dentro de un `Scaffold` con un `SnackbarHost`. Gestiona el evento de compra: muestra el `Snackbar` con la acción *Record* y, si el usuario la pulsa, lanza un `Toast`.

### `MainScreen.kt`
Contiene la UI principal:
- `MainView(modifier, onContinueEvent)`: columna desplazable con las tarjetas, la tarjeta de imagen y el formulario. Maneja el estado de `skipAd`, la URL de la imagen, el correo y la contraseña con `remember` y `mutableStateOf`.
- `CardContent(onSkipAd, onContinueEvent)`: contenido de la tarjeta de oferta, distribuido con `ConstraintLayout` (`createRefs`, `constrainAs`, `linkTo`, `Dimension.fillToConstraints`).
- `MainPreview()`: vista previa para Android Studio.

Ilustra el uso de `Card`, `ElevatedCard`, `Button`, `OutlinedButton`, `TextField`, `OutlinedTextField`, `Icon`, `KeyboardOptions`, `PasswordVisualTransformation` y `GlideImage`.

### `ui/theme/`
- `Color.kt`: paleta púrpura y rosa (`Purple40`, `Purple80`, `PurpleGrey40`, `Pink40`, etc.).
- `Theme.kt`: define `ComponentsTheme`. Usa el color dinámico de Android 12+ (`dynamicColor = true`) y, en su defecto, los esquemas claro y oscuro definidos en `Color.kt`.
- `Type.kt`: tipografía de Material 3 (`Typography`).
- `Dimens.kt`: constantes de espaciado (`CommonPaddingNano` a `CommonPaddingXLarge`) y el tamaño de imagen `ImgSize`.

### `res/`
- `values/strings.xml`: textos de la interfaz (título y descripción de la oferta, botones, etiquetas y mensajes de validación).
- `values/themes.xml`: tema base `Theme.Components`.
- `drawable/microsoft_logo.png`: logo usado en la tarjeta de oferta.
- `drawable/ic_launcher_*.xml` y `mipmap-*/`: iconos de la aplicación.
- `xml/backup_rules.xml` y `xml/data_extraction_rules.xml`: reglas de respaldo de datos.

### Pruebas
- `app/src/test/.../ExampleUnitTest.kt`: prueba unitaria local de ejemplo (plantilla de Android Studio).
- `app/src/androidTest/.../ExampleInstrumentedTest.kt`: prueba instrumentada de ejemplo (plantilla de Android Studio).

## Dependencias principales

| Librería | Uso |
|---|---|
| Compose BOM + Material 3 | Componentes de UI y tema |
| `activity-compose` | Integración de Compose con `ComponentActivity` |
| `constraintlayout-compose` | Posicionamiento relativo con `ConstraintLayout` |
| `material-icons-extended` | Íconos adicionales (`Clear`, `ShoppingCart`, `SkipNext`, `Visibility`, etc.) |
| `com.github.bumptech.glide:compose` | Carga de imágenes desde URL con `GlideImage` |

Las versiones se administran en `gradle/libs.versions.toml`.

## Requisitos

- Android Studio compatible con AGP 9.5.3 (versión reciente).
- JDK 25 (el proyecto solicita un toolchain 25 mediante `foojay-resolver`).
- Un emulador o dispositivo con Android 9 (API 28) o superior.
- Conexión a internet para cargar la imagen remota y descargar dependencias.

## Estructura

```
app_dos/
├── app/
│   ├── build.gradle.kts
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/irwing/components/
│       │   │   ├── MainActivity.kt
│       │   │   ├── MainScreen.kt
│       │   │   └── ui/theme/  (Color.kt, Dimens.kt, Theme.kt, Type.kt)
│       │   └── res/
│       ├── androidTest/
│       └── test/
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## Cómo ejecutar el proyecto

1. Clona el repositorio y abre la carpeta `app_dos` en Android Studio.
2. Espera a que Gradle sincronice las dependencias.
3. Selecciona el módulo `app` y pulsa **Run** (▶) en un emulador o dispositivo.

También puedes compilar desde la terminal:

```bash
cd app_dos
./gradlew assembleDebug      # macOS / Linux
gradlew.bat assembleDebug    # Windows
```

Para ejecutar las pruebas locales:

```bash
./gradlew test
```

> **Nota:** el archivo `local.properties` (con la ruta del SDK) se genera automáticamente y no debe subirse al repositorio; ya está incluido en el `.gitignore`.

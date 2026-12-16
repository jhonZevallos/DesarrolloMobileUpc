# Desarrollo Mobile UPC

Proyecto de aplicación Android (Semana 2).

## Requisitos Previos

* Android Studio (versión reciente recomendada)
* SDK de Android
* [Opcional] Emulador de Android o dispositivo físico para pruebas

## Compilación y Ejecución

Para compilar y ejecutar este proyecto localmente:

1. Clona o descarga este repositorio.
2. Abre **Android Studio**.
3. Selecciona **File > Open** y elige el directorio raíz del proyecto (`DesarrolloMobileUpc`).
4. Espera a que Gradle termine de sincronizar (Building/Syncing).
5. Haz clic en el botón de **Run** (el ícono verde de reproducción) o usa el comando desde la terminal:

```bash
gradlew clean installDebug
```

## Estructura del Proyecto

* `app/`: Contiene el código fuente y los recursos de la aplicación Android.
  * `src/main/java/`: Código fuente en Kotlin/Java.
  * `src/main/res/`: Recursos de la aplicación (layouts, imágenes, strings, etc.).
* `build.gradle.kts`: Archivos de configuración de Gradle para dependencias y opciones de compilación.

## Comandos Útiles de Gradle

Desde la pestaña "Terminal" en Android Studio (en Windows):

* **Limpiar el proyecto:** `gradlew clean`
* **Compilar el proyecto:** `gradlew build`
* **Compilar e instalar (Debug):** `gradlew clean installDebug`

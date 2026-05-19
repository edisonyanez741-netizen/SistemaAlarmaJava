# SistemaAlarmaJava

Proyecto Android nativo en **Java** (sin Kotlin) con vistas XML tradicionales para simular un sistema de alarma con sensor PIR.

## 1) Cómo abrir el proyecto en Android Studio
1. Abre **Android Studio**.
2. Haz clic en **Open**.
3. Selecciona la carpeta raíz del proyecto: `SistemaAlarmaJava`.
4. Espera a que Android Studio sincronice Gradle.

## 2) Cómo ejecutar la app (emulador o celular)
1. Conecta un celular Android con depuración USB activada **o** inicia un emulador desde Device Manager.
2. En Android Studio, elige el dispositivo en la barra superior.
3. Presiona **Run ▶** para compilar e instalar.

## 3) ¿Qué hace cada botón?
- **🧪 Simular Alerta**:
  - Cambia el estado a alerta.
  - Incrementa el contador.
  - Guarda la hora actual como última detección.
  - Agrega un registro al historial.
  - Muestra un diálogo: “¡Se detectó movimiento!”.
- **📋 Ver Historial**:
  - Muestra u oculta el `ListView` con el historial.
- **🗑️ Limpiar**:
  - Reinicia el contador a 0.
  - Borra el historial.
  - Regresa al estado normal.

## 4) Archivos principales del proyecto
- `settings.gradle`: módulos y repositorios principales.
- `build.gradle` (raíz): configuración global de plugins.
- `gradle.properties`: opciones globales de Gradle/AndroidX.
- `app/build.gradle`: configuración del módulo app (SDK, dependencias, build types).
- `app/src/main/AndroidManifest.xml`: declaración de app y `MainActivity`.
- `app/src/main/java/com/example/sistemaalarmajava/MainActivity.java`: lógica de la simulación.
- `app/src/main/res/layout/activity_main.xml`: interfaz principal en XML.
- `app/src/main/res/values/themes.xml`: tema visual de la app.
- `app/proguard-rules.pro`: reglas de ProGuard/R8 para release.

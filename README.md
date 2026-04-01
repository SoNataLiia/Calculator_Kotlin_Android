# 🧮 Calculadora Android con Kotlin

Una aplicación de calculadora para Android desarrollada con **Kotlin** y **Jetpack Compose**, con soporte para orientación vertical y horizontal.

---

## 📋 Descripción

Esta aplicación es una calculadora funcional que permite realizar operaciones matemáticas básicas y expresiones con paréntesis. Utiliza el motor de JavaScript **Rhino** para evaluar expresiones de forma dinámica, lo que permite calcular fórmulas complejas en tiempo real.

---

## ✨ Características

- ➕ Operaciones básicas: suma, resta, multiplicación y división
- 🔢 Soporte para expresiones con paréntesis
- 📱 Diseño adaptativo: modo vertical y horizontal
- 🔄 Evaluación de expresiones en tiempo real
- 🗑️ Borrado de un carácter (`C`) y borrado total (`AC`)
- 🎨 Interfaz moderna con Material Design 3

---

## 🛠️ Tecnologías utilizadas

| Tecnología | Versión |
|---|---|
| Kotlin | — |
| Jetpack Compose | BOM |
| Android SDK mínimo | 26 (Android 8.0) |
| Android SDK objetivo | 36 |
| ViewModel + LiveData | Lifecycle |
| Rhino (motor JS) | 1.7R4 |

---

## 📂 Estructura del proyecto

```
Calculator_Kotlin_Android-main/
├── app/
│   └── src/
│       └── main/
│           └── java/com/
│               ├── Calculator.kt           # Composables de la UI
│               ├── CalculatorViewModel.kt  # Lógica de negocio
│               └── example/calculator/
│                   ├── MainActivity.kt     # Punto de entrada
│                   └── ui/theme/           # Colores, tipografía y tema
└── build.gradle.kts
```

---

## 🚀 Cómo ejecutar el proyecto

### Requisitos previos

- Android Studio Hedgehog o superior
- JDK 11
- Dispositivo o emulador con Android 8.0 (API 26) o superior

### Pasos

1. **Clona el repositorio:**
   ```bash
   git clone https://github.com/tu-usuario/Calculator_Kotlin_Android.git
   ```

2. **Abre el proyecto en Android Studio.**

3. **Sincroniza Gradle** (Android Studio lo hará automáticamente al abrir).

4. **Ejecuta la app** pulsando el botón ▶️ o usando:
   ```bash
   ./gradlew installDebug
   ```

---

## 📐 Arquitectura

El proyecto sigue el patrón **MVVM (Model-View-ViewModel)**:

- **`Calculator.kt`** — Contiene todos los composables de la interfaz gráfica (botones, pantalla, diseño).
- **`CalculatorViewModel.kt`** — Gestiona el estado de la ecuación y el resultado. Usa `LiveData` para notificar cambios a la UI.
- **`MainActivity.kt`** — Inicializa el `ViewModel` y lanza el composable principal.

---

## 🧩 Cómo funciona

1. El usuario pulsa los botones de la calculadora.
2. Cada pulsación actualiza la cadena de la ecuación en el `ViewModel`.
3. Al pulsar `=`, la expresión se evalúa usando el motor **Rhino** (JavaScript embebido).
4. El resultado se muestra en pantalla. Si la expresión no es válida, se muestra un error.

---

## 📸 Capturas de pantalla

> _Añade aquí las capturas de pantalla de tu aplicación._

---

## 📄 Licencia

Este proyecto se distribuye bajo la licencia **MIT**. Consulta el archivo `LICENSE` para más información.

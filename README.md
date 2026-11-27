# 🧮 Calculadora Básica y Científica (Android + Kotlin)

Aplicación móvil nativa para **Android** desarrollada en **Kotlin** con **Material Design** en **Android Studio**. Adapta dinámicamente su interfaz y funcionalidades según la orientación del dispositivo: **calculadora estándar** en vertical (*portrait*) y **calculadora científica** en horizontal (*landscape*). Proyecto realizado dentro del módulo de **Programación Multimedia y Dispositivos Móviles (PMDM)** en **DAM**.

## 🚀 Funcionalidades Principales

* 📱 **Diseño Adaptable por Orientación (`layout` / `layout-land`):** Cualificación de recursos XML y uso de *Null Safety* (`?`) en Kotlin para habilitar dinámicamente los botones científicos al girar la pantalla.
* 🔄 **Persistencia de Estado (`onSaveInstanceState`):** Conservación íntegra de los operandos, el operador activo y el historial al rotar el dispositivo entre vertical y horizontal.
* ➕ **Modo Básico (Vertical):** Operaciones aritméticas (`+`, `-`, `×`, `÷`), cálculo inteligente de porcentajes (`%`), cambio de signo (`+/-`), decimales, borrado dígito a dígito (`⌫`) y reinicio (`AC`).
* 🔬 **Modo Científico (Horizontal):** Funciones trigonométricas en grados (`sin`, `cos`, `tan`), potencias (`x²`, `x^y`), raíz cuadrada (`√`), logaritmos (`log`, `ln`), factorial (`n!`) y constante `π`.
* 🎨 **Interfaz Material Design:** Botonera proporcional con `ConstraintLayout`, estilos personalizados para `MaterialButton` y texto autoajustable (`autoSizeTextType="uniform"`) en el display principal.
* 🛡️ **Control de Errores:** Validación de división por cero, raíces/logaritmos fuera de dominio, límite de 15 dígitos y formateo limpio de resultados decimales.

## 📂 Estructura del Proyecto

* **`Calculadora.kt`:** Clase de lógica.
* **`MainActivity.kt`:** Gestión de eventos de interfaz.
* **`res/layout` & `res/layout-land`:** Interfaces XML para orientación vertical y horizontal con `MaterialButton` y estilos centralizados (`themes.xml`, `colors.xml`).

## 🛠️ Tecnologías Utilizadas

* Kotlin
* Android SDK & Android Studio
* Material Components (`MaterialButton`) & `ConstraintLayout`
* XML Layouts (Cualificación de recursos)
* Librería `kotlin.math` & `java.text.DecimalFormat`

## 📸 Capturas de la Aplicación

<img width="410" height="876" alt="Captura de pantalla 2026-11-27 a las 21 49 27" src="https://github.com/user-attachments/assets/e5141063-355a-49ca-9d2e-76e92ada78f7" />
<img width="944" height="434" alt="Captura de pantalla 2026-11-27 a las 21 49 51" src="https://github.com/user-attachments/assets/a11e9913-5508-455f-b2b2-f0d0bb66dbe4" />
<img width="398" height="883" alt="Captura de pantalla 2026-11-27 a las 21 49 39" src="https://github.com/user-attachments/assets/d992ce1a-7cd8-4e97-b253-76985e1e6ce5" />

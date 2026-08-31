# 📱 Android Contacts Manager

Aplicación móvil nativa para Android desarrollada con arquitectura moderna, enfocada en la gestión eficiente de contactos, persistencia de datos local y manejo de hardware multimedia.

---
### 📸 Capturas de Pantalla

<p align="center">
  <img src="https://github.com/user-attachments/assets/ed680b71-5a70-48aa-bec2-b54dc03ab7de" width="240" alt="Directorio Principal" />
  &nbsp;&nbsp;&nbsp;
  <img src="https://github.com/user-attachments/assets/c47c24f7-bb7a-453d-994c-82f89abcf176" width="245" alt="Detalle de Contacto" />
  &nbsp;&nbsp;&nbsp;
  <img src="https://github.com/user-attachments/assets/67d576c8-8372-47f0-8923-227057995dee" width="237.5" alt="Formulario de Edición" />
</p>

### 🚀 Características Principales

* **Persistencia Local:** Almacenamiento estructurado de datos utilizando **Room Database (SQLite)**.
* **Multimedia Avanzada:** Integración con la cámara y galería del dispositivo, incluyendo recorte circular y función de zoom para avatares.
* **Seguridad de Archivos:** Implementación de `FileProvider` para la manipulación segura de URIs de imágenes.
* **Experiencia de Usuario (UX):** Listado con ordenamiento alfabético insensible a mayúsculas y filtrado dinámico mediante barra de búsqueda en tiempo real.
* **Integración del Sistema:** Uso de `Intents` nativos para llamadas telefónicas y envío directo de correos electrónicos.

---

### 🛠️ Stack Tecnológico

* **Lenguaje:** Kotlin
* **UI Toolkit:** Jetpack Compose (Material 3)
* **Persistencia:** Room SQLite
* **Librerías Clave:**
  * **Coil:** Carga y renderizado asíncrono de imágenes.
  * **CanHub Cropper:** Procesamiento y recorte de fotografías.
  * **Navigation Compose:** Gestión desacoplada del flujo de pantallas.

---

### 📱 Vistas de la Aplicación

1. **Directorio Principal:** Organización de contactos por secciones alfabéticas con búsqueda reactiva.
2. **Detalle de Contacto:** Visualización de información extendida y accesos directos de comunicación.
3. **Editor de Perfil / Contacto:** Formulario de captura con validaciones y editor de imagen integrado.

---

### 💻 Instalación y Ejecución

1. Clona el repositorio:
   ```bash
   git clone [https://github.com/ivancontreras-m/android-contacts-manager.git](https://github.com/ivancontreras-m/android-contacts-manager.git)

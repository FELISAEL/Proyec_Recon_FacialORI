# 🧠 Sistema de Control de Accesos con Reconocimiento Facial

Este proyecto es un sistema inteligente de control de accesos que utiliza reconocimiento facial en tiempo real para validar la entrada y salida de empleados. El sistema registra los accesos válidos y los intentos fallidos, y permite la gestión administrativa desde una interfaz web moderna y funcional.

---

## 🎯 Funcionalidades Principales

- Reconocimiento facial en vivo mediante cámara.
- Registro automático de:
  - ✅ Entradas y salidas válidas.
  - ❌ Intentos fallidos de acceso (persona no autorizada).
- Registro manual de entradas (por parte del administrador).
- Visualización de reportes con filtros por nombre y fecha.
- Edición y eliminación de registros desde la web.
- División de roles por áreas: **Administración** y **Operativo**.
- Sistema de estadísticas en tiempo real.
- Exportación a PDF de los reportes.
- Uso de sonidos para notificación (alertas sonoras).

---

## 🛠️ Tecnologías Utilizadas

### Backend
- **Java** con **Spring Boot** (API REST)
- **SQL Server** como base de datos
- **Stored Procedures** para operaciones CRUD

### Frontend
- **HTML5 + CSS3 + Bootstrap 4.6**
- **JavaScript (puro + jQuery)**
- **Modal y tablas dinámicas**
- **jsPDF** para exportar PDF

### Reconocimiento Facial
- **Python 3.10+**
- **Flask** (servidor local para comunicación con el backend)
- **OpenCV** instalar
- **dlib**
- **face_recognition** instalar
- **NumPy**    instalar
- **winsound** (alertas sonoras)
- **Pillow** (procesamiento de imágenes)
- **unicodedata** (para normalizar texto)
- **requests** (comunicación con la API)

---

## 📁 Estructura del Proyecto


PRUEBA DE LOGIN/
├── pycache/ # Archivos cacheados por Python
├── img/ # Imágenes usadas en el frontend
├── node_modules/ # Dependencias de Node.js
├── Acceso_actualiza_diario.html # Reporte diario de accesos válidos
├── AdminApp.py # Posible archivo principal para app Flask
├── captura_flask.py # Captura y servidor Flask
├── confirmar_codigo.html # Validación de código enviado al correo
├── controlador_arduino.py # Controla el LED/buzzer con Arduino
├── index.html # Pantalla de bienvenida o login
├── Ingresos_falllidos.html # Vista de intentos fallidos
├── Intentos_fallidoz_hoy.html # Detalle diario de intentos fallidos
├── login_admin.html # Pantalla de login del administrador
├── main.py # Archivo principal de arranque
├── Operativos.html # Gestión de puestos operativos
├── package.json # Configuración del proyecto Node.js
├── package-lock.json # Lockfile de dependencias
├── panel_admin.html # Panel de administración
├── Puestos_administracion.html # Gestión de puestos administrativos
├── README.md # Documentación del proyecto
├── reconocimiento.html # Interfaz HTML del reconocimiento
├── reconocimiento.py # Reconocimiento facial principal
├── ReconocimientoArduino.py # Reconocimiento + control físico (Arduino)
├── reconocimiento_gui_opencv.py # GUI alterna para visualización con OpenCV
├── recuperar.html # Recuperar contraseña (pantalla)
├── registrar_admin.html
├── RegistroActDiario.html
├── reportes.html
├── restablecer_contraseña.html
├── ver_empleados.html


## 🚀 Cómo Ejecutar el Proyecto

1. **Instalar dependencias de Python:**

```bash

# Instalar dependencias
pip install -r requirements.txt

# Ejecutar el reconocimiento facial
python reconocimiento.py

# Ejecutar el registro
python registrar_gui.py

## 👤 Créditos

Desarrollado con ❤️🧠 por **Félix Tinay**

Proyecto académico con fines de aprendizaje y demostración.


##aqui en esta direccion esta el backend
C:\Users\felix\Downloads\backendRecon
##utlizarlo en intelling




vamos a utilizar el sqp32 como reeeplazo del arduino
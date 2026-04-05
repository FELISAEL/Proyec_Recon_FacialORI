⚙️ BackendRecon - API REST para Control de Accesos
Este es el backend del sistema de reconocimiento facial, desarrollado en Java con Spring Boot. Gestiona los accesos, 
empleados, administradores e intentos fallidos, y expone una API REST que se comunica con el frontend y con los scripts
de reconocimiento facial en Python.

🧰 Tecnologías y Herramientas
Java 17+

Spring Boot 3

Maven

Spring Web

Spring Data JDBC / JPA

SQL Server como base de datos

Stored Procedures para operaciones CRUD

Postman para pruebas de API (opcional)

📁 Estructura del Proyecto
pgsql
Copiar
Editar
backendRecon/
├── src/
│   ├── main/
│   │   ├── java/             # Código fuente (controladores, servicios, repositorios)
│   │   └── resources/        # application.properties, archivos de configuración
│   └── test/java/            # Pruebas unitarias o de integración
├── pom.xml                   # Archivo de configuración de Maven
├── mvnw / mvnw.cmd           # Wrapper de Maven
├── .gitignore
└── README.md                 # Documentación del proyecto
🔌 Endpoints más comunes
Puedes probarlos con Postman o desde el frontend en HTML/JS.

GET /api/accesos - Listar accesos

POST /api/accesos - Registrar nuevo acceso

PUT /api/accesos - Modificar acceso existente

DELETE /api/accesos/{id} - Eliminar acceso

GET /api/intentos/hoy - Contar intentos fallidos de hoy

GET /api/accesos/estadisticas - Mostrar resumen del día

(estos varían según cómo estructuraste tus controladores, se pueden ampliar si me das más detalles)

⚙️ Configuración
Asegúrate de definir tu conexión a base de datos en src/main/resources/application.properties, por ejemplo:

properties
Editar
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=dbreconFacial
spring.datasource.username=sa
spring.datasource.password=tu_clave
spring.datasource.driver-class-name=com.microsoft.sqlserver.jdbc.SQLServerDriver
spring.jpa.hibernate.ddl-auto=none
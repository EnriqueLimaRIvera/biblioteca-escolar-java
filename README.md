# 📚 Sistema de Gestión de Biblioteca Escolar

Sistema de escritorio desarrollado en Java con interfaz gráfica (Swing) para la administración completa de una biblioteca escolar. Incluye gestión de libros, autores, préstamos, usuarios y conexión a base de datos SQL Server mediante arquitectura cliente-servidor con sockets.

---

## 🖥️ Capturas de pantalla

> *(Agrega aquí screenshots de tu aplicación corriendo)*

---

## 🚀 Funcionalidades

- 🔐 **Login con autenticación** — Validación de usuarios con contraseña contra base de datos
- 📖 **Gestión de Libros** — Alta, baja, modificación y consulta de libros
- 👤 **Gestión de Autores** — Registro y administración de autores
- 🏢 **Gestión de Editoriales** — Control de editoriales registradas
- 🗂️ **Categorías** — Clasificación de libros por categoría
- 📋 **Ejemplares** — Control de ejemplares físicos disponibles
- 🔄 **Préstamos** — Registro y seguimiento de préstamos activos
- 👥 **Usuarios** — Administración de usuarios del sistema y tipos de usuario
- 🌐 **Arquitectura Cliente-Servidor** — Comunicación vía sockets TCP en puerto 12502
- ⚙️ **Procedimientos Almacenados** — Lógica de negocio implementada en SQL Server

---

## 🛠️ Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Java (JDK) | Lenguaje principal del proyecto |
| Java Swing | Interfaz gráfica de escritorio |
| NetBeans IDE 19 | Entorno de desarrollo |
| SQL Server | Base de datos relacional |
| JDBC (sqljdbc4) | Conexión Java ↔ SQL Server |
| Sockets TCP | Comunicación cliente-servidor |
| Stored Procedures | Lógica de negocio en BD |

---

## 📁 Estructura del proyecto

```
BIBLIOTECA_ESCUELA/
├── src/
│   ├── ConnectC.java          # Cliente socket - comunicación con servidor
│   ├── ConexionInserts.java   # Manejo de inserciones a BD
│   ├── LOGIN.java             # Pantalla de inicio de sesión
│   ├── MENU.java              # Menú principal
│   ├── INICIO.java            # Pantalla de inicio
│   ├── LIBRO.java             # CRUD de libros
│   ├── AUTOR.java             # CRUD de autores
│   ├── EDITORIAL.java         # CRUD de editoriales
│   ├── CATEGORIA.java         # CRUD de categorías
│   ├── EJEMPLAR.java          # CRUD de ejemplares
│   ├── PRESTAMO.java          # Gestión de préstamos
│   ├── USUARIO.java           # CRUD de usuarios
│   ├── NUEVO_USUARIO.java     # Registro de nuevos usuarios
│   ├── TIPO_USUARIO.java      # Tipos de usuario del sistema
│   ├── LIBRO_AUTOR.java       # Relación libro-autor
│   └── ACERCA_DE.java         # Información del sistema
├── CONEXION/
│   └── src/Conexion.java      # Servidor socket
├── BIBLIOTECA_ESCUELA_8°_EXAMEN.sql  # Script de base de datos
├── CRUD Y PROCEDIMIENTOS.sql         # Procedimientos almacenados
└── INSERTS.sql                       # Datos de prueba
```

---

## ⚙️ Requisitos previos

- Java JDK 8 o superior
- NetBeans IDE 19 (recomendado)
- SQL Server 2017 o superior
- Driver JDBC: `sqljdbc4.jar` (incluido en `/dist/lib/`)

---

## 🔧 Instalación y configuración

### 1. Clonar el repositorio
```bash
git clone https://github.com/EnriqueLimaRIvera/biblioteca-escolar.git
cd biblioteca-escolar
```

### 2. Configurar la base de datos
1. Abre SQL Server Management Studio
2. Ejecuta el script `BIBLIOTECA_ESCUELA_8°_EXAMEN.sql` para crear la BD y tablas
3. Ejecuta `CRUD Y PROCEDIMIENTOS.sql` para crear los procedimientos almacenados
4. Ejecuta `INSERTS.sql` para cargar datos de prueba

### 3. Configurar la conexión
Modifica la cadena de conexión en `CONEXION/src/Conexion.java` con tus credenciales:
```java
String servidor = "localhost";
String baseDatos = "BIBLIOTECA_ESCUELA";
String usuario = "tu_usuario";
String password = "tu_contraseña";
```

### 4. Ejecutar el servidor primero
Abre el proyecto **CONEXION** en NetBeans y ejecútalo. El servidor escuchará en el puerto **12502**.

### 5. Ejecutar el cliente
Abre el proyecto **BIBLIOTECA_ESCUELA** en NetBeans y ejecútalo.

---

## 👤 Credenciales de prueba

Una vez cargados los INSERTS, puedes ingresar con los usuarios registrados en la base de datos. El sistema carga los usuarios disponibles automáticamente en el combo del login.

---

## 📌 Lo que aprendí con este proyecto

- Implementación de arquitectura cliente-servidor con **Sockets TCP en Java**
- Diseño y desarrollo de **interfaces gráficas con Java Swing**
- Creación de **procedimientos almacenados** en SQL Server
- Conexión Java ↔ SQL Server con **JDBC**
- Manejo de **CRUD completo** para múltiples entidades relacionadas
- Diseño de **base de datos relacional** normalizada

---

## 📄 Documentación

El archivo `PROYECTO 1.pdf` incluye la documentación completa del sistema: diagramas, modelo entidad-relación y especificaciones.

---

## 👨‍💻 Autor

**Enrique Lima Rivera**
- GitHub: [@EnriqueLimaRIvera](https://github.com/EnriqueLimaRIvera)
- LinkedIn: [Enrique Lima Rivera](https://www.linkedin.com/in/enrique-lima-rivera)
- Email: enriquelimauv@gmail.com

---

## 📜 Licencia

Este proyecto fue desarrollado con fines académicos como parte de la carrera de Ingeniería en Sistemas Computacionales en Universidad Victoria.

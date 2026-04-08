# Sistema de Control de Acceso a Laboratorio

## Descripción del sistema
Este proyecto consiste en una aplicación desarrollada en Java para gestionar el ingreso y salida de usuarios en un laboratorio técnico. El sistema permite registrar usuarios, controlar sus accesos al laboratorio, consultar historiales de ingreso y salida, calcular el tiempo total de permanencia dentro del laboratorio y exportar reportes en formato PDF.

La aplicación fue construida siguiendo una arquitectura por capas, separando claramente las responsabilidades entre entidades, acceso a datos, lógica de negocio, presentación y utilidades. La persistencia se realiza mediante archivos de texto `.txt`, sin utilizar bases de datos.

## Objetivo
Brindar un sistema funcional y organizado que permita controlar el acceso a un laboratorio de manera confiable, validando situaciones incorrectas como entradas duplicadas o salidas sin entrada previa, y generando reportes útiles para el seguimiento de usuarios.

## Funcionalidades principales
- Registro de usuarios
- Consulta de usuarios registrados
- Eliminación de usuarios
- Registro de entrada al laboratorio
- Registro de salida del laboratorio
- Historial de accesos por usuario
- Cálculo del tiempo total de permanencia en el laboratorio
- Interfaz gráfica en Java Swing
- Selección de usuarios desde tabla
- Exportación de reportes individuales a PDF
- Integración de logo en la interfaz y ventana del sistema

## Requerimientos funcionales cubiertos
El sistema permite:

### Gestión de usuarios
- Registrar usuarios con:
  - ID
  - Nombre
  - Rol (`Estudiante` o `Docente`)
- Consultar usuarios
- Eliminar usuarios

### Registro de accesos
- Registrar entrada al laboratorio
- Registrar salida del laboratorio
- Evitar salida sin entrada previa
- Evitar doble entrada sin salida previa

### Reportes
- Mostrar historial de accesos por usuario
- Mostrar tiempo total dentro del laboratorio
- Exportar información del usuario a PDF

## Arquitectura del proyecto
El proyecto fue desarrollado utilizando una arquitectura por capas:

### 1. Entidades
Contiene las clases que representan la información del sistema.
- `Usuario`
- `Acceso`

### 2. AccesoDatos
Contiene las clases encargadas de leer y escribir información en archivos de texto.
- `UsuarioDAO`
- `AccesoDAO`

### 3. LogicaNegocio
Contiene las reglas del sistema y las validaciones.
- `UsuarioService`
- `AccesoService`

### 4. Presentacion
Contiene la interfaz del usuario.
- `MainGUI`
- `VentanaPrincipal`
- `MenuConsola` (versión inicial de respaldo)
- `Main` (versión inicial de respaldo)

### 5. Util
Contiene clases auxiliares.
- `PdfExporter`
- `IconoUtil`

### 6. Recursos
Contiene las imágenes del sistema.
- `logo_16x16.png`
- `logo_32x32.png`
- `logo_64x64.png`
- `logo_128x128.png`
- `logo_256x256.png`

## Estructura del proyecto
```text
SistemaControlAccesoLaboratorio
└─ Source Packages
   ├─ laboratorio.accesodatos
   │  ├─ UsuarioDAO.java
   │  └─ AccesoDAO.java
   ├─ laboratorio.entidades
   │  ├─ Usuario.java
   │  └─ Acceso.java
   ├─ laboratorio.logicanegocio
   │  ├─ UsuarioService.java
   │  └─ AccesoService.java
   ├─ laboratorio.presentacion
   │  ├─ MainGUI.java
   │  ├─ VentanaPrincipal.java
   │  ├─ Main.java
   │  └─ MenuConsola.java
   ├─ laboratorio.util
   │  ├─ PdfExporter.java
   │  └─ IconoUtil.java
   └─ laboratorio.recursos
      ├─ logo_16x16.png
      ├─ logo_32x32.png
      ├─ logo_64x64.png
      ├─ logo_128x128.png
      └─ logo_256x256.png

Persistencia

La información del sistema se almacena en archivos .txt:

usuarios.txt
accesos.txt
Formato de usuarios.txt

Cada línea representa un usuario:
1|Christopher Phillips|Estudiante
2|María López|Docente

Formato de accesos.txt

Cada línea representa un acceso:
1|2026-04-07T18:39:48|2026-04-07T18:41:00
2|2026-04-07T19:00:00|

Si la salida está vacía, significa que el usuario tiene un acceso abierto.

Validaciones implementadas

El sistema valida correctamente los siguientes casos:

No permite registrar usuarios con ID duplicado
No permite registrar usuarios con nombre vacío
No permite registrar usuarios con rol inválido
No permite registrar entradas para usuarios inexistentes
No permite registrar doble entrada sin salida previa
No permite registrar salida sin entrada previa
No permite registrar salida para usuarios inexistentes
No permite IDs menores o iguales a cero
Tecnologías utilizadas
Java
Java Swing
NetBeans
Java with Ant
Archivos .txt
iTextPDF 5.5.12
Programación orientada a objetos
Arquitectura por capas
Cómo ejecutar el proyecto
Opción principal: interfaz gráfica
Abrir el proyecto en NetBeans.
Verificar que la librería de iTextPDF esté agregada al proyecto.
Compilar el proyecto.
Ejecutar la clase:
laboratorio.presentacion.MainGUI

Librerías externas

Para la exportación a PDF se utilizó la librería:

itextpdf-5.5.12.jar

Esta librería debe estar agregada en Libraries dentro del proyecto de NetBeans.

Uso general del sistema
Gestión de usuarios

En la pestaña Usuarios es posible:

registrar un nuevo usuario
eliminar un usuario existente
consultar todos los usuarios
seleccionar un usuario desde la tabla
exportar el reporte de un usuario a PDF
Gestión de accesos

En la pestaña Accesos es posible:

registrar la entrada al laboratorio
registrar la salida del laboratorio
Reportes

En la pestaña Reportes es posible:

consultar el historial de accesos de un usuario
consultar el tiempo total acumulado dentro del laboratorio
Exportación a PDF

El sistema permite exportar un reporte individual de un usuario en formato PDF.

El reporte incluye:

información del usuario
historial de accesos
tiempo total dentro del laboratorio
Evidencia de separación por capas

La capa de presentación no accede directamente a la capa de acceso a datos.
Toda interacción se realiza por medio de las clases de lógica de negocio:

UsuarioService
AccesoService

Esto asegura una estructura más limpia, organizada y mantenible.

Posibles mejoras futuras
edición de usuarios
filtro de reportes por fecha
exportación de todos los usuarios
estilos visuales más avanzados
validación gráfica más detallada
empaquetado como aplicación distribuible
Autor

Christopher Phillips Arroyo

Curso

Programación III

Observación final

Este proyecto fue desarrollado como examen práctico final, cumpliendo con los requerimientos de arquitectura por capas, persistencia en archivos, validaciones de negocio, documentación, control de versiones y uso justificado de inteligencia artificial.
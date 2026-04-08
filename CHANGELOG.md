
---

# `CHANGELOG.md`

```md id="0kwdxz"
# CHANGELOG

Todos los cambios importantes realizados en el proyecto se documentan en este archivo.

---

## v1.0 - Creación de entidades
### Agregado
- Se creó la entidad `Usuario`
- Se creó la entidad `Acceso`
- Se definió la estructura inicial del proyecto
- Se organizaron los paquetes base del sistema
- Se planteó la arquitectura por capas

### Resultado
Se estableció la base del modelo del sistema y la distribución inicial de responsabilidades.

---

## v1.1 - Implementación de acceso a datos
### Agregado
- Se implementó `UsuarioDAO`
- Se implementó `AccesoDAO`
- Se creó la persistencia en archivos `usuarios.txt` y `accesos.txt`
- Se incorporó creación automática de archivos si no existían
- Se definieron métodos para guardar, listar, buscar y actualizar información

### Resultado
El sistema comenzó a almacenar información persistente sin utilizar base de datos.

---

## v1.2 - Lógica de negocio
### Agregado
- Se implementó `UsuarioService`
- Se implementó `AccesoService`
- Se agregaron validaciones de negocio para usuarios
- Se agregaron validaciones de acceso al laboratorio
- Se incorporó el cálculo de tiempo total por usuario

### Validaciones implementadas
- ID duplicado
- nombre vacío
- rol inválido
- entrada duplicada
- salida sin entrada previa
- usuario inexistente

### Resultado
El sistema comenzó a controlar correctamente las reglas del negocio.

---

## v1.3 - Validaciones y pruebas
### Agregado
- Se implementó `MenuConsola`
- Se implementó `Main`
- Se probaron casos válidos e inválidos
- Se validó el historial de accesos
- Se validó el cálculo de tiempo total
- Se ajustó el cálculo del tiempo total para mostrar horas, minutos y segundos

### Resultado
Se comprobó que la lógica del sistema funcionara correctamente antes de migrar a interfaz gráfica.

---

## v1.4 - Interfaz gráfica
### Agregado
- Se implementó `MainGUI`
- Se implementó `VentanaPrincipal`
- Se creó una interfaz gráfica en Java Swing
- Se agregaron pestañas para usuarios, accesos y reportes
- Se agregó tabla de usuarios
- Se incorporó selección de usuario desde la interfaz

### Resultado
El sistema pasó de una versión por consola a una interfaz más amigable, funcional y presentable.

---

## v1.5 - Exportación a PDF y recursos visuales
### Agregado
- Se implementó `PdfExporter`
- Se agregó exportación de reportes individuales a PDF
- Se implementó `IconoUtil`
- Se integró logo en la barra de la ventana
- Se integró logo en el encabezado de la interfaz
- Se agregaron recursos gráficos del sistema

### Resultado
Se mejoró la presentación general del proyecto y se agregó una funcionalidad adicional útil para reportes.

---

## v1.6 - Ajustes finales
### Ajustado
- Se corrigieron rutas de recursos gráficos
- Se mejoró la carga de íconos del sistema
- Se revisó la coherencia entre capas
- Se actualizó la documentación final
- Se dejó lista la entrega del examen

### Resultado
El proyecto quedó funcional, documentado y preparado para su presentación final.


# Documento: Descripción del proyecto (README sugerido)

## Obligatorio DDA — Sistema de Gestión de Peajes (Obligatorioda)

### Resumen
Aplicación web backend en Java / Spring Boot para gestionar tránsitos en puestos de peaje. Permite emular y registrar tránsitos, aplicar tarifas y bonificaciones, administrar propietarios y vehículos, y enviar notificaciones según el patrón Observer.

### Tecnologías
- Java 17+ (revisar `pom.xml`)
- Spring Boot
- Maven (incluye `mvnw` / `mvnw.cmd`)

### Estructura del proyecto (ubicaciones clave)
- `src/main/java/edu/ort/da/obligatorioda/` — código fuente principal
  - `controladores/` — endpoints REST (ej. `ControladorEmularTransito`, `ControladorCambiarEstadoPropietario`)
  - `servicio/` — fachada y servicios de dominio (`Fachada`, `SistemaTransito`, `SistemaEstado`, `SistemaUsuario`)
  - `dominio/` — modelos del dominio (subpaquetes: `transito`, `puesto`, `usuario`, `vehiculo`, `bonificacion`, `observer`)
  - `dtos/` — objetos de transferencia hacia/desde la vista
- `src/main/resources/static/` — páginas HTML y JS estático (UI mínima)
- `DatosDePrueba.java` — inicializa datos de ejemplo (puestos, tarifas, estados, usuarios)
- `application.properties` — configuración de Spring Boot

### Endpoints y vistas principales
- UI estática en `/` y páginas en `/emularTransito.html`, `/cambiarEstado.html`, etc.
- Endpoints REST usados por la UI (ejemplos):
  - `GET /emularTransito/vistaConectada` — inicializar datos para emular tránsito
  - `POST /emularTransito/emularTransito` — emular/crear un tránsito
  - `GET /cambiarEstadoPropietario/vistaConectada` — inicializar vista para cambiar estado
  - `POST /cambiarEstadoPropietario/cambiarEstado` — cambiar el estado de un propietario

> Nota: Los controladores devuelven listas de `Respuesta` (wrapper) que la UI consume via JS.

### Instrucciones para ejecutar (Windows — PowerShell)
Desde la carpeta del módulo `obligatorioda`:

```powershell
cd "c:\Users\Usuario\Desktop\Obligatorio-DDA\DA-2025-Agosto-N4C-323291-339537\obligatorioda"
.\mvnw.cmd clean package
.\mvnw.cmd spring-boot:run
```

Alternativa si tienes Maven instalado:

```powershell
mvn clean package -DskipTests
java -jar target\obligatorioda-0.0.1-SNAPSHOT.jar
```
(Ajusta el nombre del JAR según lo que genere tu `pom.xml`.)

### Notas técnicas y recomendaciones
- Fechas: hay mezcla de `java.util.Date` y `java.time.LocalDateTime`. Se recomienda unificar a `java.time` (recomendado `LocalDateTime`/`Instant`) y adaptar los DTOs a `DateTimeFormatter`.
- Observer: cuando se crea un `Transito` se notifica a los observadores del `Propietario` (llamadas a `propietario.avisar(...)`).
- Validaciones: algunos controladores ya lanzan `PeajeException` para entradas inválidas; se pueden mejorar los mensajes y códigos HTTP.
- Testeo: agregar pruebas unitarias para `SistemaTransito`, `Propietario` y las bonificaciones.

### Datos de prueba
`DatosDePrueba` crea estados (`Habilitado`, `Penalizado`, `Suspendido`), puestos, tarifas y usuarios. Útil para desarrollo y pruebas manuales.

### Tareas sugeridas / Próximos pasos
- Unificar el manejo de fechas a `java.time`.
- Añadir pruebas unitarias y de integración.
- Documentar todos los endpoints REST y su payload (usar Swagger/OpenAPI).
- Mejorar manejo de errores y respuestas HTTP en controladores.

---

Si quieres, puedo generar un README limpio y completo reemplazando este archivo, o crear un `README_PROYECTO.md` separado con la versión final. Dime cuál prefieres.
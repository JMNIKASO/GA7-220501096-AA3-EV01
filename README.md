# API PQRS - Usuarios

Resumen de pasos para configurar, ejecutar y probar la API de `usuarios`.

1) Crear la base de datos (ejecutar en MariaDB / MySQL):

```sql
CREATE DATABASE bdpqrsej CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bdpqrsej;
-- La tabla se crea automáticamente por JPA (ddl-auto: update)
```

2) Configuración importante
- Archivo: `src/main/resources/application.yaml` contiene la conexión:

- `spring.datasource.url`: `jdbc:mariadb://localhost:3306/bdpqrsej`
- `spring.datasource.username`: `root`
- `spring.datasource.password`: `JacMar1953`
- `spring.jpa.hibernate.ddl-auto: update` (crea/actualiza la tabla según la entidad)

3) Endpoints REST (probados con POSTMAN)
- GET `/api/` : punto de entrada de la API
- GET `/api/usuarios` : listar todos
- GET `/api/usuarios/{id}` : obtener por ID
- POST `/api/usuarios` : crear (envíe JSON con campos; `usuConsecutivo` se genera)
- PUT `/api/usuarios/{id}` : actualizar (reemplaza con el JSON enviado)
- DELETE `/api/usuarios/{id}` : eliminar

Ejemplo JSON para crear/actualizar:

```json
{
  "tpd": 0,
  "identificacion": "12345678",
  "primerApellido": "Perez",
  "segundoApellido": "Gomez",
  "primerNombre": "Juan",
  "segundoNombre": "Carlos",
  "fechaNacimiento": "1980-05-01",
  "sexo": "M",
  "activo": "S"
}
```

4) Página visual
- URL: `http://localhost:8080/usuarios` muestra la lista renderizada con Thymeleaf.

5) Ejecutar la aplicación
- Desde la raíz del proyecto:

```powershell
mvnw spring-boot:run
```

o construir el `war` y desplegar:

```powershell
mvnw package
java -jar target/api-0.0.1-SNAPSHOT.war
```

6) Notas y documentación adicional
- La entidad JPA `Usuario` mapea exactamente la estructura solicitada y, con `ddl-auto: update`, creará la tabla `usuariosbd` la primera vez que arranque la app.
- Índices `idx_identificacion` y `idx_apellido_nombre` están declarados en la entidad.

## 📮 Colección Postman

Se incluye una colección completa con **10 peticiones CRUD y tests automatizados**:

### Archivos incluidos
- **`postman_collection.json`**: Colección con todas las peticiones y tests
- **`postman_environment.json`**: Variables de entorno preconfiguradas (baseUrl, IDs de usuarios)
- **`POSTMAN_GUIDE.md`**: Guía detallada para usar Postman (aplicación web/desktop)
- **`VSCODE_POSTMAN_EXTENSION_GUIDE.md`**: Guía para usar la extensión Postman en VS Code

### Inicio rápido con Postman Extension en VS Code

1. En VS Code → Extensions → Instala **"Postman for VS Code"**
2. Abre la extensión (icono de Postman en la barra lateral)
3. **Collections** → **Import** → selecciona `postman_collection.json`
4. **Environments** → **Import** → selecciona `postman_environment.json`
5. Selecciona el environment en el dropdown superior
6. Ejecuta las peticiones en orden (haz clic en cada una → Send)
7. Observa los tests en la pestaña **Test Results**

Ver [VSCODE_POSTMAN_EXTENSION_GUIDE.md](VSCODE_POSTMAN_EXTENSION_GUIDE.md) para instrucciones detalladas.

# Guía de uso - Colección Postman PQRS Usuarios

## 📋 Descripción

Esta colección contiene **10 peticiones CRUD con tests automatizados** para validar la API Usuarios. Los tests verifican códigos HTTP, estructuras de datos y comportamientos esperados.

## 🚀 Pasos iniciales

### 1. Importar la colección en Postman

- Abre **Postman**
- Click en **Import** (arriba a la izquierda)
- Selecciona el archivo `postman_collection.json` desde tu directorio local
- La colección se importará con el nombre "PQRS Usuarios - Collection con Tests"

### 2. Configurar variables de entorno

La colección usa una variable `{{baseUrl}}` precargada con `http://localhost:8080`. Si tu servidor está en otro puerto, actualiza:

- **En la colección**: Tab "Variables" → modifica `baseUrl` al valor correcto

### 3. Verificar que la API está corriendo

```powershell
# Desde la raíz del proyecto
.\mvnw spring-boot:run
```

Espera hasta ver: `Started ApiApplication in X.XXX seconds`

## ✅ Ejecución de pruebas

### Opción A: Ejecutar peticiones individuales

1. Selecciona una petición del listado
2. Click **Send**
3. Observa la respuesta en la sección inferior
4. En la pestaña **Tests**, verás los resultados (`✓` = passou, `✗` = falló)

### Opción B: Ejecutar la colección completa (recomendado)

1. Click derecho sobre la colección "PQRS Usuarios - Collection con Tests"
2. Selecciona **Run collection**
3. En la ventana "Collection Runner":
   - Verifica que el `baseUrl` sea correcto
   - Click **Run PQRS Usuarios - Collection con Tests**

Esto ejecutará las 10 peticiones en orden y mostrará un reporte completo de tests.

## 📊 Resultados esperados

| Petición | Status | Tests | Notas |
|----------|--------|-------|-------|
| 1 - Listar usuarios | 200 | ✓ Debe ser array | Válido si la BD está vacía o con datos |
| 2 - Crear Juan | 201 | ✓ ID generado | Guarda `usuario_id_1` para usar después |
| 3 - Crear Maria | 201 | ✓ ID generado | Guarda `usuario_id_2` para usar después |
| 4 - Obtener por ID | 200 | ✓ Datos correctos | Usa ID guardado de petición 2 |
| 5 - Actualizar | 200 | ✓ Segundo nombre = "Alberto" | Usa ID guardado |
| 6 - Eliminar | 204 | ✓ Sin contenido | Usa ID guardado |
| 7 - Duplicado | 400/409 | ✓ Error esperado | Intenta crear con ID duplicada |
| 8 - Listar después | 200 | ✓ Array con datos | Maria debe seguir en la lista |
| 9 - Actualizar inexistente | 404 | ✓ No encontrado | ID falso: 9999 |
| 10 - Eliminar inexistente | 404 | ✓ No encontrado | ID falso: 9999 |

## 🔄 Flujo de peticiones

El orden recomendado es **secuencial** porque:

```
[1] Listar (vacío)
    ↓
[2] Crear Juan → guarda usuario_id_1
    ↓
[3] Crear Maria → guarda usuario_id_2
    ↓
[4] Obtener por ID (usa usuario_id_1)
    ↓
[5] Actualizar (usa usuario_id_1)
    ↓
[6] Eliminar (usa usuario_id_1)
    ↓
[7] Crear duplicado (falla, esperado)
    ↓
[8] Listar (debe mostrar Maria)
    ↓
[9] Actualizar inexistente (falla, esperado)
    ↓
[10] Eliminar inexistente (falla, esperado)
```

## 🧪 Entender los tests

Cada petición incluye un script de test similar a este:

```javascript
pm.test('Status 200 OK', function() {
  pm.response.to.have.status(200);
});

pm.test('Respuesta es un array', function() {
  pm.expect(pm.response.json()).to.be.an('array');
});
```

- **`pm.test()`**: Define una aseveración individual
- **`pm.response.to.have.status()`**: Valida el código HTTP
- **`pm.expect()`**: Valida estructuras o valores
- **`pm.environment.set()`**: Guarda variables para usar en peticiones posteriores

## 🔧 Troubleshooting

### "Cannot read property 'usuConsecutivo' of undefined"

**Causa**: La petición retornó un error en lugar de JSON válido.

**Solución**: Verifica que:
- La API esté corriendo (`.\mvnw spring-boot:run`)
- La BD esté creada: `CREATE DATABASE bdpqrsej`
- No haya errores en el servidor

### "UNIQUE constraint failed: IDENTIFICACION"

**Causa**: Intentaste crear un usuario con identificación duplicada.

**Solución**: 
- Esto es normal en la petición 7 (es un test de error esperado)
- Para ejecutar nuevamente desde cero, limpia la BD:
  ```sql
  DROP TABLE IF EXISTS usuariosbd;
  ```

### Status 404 en peticiones que esperaban 200

**Causa**: La variable `{{usuario_id_1}}` no se estableció (petición 2 falló).

**Solución**: Asegúrate de ejecutar las peticiones en orden.

## 📝 Exportar resultados

Si quieres generar un reporte:

1. En Postman, **Collection Runner** → botón **Export Results** (arriba a la derecha)
2. Selecciona formato **JSON** o **HTML**

## 🎯 Próximos pasos

Una vez validada la API con esta colección:

1. **Desarrollo**: Agrega más peticiones (búsquedas, filtros, etc.)
2. **CI/CD**: Integra `newman` para correr tests en pipeline:
   ```bash
   npm install -g newman
   newman run postman_collection.json -e postman_environment.json
   ```
3. **Documentación automática**: Usa Postman → **Generate API Documentation**

## ❓ Preguntas frecuentes

**¿Cómo cambiar el baseUrl?**
- Abre la colección → **Variables** → modifica `baseUrl`
- O pasa `-e environment.json` con Newman

**¿Puedo ejecutar solo algunas peticiones?**
- Sí, en **Collection Runner** desactiva las que no quieras

**¿Los tests se ejecutan automáticamente?**
- Sí, cada vez que haces **Send** o ejecutas la colección

---

**Última actualización**: Mayo 31, 2026  
**Versión colección**: 2.1.0  
**API Base**: `http://localhost:8080`

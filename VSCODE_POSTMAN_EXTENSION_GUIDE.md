# Usar Postman Extension en VS Code

## 📌 Instalación de la extensión

1. En VS Code, abre **Extensions** (Ctrl+Shift+X)
2. Busca **"Postman for VS Code"** (oficial de Postman)
3. Haz clic en **Install**
4. Una vez instalada, verás un icono de Postman en la barra lateral izquierda

## 🔑 Autenticación

1. Abre la extensión Postman (icono de Postman en la barra lateral)
2. Haz clic en **Sign in with Postman**
3. Inicia sesión con tu cuenta Postman (o crea una si no tienes)
4. Una vez autenticado, podrás acceder a tus colecciones

## 📂 Importar la colección localmente

Si no quieres conectar tu cuenta:

1. En la extensión Postman → **Collections**
2. Click en **Import** (icono de carpeta)
3. Selecciona `postman_collection.json` desde el repositorio
4. La colección se importará localmente

## 🚀 Ejecutar las peticiones

### Método 1: Una petición a la vez

1. Expande la colección en la lista del lado izquierdo
2. Haz clic en cualquier petición (ej: "1 - Listar usuarios")
3. En el panel central aparecerá la petición
4. Ajusta headers/body si es necesario
5. Haz clic en **Send** (botón azul)
6. La respuesta aparecerá debajo en la sección **Response**

### Método 2: Ejecutar toda la colección

1. Haz clic derecho sobre la colección
2. Selecciona **Run collection**
3. Se abrirá una ventana de ejecución secuencial
4. Los tests se ejecutarán automáticamente
5. Verás un resumen final con ✓/✗ para cada petición

## 📊 Ver resultados de tests

Después de ejecutar una petición:

1. En la sección **Response**, busca la pestaña **Test Results**
2. Allí verás cada aseveración:
   - ✓ (verde) = Test pasó
   - ✗ (rojo) = Test falló
3. Si un test falla, verá el detalles del error

### Ejemplo de resultado

```
✓ Status 200 OK
✓ Respuesta es un array
✓ Response time is less than 200ms
```

## 🔄 Usar variables de entorno

1. En la extensión Postman → **Environments** (si no ves, abre el menú)
2. Click en **Import** → selecciona `postman_environment.json`
3. En la parte superior de una petición, aparece un dropdown con "No Environment"
4. Selecciona **"PQRS Usuarios - Environment"**
5. Ahora las variables `{{baseUrl}}`, `{{usuario_id_1}}`, etc. se sustituirán automáticamente

## ✅ Flujo recomendado de pruebas

Ejecuta en este orden (especialmente si usas Collection Runner):

1. **Listar usuarios** (GET) → verifica que la lista existe
2. **Crear usuario - Juan** (POST) → guarda el ID
3. **Crear usuario - Maria** (POST) → guarda el ID
4. **Obtener por ID** (GET) → verifica datos de Juan
5. **Actualizar usuario** (PUT) → modifica a Juan
6. **Eliminar usuario** (DELETE) → borra a Juan
7. **Crear duplicado** (POST) → debe fallar
8. **Listar después de cambios** (GET) → solo Maria debe estar
9. **Actualizar inexistente** (PUT) → debe fallar
10. **Eliminar inexistente** (DELETE) → debe fallar

## 🎯 Troubleshooting en VS Code

### "Cannot find module 'postman'"
- No es problema de la extensión, es un error en los tests
- Verifica que la sintaxis de los tests sea correcta

### Las variables `{{baseUrl}}` no se reemplazan
- Asegúrate de haber seleccionado el environment correcto en el dropdown
- Si no ves el dropdown, recarga VS Code (Ctrl+Shift+P → "Reload Window")

### La respuesta muestra "Connection refused"
- Verifica que la API esté corriendo: `.\mvnw spring-boot:run`
- Confirma que `baseUrl` es `http://localhost:8080`

### Los tests no aparecen después de Send
- Haz clic en la pestaña **Test Results** en el panel de respuesta
- Si aún no ves nada, recarga la extensión (cierra y abre VS Code)

## 💡 Tips útiles

- **Copiar cURL**: Haz clic derecho en una petición → "Copy as cURL"
- **Duplicar petición**: Haz clic derecho → "Duplicate"
- **Ver historial**: En la extensión → **History** (historial de todas las peticiones ejecutadas)
- **Guardar respuesta**: En el panel de respuesta → botón "Save response"

## 📖 Documentación oficial

- [Postman VS Code Extension Docs](https://learning.postman.com/docs/tools-and-utilities/postman-extension-for-vs-code/)
- [Postman Testing Documentation](https://learning.postman.com/docs/writing-scripts/test-scripts/)

---

**Última actualización**: Mayo 31, 2026  
**Extensión**: Postman for VS Code

# Revisión del borrador SafePass (generado con Maypop.ai)

Fuentes revisadas:
- Documento: `C:\Users\Oscar Pulido\Downloads\Documentación Proyecto SafePass.docx`
- Código: `C:\Users\Oscar Pulido\Pictures\SafePass` (`backend/` y `frontend/`)

## 1. Qué sí está implementado

| Parte | Evidencia | Relación con la documentación |
| --- | --- | --- |
| Registro de equipo con datos del estudiante | `frontend/src/App.tsx` (`Equipment`: `serial`, `name`, `document`, `type`, `brand`, `code`) | Cubre parte de RF-01 y RF-02. |
| Plaqueta QR y descarga | `App.tsx` (`QrCode`, `qrUrl`, `download-link`) | RNF-011 menciona QR como extensión futura; aquí ya existe. |
| Control entrada/salida e historial | `App.tsx` (`Movement`, `action: 'Entrada'/'Salida'`, `at`) y clave `movements/` | RF-06 y parte de RF-012. |
| Consulta, edición y búsqueda | `App.tsx` (`filtered`, `editEquipment`) | RF-04 y RF-05. |
| Persistencia | `backend/.../RegistroController.java`, `RegistroService.java`, MongoDB | RF-05 depende de base de datos: presente. |
| Validación de clave y origen | `SolicitudRegistro.java`, `verificarOrigen` en `RegistroController.java` | RNF-07 parcial (evita claves inválidas). |

## 2. Diferencias importantes frente al documento

1. **No hay modelo de datos.** `backend/.../model/Registro.java` guarda `Map<String, Object>` bajo una clave `equipment/...` o `movements/...`. No existen clases `Aprendiz`, `Dispositivo`, `Celador`, ni relaciones. Por eso Visual Paradigm no puede generar un ERD desde el código actual: solo vería dos campos (`key`, `value`).
2. **Faltan campos pedidos en RF-01/RF-02:** `numero_ficha`, `programa`, `color` y `accesorios` no aparecen en el formulario ni en el documento persistente.
3. **No hay roles (RF-011 / RNF-06).** No hay `Usuario`, ni `Celador`, ni login. El `LEEME.md` lo advierte explícitamente: "no incluye cuentas ni permisos"; RF-010 (validación por celador con carné) no se puede cumplir.
4. **No hay puntos de acceso (RF-08).** El `LEEME.md` limita el servidor a `127.0.0.1`, así que no hay registros simultáneos desde varios puestos.
5. **El histórico no es inmutable (RNF-08).** Editar un equipo reescribe el mismo documento `equipment/<serie>`; los movimientos guardan nombre/documento/serie copiados al momento (`Movement`), lo cual es bueno, pero no hay entidad separada de "persona" ni garantía de base de datos.
6. **Integridad solo en el cliente.** `App.tsx` evita serie duplicada con `equipment.some(...)`, pero el backend `RegistroService.guardar` sobrescribe por clave y no valida unicidad de serie. MongoDB tampoco tiene índices únicos declarados en el código.
7. **"Dispositivos dentro" se calcula en frontend** a partir del último movimiento; no hay entidad/consulta que represente el estado "dentro" ni control de concurrencia entre una entrada y una salida simultáneas (RF-08 + RNF-02).
8. **El documento excluye GPS y biométricos**, pero no menciona QR en el alcance inicial; conviene decidir formalmente si la plaqueta QR se adopta como mecanismo oficial de identificación o se migra al carné del RF-010.

## 3. Recomendación

- Usar el modelo de esta carpeta (`SafePass-ModeloER`) como **modelo objetivo** y el ERD resultante como insumo para el diseño de la base de datos definitiva.
- Si se conserva MongoDB, convertir `Registro{key,value}` en documentos tipados equivalentes a estas entidades y crear índices únicos por `numero_serie` y `codigo_plaqueta`.
- Si se migra a PostgreSQL/MySQL, `schema.sql` ya está listo para crear el esquema y para importarlo en Visual Paradigm.
- Antes de cualquier despliegue institucional, atender autenticación, roles, cifrado y protección de datos (RNF-05/RNF-06), tal como indica el propio `LEEME.md`.

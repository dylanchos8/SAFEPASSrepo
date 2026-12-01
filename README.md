# SafePass - Diagrama de Clases

Proyecto Java para generar por ingeniería inversa el diagrama de clases UML de SafePass en Visual Paradigm.

## Estructura

- `src/main/java/co/edu/safepass/entity/`: 7 clases del diagrama (`Usuario`, `RolAdministrador`, `RolEstudiante`, `RolGuarda`, `Dispositivo`, `Accesorio`, `Registro`).
- `src/main/java/co/edu/safepass/services/`: 7 clases de servicio (`UsuarioService`, `RolAdministradorService`, `RolEstudianteService`, `RolGuardaService`, `DispositivoService`, `AccesorioService`, `RegistroService`).
- `schema.sql`: esquema SQL equivalente al diagrama.
- `DER.md`: vista ERD en Mermaid.

## Convenciones

- Identificadores en `camelCase`.
- Clases Java planas, sin anotaciones JPA, para que Visual Paradigm las importe como clases normales.
- Relaciones modeladas como atributos de objeto y colecciones `List`/`ArrayList` para que las asociaciones se visualicen correctamente.
- Métodos de negocio con implementaciones base/vacías para que el código compile.

## Visual Paradigm

1. En Visual Paradigm: **File > Import > Java Source...** o **Tools > Java > Import Source Code / Reverse Engineering Java**.
2. Seleccionar `src/main/java`.
3. El diagrama mostrará `co.edu.safepass.entity` y `co.edu.safepass.services`, con las relaciones entre clases.

## Compilación

```bash
javac -d target/classes $(find src/main/java -name "*.java")
```

También puede abrirse como proyecto Maven con Java 17 o superior.

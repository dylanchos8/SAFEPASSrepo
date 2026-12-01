# DER de SafePass

Esquema equivalente al diagrama de clases implementado en `co.edu.safepass.entity`.

```mermaid
erDiagram
    USUARIO ||--o{ ROL_ADMINISTRADOR : "tiene"
    USUARIO ||--o{ ROL_ESTUDIANTE : "tiene"
    USUARIO ||--o{ ROL_GUARDA : "tiene"
    ROL_ESTUDIANTE ||--o{ DISPOSITIVO : "registra"
    DISPOSITIVO ||--o{ ACCESORIO : "incluye"
    DISPOSITIVO ||--o{ REGISTRO : "tiene"

    USUARIO {
        int idUsuario PK
        varchar nombre
        varchar apellido
        varchar documento UK
        varchar correo UK
        varchar contrasena
        varchar estado
    }
    ROL_ADMINISTRADOR {
        int idRolAdministrador PK
        int usuarioId FK
    }
    ROL_ESTUDIANTE {
        int idRolEstudiante PK
        varchar ficha
        varchar programa
        varchar jornada
        int usuarioId FK
    }
    ROL_GUARDA {
        int idRolGuarda PK
        int usuarioId FK
    }
    DISPOSITIVO {
        int idDispositivo PK
        varchar tipo
        varchar marca
        varchar modelo
        varchar serial UK
        varchar color
        varchar estado
        int rolEstudianteId FK
    }
    ACCESORIO {
        int idAccesorio PK
        varchar nombre
        varchar descripcion
        int dispositivoId FK
    }
    REGISTRO {
        int idRegistro PK
        date fecha
        time horaEntrada
        time horaSalida
        varchar observacion
        int dispositivoId FK
    }
```

-- SafePass: script SQL alineado con el diagrama de clases por capas.
-- Util para importar el modelo en Visual Paradigm (Database > Reverse Engineering).

CREATE TABLE usuario (
    idUsuario INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    documento VARCHAR(30) NOT NULL,
    correo VARCHAR(150) NOT NULL,
    contrasena VARCHAR(255) NOT NULL,
    estado VARCHAR(30) NOT NULL,
    PRIMARY KEY (idUsuario),
    CONSTRAINT ukUsuarioDocumento UNIQUE (documento),
    CONSTRAINT ukUsuarioCorreo UNIQUE (correo)
) ENGINE=InnoDB;

CREATE TABLE rolAdministrador (
    idRolAdministrador INT NOT NULL AUTO_INCREMENT,
    usuarioId INT NOT NULL,
    PRIMARY KEY (idRolAdministrador),
    CONSTRAINT fkRolAdministradorUsuario FOREIGN KEY (usuarioId)
        REFERENCES usuario (idUsuario)
) ENGINE=InnoDB;

CREATE TABLE rolEstudiante (
    idRolEstudiante INT NOT NULL AUTO_INCREMENT,
    ficha VARCHAR(50) NOT NULL,
    programa VARCHAR(150) NOT NULL,
    jornada VARCHAR(50) NOT NULL,
    usuarioId INT NOT NULL,
    PRIMARY KEY (idRolEstudiante),
    CONSTRAINT fkRolEstudianteUsuario FOREIGN KEY (usuarioId)
        REFERENCES usuario (idUsuario)
) ENGINE=InnoDB;

CREATE TABLE rolGuarda (
    idRolGuarda INT NOT NULL AUTO_INCREMENT,
    usuarioId INT NOT NULL,
    PRIMARY KEY (idRolGuarda),
    CONSTRAINT fkRolGuardaUsuario FOREIGN KEY (usuarioId)
        REFERENCES usuario (idUsuario)
) ENGINE=InnoDB;

CREATE TABLE dispositivo (
    idDispositivo INT NOT NULL AUTO_INCREMENT,
    tipo VARCHAR(60) NOT NULL,
    marca VARCHAR(80) NOT NULL,
    modelo VARCHAR(80) NOT NULL,
    serial VARCHAR(100) NOT NULL,
    color VARCHAR(40),
    estado VARCHAR(30) NOT NULL,
    rolEstudianteId INT NOT NULL,
    PRIMARY KEY (idDispositivo),
    CONSTRAINT ukDispositivoSerial UNIQUE (serial),
    CONSTRAINT fkDispositivoRolEstudiante FOREIGN KEY (rolEstudianteId)
        REFERENCES rolEstudiante (idRolEstudiante)
) ENGINE=InnoDB;

CREATE TABLE accesorio (
    idAccesorio INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(80) NOT NULL,
    descripcion VARCHAR(200),
    dispositivoId INT NOT NULL,
    PRIMARY KEY (idAccesorio),
    CONSTRAINT fkAccesorioDispositivo FOREIGN KEY (dispositivoId)
        REFERENCES dispositivo (idDispositivo)
) ENGINE=InnoDB;

CREATE TABLE registro (
    idRegistro INT NOT NULL AUTO_INCREMENT,
    fecha DATE NOT NULL,
    horaEntrada TIME NOT NULL,
    horaSalida TIME,
    observacion VARCHAR(300),
    dispositivoId INT NOT NULL,
    PRIMARY KEY (idRegistro),
    CONSTRAINT fkRegistroDispositivo FOREIGN KEY (dispositivoId)
        REFERENCES dispositivo (idDispositivo)
) ENGINE=InnoDB;

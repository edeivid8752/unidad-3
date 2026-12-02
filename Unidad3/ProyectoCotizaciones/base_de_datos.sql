CREATE DATABASE IF NOT EXISTS sistemas;
USE sistemas;

CREATE TABLE IF NOT EXISTS Cotizacion (
    idCotizacion INT NOT NULL AUTO_INCREMENT,
    numCotizacion VARCHAR(15) NOT NULL,
    descripcion VARCHAR(50) NOT NULL,
    precio FLOAT NOT NULL,
    porcentaje FLOAT NOT NULL,
    plazos INT NOT NULL,
    fecha DATE DEFAULT NULL,
    status INT DEFAULT NULL,
    PRIMARY KEY (idCotizacion)
);

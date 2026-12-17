CREATE TABLE Estadio (
idEstadio INT PRIMARY KEY AUTO_INCREMENT,
nombre VARCHAR(100) NOT NULL,
capacidad INT NOT NULL,
foto VARCHAR(255)
);
CREATE TABLE Espectaculo (
idEspectaculo INT PRIMARY KEY AUTO_INCREMENT,
nombre VARCHAR(100) NOT NULL,
descripcion VARCHAR(255),
fechaHora TIMESTAMP NOT NULL,
idEstadio INT NOT NULL,
FOREIGN KEY (idEstadio) REFERENCES Estadio(idEstadio)
);
CREATE TABLE Usuario (
idUsuario INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100),
email VARCHAR(100),
username VARCHAR(50),
password VARCHAR(50),
rol VARCHAR(20)
);
CREATE TABLE Ubicacion (
idUbicacion INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
precio DOUBLE NOT NULL,
capacidad INT NOT NULL,
foto VARCHAR(255)
);
CREATE TABLE Venta (
idVenta INT AUTO_INCREMENT PRIMARY KEY,
idUsuario INT NOT NULL,
clienteNombre VARCHAR(100) NOT NULL,
cantidadEntradas INT NOT NULL,
idEspectaculo INT NOT NULL,
idEstadio INT NOT NULL,
idUbicacion INT NOT NULL,
fecha TIMESTAMP NOT NULL,
precioTotal DOUBLE NOT NULL,
CONSTRAINT fk_usuario FOREIGN KEY (idUsuario) REFERENCES
Usuario(idUsuario),
CONSTRAINT fk_espectaculo FOREIGN KEY (idEspectaculo) REFERENCES
Espectaculo(idEspectaculo),
CONSTRAINT fk_estadio FOREIGN KEY (idEstadio) REFERENCES
Estadio(idEstadio),
CONSTRAINT fk_ubicacion FOREIGN KEY (idUbicacion) REFERENCES
Ubicacion(idUbicacion)
);
CREATE TABLE Promocion (
idPromocion INT PRIMARY KEY AUTO_INCREMENT,
descripcion VARCHAR(255),
horaInicio TIME,
horaFin TIME,
porcentajeDescuento DOUBLE
);
-- Usuario administrador de ejemplo (cambiar la contraseña)
INSERT INTO Usuario (nombre, email, username, password, rol)
VALUES ('Administrador', 'admin@example.com', 'admin', 'cambiar123', 'ADMINISTRADOR');

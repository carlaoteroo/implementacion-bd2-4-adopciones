-- Creación de la tabla Empleados
CREATE TABLE Empleados (
    DNI VARCHAR(15),
    nombre VARCHAR(50),
    apellido1 VARCHAR(50),
    apellido2 VARCHAR(50),
    correo VARCHAR(100),
    direccion VARCHAR(255),
    telefono VARCHAR(20),
    fechaNacimiento DATE,
    sueldo DECIMAL(10, 2),
    contrasena VARCHAR(255),
    gerente VARCHAR(15),
    PRIMARY KEY (DNI, contrasena)
);

-- Creación de la tabla Adoptantes
CREATE TABLE Adoptantes (
    DNI VARCHAR(15),
    nombre VARCHAR(50),
    apellido1 VARCHAR(50),
    apellido2 VARCHAR(50),
    correo VARCHAR(100),
    direccion VARCHAR(255),
    telefono VARCHAR(20),
    fechaNacimiento DATE,
    contrasena VARCHAR(255),
    PRIMARY KEY (DNI, contrasena)
);

-- Creación de la tabla Voluntarios
CREATE TABLE Voluntarios (
    DNI VARCHAR(15),
    nombre VARCHAR(50),
    apellido1 VARCHAR(50),
    apellido2 VARCHAR(50),
    correo VARCHAR(100),
    direccion VARCHAR(255),
    telefono VARCHAR(20),
    fechaNacimiento DATE,
    contrasena VARCHAR(255),
    PRIMARY KEY (DNI, contrasena)
);

-- Creación de la tabla Mascotas
CREATE TABLE Mascotas (
    ID INT PRIMARY KEY,
    nombre VARCHAR(50),
    cuidado TEXT,
    fechaNacimiento DATE,
    tipo VARCHAR(50),
    raza VARCHAR(50),
    historialMedico TEXT
);

-- Creación de la tabla Vacunas
CREATE TABLE Vacunas (
    nombre VARCHAR(100) PRIMARY KEY,
    composicion TEXT,
    dosisNecesarias INT,
    dosisAlmacenadas INT
);

-- Creación de la tabla Turnos
CREATE TABLE Turnos (
    actividad VARCHAR(100),
    fecha DATE,
    hora TIME,
    voluntario VARCHAR(15),
    vcontra VARCHAR(255),
    PRIMARY KEY (voluntario, fecha),
    FOREIGN KEY (voluntario, vcontra) REFERENCES Voluntarios(DNI, contrasena)
        ON DELETE CASCADE ON UPDATE CASCADE
);

-- Creación de la tabla Vacunar
CREATE TABLE Vacunar (
    fecha DATE,
    dosis INT,
    mascota INT,
    vacuna VARCHAR(100),
    PRIMARY KEY (fecha, mascota, vacuna),
    FOREIGN KEY (mascota) REFERENCES Mascotas(ID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (vacuna) REFERENCES Vacunas(nombre)
        ON DELETE CASCADE ON UPDATE CASCADE
);

-- Creación de la tabla DonacionesEconomicas
CREATE TABLE DonacionesEconomicas (
    ID INT PRIMARY KEY,
    fecha DATE,
    donante VARCHAR(100),
    cantidad DECIMAL(10, 2)
);

-- Creación de la tabla DonacionesSuministros
CREATE TABLE DonacionesSuministros (
    ID INT PRIMARY KEY,
    fecha DATE,
    donante VARCHAR(100),
    cantidad INT,
    producto VARCHAR(100)
);

-- Creación de la tabla SolicitarAdopcion
CREATE TABLE SolicitarAdopcion (
    fecha DATE,
    ID INT,
    aceptada BOOLEAN,
    adoptante VARCHAR(15),
    acont VARCHAR(255),
    mascota INT,
    empleado VARCHAR(15),
    econt VARCHAR(255),
    PRIMARY KEY (fecha, adoptante, mascota, empleado),
    FOREIGN KEY (adoptante, acont) REFERENCES Adoptantes(DNI, contrasena)
        ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (mascota) REFERENCES Mascotas(ID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (empleado, econt) REFERENCES Empleados(DNI, contrasena)
        ON DELETE SET NULL ON UPDATE CASCADE
);

-- Creación de la tabla Pedir
CREATE TABLE Pedir (
    empleado VARCHAR(15),
    econt VARCHAR(255),
    vacuna VARCHAR(100),
    PRIMARY KEY (empleado, econt, vacuna),
    FOREIGN KEY (empleado, econt) REFERENCES Empleados(DNI, contrasena)
        ON DELETE SET NULL ON UPDATE CASCADE,
    FOREIGN KEY (vacuna) REFERENCES Vacunas(nombre)
        ON DELETE CASCADE ON UPDATE CASCADE
);

-- BDII
-- En caso de que existan, eliminarlos primeros
drop table Empleados;
drop table Adoptantes;
drop table Voluntarios;
drop table Mascotas;
drop table Vacunas;
drop table Turnos;
drop table Vacunar;
drop table DonacionesEconomicas;
drop table DonacionesSuministros;
drop table SolicitarAdopcion;
drop table Pedir;


-- =========================
-- TABLA EMPLEADOS
-- =========================
CREATE TABLE Empleados (
    DNI VARCHAR(20),
    nombre VARCHAR(50),
    apellido1 VARCHAR(50),
    apellido2 VARCHAR(50),
    correo VARCHAR(100),
    direccion VARCHAR(150),
    telefono VARCHAR(20),
    fechaNacimiento DATE,
    sueldo DECIMAL(10,2),
    contrasena VARCHAR(100),
    gerente BOOLEAN,
    PRIMARY KEY (DNI, contrasena)
);

-- =========================
-- TABLA ADOPTANTES
-- =========================
CREATE TABLE Adoptantes (
    DNI VARCHAR(20),
    nombre VARCHAR(50),
    apellido1 VARCHAR(50),
    apellido2 VARCHAR(50),
    correo VARCHAR(100),
    direccion VARCHAR(150),
    telefono VARCHAR(20),
    fechaNacimiento DATE,
    contrasena VARCHAR(100),
    PRIMARY KEY (DNI, contrasena)
);

-- =========================
-- TABLA VOLUNTARIOS
-- =========================
CREATE TABLE Voluntarios (
    DNI VARCHAR(20),
    nombre VARCHAR(50),
    apellido1 VARCHAR(50),
    apellido2 VARCHAR(50),
    correo VARCHAR(100),
    direccion VARCHAR(150),
    telefono VARCHAR(20),
    fechaNacimiento DATE,
    contrasena VARCHAR(100),
    PRIMARY KEY (DNI, contrasena)
);

-- =========================
-- TABLA MASCOTAS
-- =========================
CREATE TABLE Mascotas (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50),
    cuidado TEXT,
    fechaNacimiento DATE,
    tipo VARCHAR(50),
    raza VARCHAR(50),
    historialMedico TEXT
);

-- =========================
-- TABLA VACUNAS
-- =========================
CREATE TABLE Vacunas (
    nombre VARCHAR(100) PRIMARY KEY,
    composicion TEXT,
    dosisNecesarias INT,
    dosisAlmacenadas INT
);

-- =========================
-- TABLA TURNOS
-- =========================
CREATE TABLE Turnos (
    actividad VARCHAR(100),
    fecha DATE,
    hora TIME,
    voluntario VARCHAR(20),
    vcontra VARCHAR(100),
    PRIMARY KEY (voluntario, fecha),
    FOREIGN KEY (voluntario, vcontra)
        REFERENCES Voluntarios(DNI, contrasena)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- =========================
-- TABLA VACUNAR
-- =========================
CREATE TABLE Vacunar (
    fecha DATE,
    dosis INT,
    mascota INT,
    vacuna VARCHAR(100),
    PRIMARY KEY (fecha, mascota, vacuna),
    FOREIGN KEY (mascota)
        REFERENCES Mascotas(ID)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    FOREIGN KEY (vacuna)
        REFERENCES Vacunas(nombre)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- =========================
-- DONACIONES ECONOMICAS
-- =========================
CREATE TABLE DonacionesEconomicas (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    fecha DATE,
    donante VARCHAR(100),
    cantidad DECIMAL(10,2)
);

-- =========================
-- DONACIONES SUMINISTROS
-- =========================
CREATE TABLE DonacionesSuministros (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    fecha DATE,
    donante VARCHAR(100),
    cantidad DECIMAL(10,2),
    producto VARCHAR(100)
);

-- =========================
-- SOLICITAR ADOPCION
-- =========================
CREATE TABLE SolicitarAdopcion (
    fecha DATE,
    ID INT,
    aceptada BOOLEAN,
    adoptante VARCHAR(20),
    acont VARCHAR(100),
    mascota INT,
    empleado VARCHAR(20) NULL,
    econt VARCHAR(100) NULL,
    PRIMARY KEY (fecha, adoptante, mascota, empleado),

    FOREIGN KEY (adoptante, acont)
        REFERENCES Adoptantes(DNI, contrasena)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    FOREIGN KEY (mascota)
        REFERENCES Mascotas(ID)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    FOREIGN KEY (empleado, econt)
        REFERENCES Empleados(DNI, contrasena)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);

-- =========================
-- TABLA PEDIR
-- =========================
CREATE TABLE Pedir (
    empleado VARCHAR(20) NULL,
    econt VARCHAR(100) NULL,
    vacuna VARCHAR(100),
    PRIMARY KEY (empleado, econt, vacuna),

    FOREIGN KEY (empleado, econt)
        REFERENCES Empleados(DNI, contrasena)
        ON DELETE SET NULL
        ON UPDATE CASCADE,

    FOREIGN KEY (vacuna)
        REFERENCES Vacunas(nombre)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

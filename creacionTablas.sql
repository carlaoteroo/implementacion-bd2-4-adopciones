-- 0. Limpieza previa (Ejecutar para reiniciar la base de datos)
DROP TABLE IF EXISTS Pedir, SolicitarAdopcion, DonacionesSuministros, DonacionesEconomicas, Vacunar, Turnos, Vacunas, Mascotas, Voluntarios, Adoptantes, Empleados CASCADE;


CREATE TABLE Empleados (
    DNI VARCHAR(15) PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido1 VARCHAR(50) NOT NULL,
    apellido2 VARCHAR(50),
    correo VARCHAR(100) UNIQUE,
    direccion VARCHAR(255),
    telefono VARCHAR(20),
    fechaNacimiento DATE,
    sueldo DECIMAL(10, 2) CHECK (sueldo > 0),
    contrasena VARCHAR(255) NOT NULL,
    gerente BOOLEAN DEFAULT FALSE
);

CREATE TABLE Adoptantes (
    DNI VARCHAR(15) PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido1 VARCHAR(50) NOT NULL,
    apellido2 VARCHAR(50),
    correo VARCHAR(100) UNIQUE,
    direccion VARCHAR(255),
    telefono VARCHAR(20),
    fechaNacimiento DATE,
    contrasena VARCHAR(255) NOT NULL
);

CREATE TABLE Voluntarios (
    DNI VARCHAR(15) PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido1 VARCHAR(50) NOT NULL,
    apellido2 VARCHAR(50),
    correo VARCHAR(100) UNIQUE,
    direccion VARCHAR(255),
    telefono VARCHAR(20),
    fechaNacimiento DATE,
    contrasena VARCHAR(255) NOT NULL
);

CREATE TABLE Mascotas (
    ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    cuidado TEXT,
    fechaNacimiento DATE,
    tipo VARCHAR(50) CHECK (tipo IN ('Perro', 'Gato', 'Ave')), 
    raza VARCHAR(50),
    historialMedico TEXT
);

CREATE TABLE Vacunas (
    nombre VARCHAR(100) PRIMARY KEY,
    composicion TEXT,
    dosisNecesarias INT DEFAULT 1 CHECK (dosisNecesarias > 0),
    dosisAlmacenadas INT DEFAULT 0 CHECK (dosisAlmacenadas >= 0)
);

CREATE TABLE Vacunar (
    id_vacunacion INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    fecha DATE DEFAULT CURRENT_DATE,
    dosis INT DEFAULT 1 CHECK (dosis > 0),
    mascota INT NOT NULL,
    vacuna VARCHAR(100) NOT NULL,
    CONSTRAINT fk_mascota_vac FOREIGN KEY (mascota) REFERENCES Mascotas(ID) ON DELETE CASCADE,
    CONSTRAINT fk_vacuna_vac FOREIGN KEY (vacuna) REFERENCES Vacunas(nombre) ON DELETE CASCADE
);

CREATE TABLE Turnos (
    voluntario VARCHAR(15),
    fecha DATE,
    hora TIME,
    actividad VARCHAR(100),
    PRIMARY KEY (voluntario, fecha, hora),
    CONSTRAINT fk_voluntario_turno FOREIGN KEY (voluntario) REFERENCES Voluntarios(DNI) ON DELETE CASCADE
);

CREATE TABLE DonacionesEconomicas (
    ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    fecha DATE DEFAULT CURRENT_DATE,
    donante VARCHAR(100),
    cantidad DECIMAL(10, 2) NOT NULL CHECK (cantidad > 0)
);

CREATE TABLE DonacionesSuministros (
    ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    fecha DATE DEFAULT CURRENT_DATE,
    donante VARCHAR(100),
    cantidad INT NOT NULL CHECK (cantidad > 0),
    producto VARCHAR(100) NOT NULL
);

CREATE TABLE SolicitarAdopcion (
    ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    fecha DATE DEFAULT CURRENT_DATE,
    aceptada BOOLEAN DEFAULT FALSE,
    adoptante VARCHAR(15) NOT NULL,
    mascota INT NOT NULL,
    empleado VARCHAR(15),
    CONSTRAINT fk_adoptante_sol FOREIGN KEY (adoptante) REFERENCES Adoptantes(DNI) ON DELETE CASCADE,
    CONSTRAINT fk_mascota_sol FOREIGN KEY (mascota) REFERENCES Mascotas(ID) ON DELETE CASCADE,
    CONSTRAINT fk_empleado_sol FOREIGN KEY (empleado) REFERENCES Empleados(DNI) ON DELETE SET NULL
);

CREATE TABLE Pedir (
    id_pedido INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    empleado VARCHAR(15) NOT NULL,
    vacuna VARCHAR(100) NOT NULL,
    fecha_pedido DATE DEFAULT CURRENT_DATE,
    CONSTRAINT fk_empleado_ped FOREIGN KEY (empleado) REFERENCES Empleados(DNI) ON DELETE CASCADE,
    CONSTRAINT fk_vacuna_ped FOREIGN KEY (vacuna) REFERENCES Vacunas(nombre) ON DELETE CASCADE
);

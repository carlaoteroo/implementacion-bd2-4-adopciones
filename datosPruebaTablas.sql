-- DATOS DE PRUEBA

-- 1. Empleados (El primer empleado es el gerente de los demás)
INSERT INTO Empleados (DNI, nombre, apellido1, apellido2, correo, direccion, telefono, fechaNacimiento, sueldo, contrasena, gerente) VALUES
('12345678A', 'Ana', 'García', 'López', 'ana.gerente@protectora.es', 'Calle Mayor 1', '600111222', '1985-05-20', 2500.00, 'admin123', NULL),
('87654321B', 'Carlos', 'Sánchez', 'Pérez', 'carlos.vet@protectora.es', 'Avda. Galicia 12', '600333444', '1990-10-15', 1800.00, 'vet456', '12345678A'),
('11223344C', 'Lucía', 'Fernández', 'Gómez', 'lucia.cuidadora@protectora.es', 'Rúa Nova 5', '600555666', '1995-02-28', 1500.00, 'user789', '12345678A');

-- 2. Adoptantes
INSERT INTO Adoptantes (DNI, nombre, apellido1, apellido2, correo, direccion, telefono, fechaNacimiento, contrasena) VALUES
('11111111H', 'Roberto', 'Míguez', 'Castro', 'rober@gmail.com', 'Calle Falsa 123', '611222333', '1988-12-01', 'pass111'),
('22222222J', 'María', 'Vázquez', 'Ríos', 'maria_v@hotmail.com', 'Plaza España 4', '622333444', '1992-07-20', 'pass222');

-- 3. Voluntarios
INSERT INTO Voluntarios (DNI, nombre, apellido1, apellido2, correo, direccion, telefono, fechaNacimiento, contrasena) VALUES
('33333333K', 'David', 'Otero', 'Blanco', 'david_vol@gmail.com', 'Rúa da Rosa 2', '633444555', '2000-01-10', 'volu1'),
('44444444L', 'Elena', 'Martínez', 'Soto', 'elena_m@gmail.com', 'Calle Sol 9', '644555666', '2001-03-25', 'volu2');

-- 4. Mascotas (No ponemos ID porque es IDENTITY)
INSERT INTO Mascotas (nombre, cuidado, fechaNacimiento, tipo, raza, historialMedico) VALUES
('Rex', 'Necesita mucho ejercicio', '2020-05-10', 'Perro', 'Pastor Alemán', 'Vacunas al día, operado de la pata en 2022'),
('Luna', 'Alimentación especial para gatos senior', '2015-08-15', 'Gato', 'Siamés', 'Sana, revisiones anuales ok'),
('Toby', 'Muy sociable con niños', '2022-01-20', 'Perro', 'Beagle', 'Sin incidencias');

-- 5. Vacunas
INSERT INTO Vacunas (nombre, composicion, dosisNecesarias, dosisAlmacenadas) VALUES
('Rabia Estándar', 'Virus inactivado', 1, 50),
('Parvovirus Plus', 'Antígenos específicos', 2, 20),
('Triple Felina', 'Combinado vírico', 1, 15);

-- 6. Turnos
INSERT INTO Turnos (voluntario, fecha, hora, actividad) VALUES
('33333333K', '2024-05-01', '10:00:00', 'Paseo de perros grandes'),
('33333333K', '2024-05-02', '10:00:00', 'Limpieza de jaulas'),
('44444444L', '2024-05-01', '17:00:00', 'Administración de medicinas');

-- 7. Vacunar
INSERT INTO Vacunar (fecha, dosis, mascota, vacuna) VALUES
('2024-04-10', 1, 1, 'Rabia Estándar'),
('2024-04-12', 1, 2, 'Triple Felina');

-- 8. Donaciones Económicas
INSERT INTO DonacionesEconomicas (fecha, donante, cantidad) VALUES
('2024-04-01', 'Anónimo', 50.00),
('2024-04-05', 'Roberto Míguez', 100.00);

-- 9. Donaciones de Suministros
INSERT INTO DonacionesSuministros (fecha, donante, cantidad, producto) VALUES
('2024-04-02', 'Tienda Animalia', 10, 'Sacos Pienso 15kg'),
('2024-04-06', 'María Vázquez', 5, 'Mantas de lana');

-- 10. Solicitar Adopción
INSERT INTO SolicitarAdopcion (fecha, aceptada, adoptante, mascota, empleado) VALUES
('2024-04-15', FALSE, '11111111H', 1, '12345678A'), -- Roberto solicita a Rex
('2024-04-16', TRUE, '22222222J', 2, '87654321B'); -- María adopta a Luna (Aceptada)

-- 11. Pedir (Pedidos de vacunas hechos por empleados)
INSERT INTO Pedir (empleado, vacuna, fecha_pedido) VALUES
('87654321B', 'Rabia Estándar', '2024-04-18'),
('12345678A', 'Parvovirus Plus', '2024-04-19');
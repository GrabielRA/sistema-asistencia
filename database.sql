CREATE SCHEMA `proyecto` ;
USE proyecto;

-- TABLA EMPLEADO (MODIFICADA)
CREATE TABLE `proyecto`.`empleado` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(45) NOT NULL,
  `apellido` VARCHAR(45) NOT NULL,
  `email` VARCHAR(45) NOT NULL,
  `cargo` VARCHAR(45) NOT NULL,
  `salario` DECIMAL(10,2) NOT NULL,
  `area` VARCHAR(45) NOT NULL,  
  PRIMARY KEY (`id`)
);

-- TABLA ASISTENCIA (NUEVA)
CREATE TABLE `proyecto`.`asistencia` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `fecha` DATE NOT NULL,
  `hora_entrada` TIME NULL,
  `hora_salida` TIME NULL,
  `estado` VARCHAR(20) NOT NULL, 
  `empleado_id` INT NOT NULL,
  PRIMARY KEY (`id`),
  FOREIGN KEY (`empleado_id`) REFERENCES `empleado`(`id`) ON DELETE CASCADE
);

-- INSERTAR EMPLEADOS (ACTUALIZADOS)
INSERT INTO empleado VALUES(null, "Juan", "Perez", "juan@correo.com", "Operario", 2500, "Producción");
INSERT INTO empleado VALUES(null, "Karla", "Salas", "karla@correo.com", "Asistente", 2000, "Administración");
INSERT INTO empleado VALUES(null, "Pedro", "Chavez", "pedro@correo.com", "Gerente", 3500, "Gerencia");

-- INSERTAR ASISTENCIAS DE EJEMPLO
INSERT INTO asistencia VALUES(null, CURDATE(), '08:05:00', NULL, 'PRESENTE', 1);
INSERT INTO asistencia VALUES(null, CURDATE(), '09:15:00', NULL, 'TARDANZA', 2);
INSERT INTO asistencia VALUES(null, CURDATE(), NULL, NULL, 'AUSENTE', 3);

-- VER DATOS
SELECT * FROM empleado;
SELECT * FROM asistencia;
-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema mydb
-- -----------------------------------------------------
-- -----------------------------------------------------
-- Schema junta_agua_choluteca
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema junta_agua_choluteca
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `junta_agua_choluteca` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci ;
USE `junta_agua_choluteca` ;

-- -----------------------------------------------------
-- Table `junta_agua_choluteca`.`abonado`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `junta_agua_choluteca`.`abonado` (
  `id_abonado` INT NOT NULL AUTO_INCREMENT,
  `identidad_dni` VARCHAR(15) NOT NULL,
  `nombres` VARCHAR(60) NOT NULL,
  `apellidos` VARCHAR(60) NOT NULL,
  `telefono` VARCHAR(20) NULL DEFAULT NULL,
  `direccion` VARCHAR(200) NOT NULL,
  `comunidad_barrio` VARCHAR(80) NOT NULL,
  `estado_abonado` VARCHAR(15) NOT NULL DEFAULT 'ACTIVO',
  `fecha_registro` DATE NOT NULL,
  PRIMARY KEY (`id_abonado`),
  UNIQUE INDEX `identidad_dni` (`identidad_dni` ASC) VISIBLE)
ENGINE = InnoDB
AUTO_INCREMENT = 8
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_unicode_ci;


-- -----------------------------------------------------
-- Table `junta_agua_choluteca`.`rol`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `junta_agua_choluteca`.`rol` (
  `id_rol` INT NOT NULL AUTO_INCREMENT,
  `nombre_rol` VARCHAR(30) NOT NULL,
  `descripcion` VARCHAR(150) NULL DEFAULT NULL,
  PRIMARY KEY (`id_rol`),
  UNIQUE INDEX `nombre_rol` (`nombre_rol` ASC) VISIBLE)
ENGINE = InnoDB
AUTO_INCREMENT = 5
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_unicode_ci;


-- -----------------------------------------------------
-- Table `junta_agua_choluteca`.`usuario`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `junta_agua_choluteca`.`usuario` (
  `id_usuario` INT NOT NULL AUTO_INCREMENT,
  `id_rol` INT NOT NULL,
  `id_abonado` INT NULL DEFAULT NULL,
  `nombre_completo` VARCHAR(100) NOT NULL,
  `nombre_usuario` VARCHAR(40) NOT NULL,
  `clave_hash` VARCHAR(255) NOT NULL,
  `estado_usuario` VARCHAR(15) NOT NULL DEFAULT 'ACTIVO',
  `fecha_creacion` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_usuario`),
  UNIQUE INDEX `nombre_usuario` (`nombre_usuario` ASC) VISIBLE,
  UNIQUE INDEX `id_abonado` (`id_abonado` ASC) VISIBLE,
  INDEX `fk_usuario_rol` (`id_rol` ASC) VISIBLE,
  CONSTRAINT `fk_usuario_abonado`
    FOREIGN KEY (`id_abonado`)
    REFERENCES `junta_agua_choluteca`.`abonado` (`id_abonado`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  CONSTRAINT `fk_usuario_rol`
    FOREIGN KEY (`id_rol`)
    REFERENCES `junta_agua_choluteca`.`rol` (`id_rol`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE)
ENGINE = InnoDB
AUTO_INCREMENT = 6
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_unicode_ci;


-- -----------------------------------------------------
-- Table `junta_agua_choluteca`.`bitacora_auditoria`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `junta_agua_choluteca`.`bitacora_auditoria` (
  `id_bitacora` INT NOT NULL AUTO_INCREMENT,
  `id_usuario` INT NOT NULL,
  `tabla_afectada` VARCHAR(50) NOT NULL,
  `id_registro_afectado` INT NOT NULL,
  `accion` VARCHAR(20) NOT NULL,
  `detalle_cambio` TEXT NOT NULL,
  `fecha_hora` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_bitacora`),
  INDEX `fk_bitacora_usuario` (`id_usuario` ASC) VISIBLE,
  INDEX `idx_bitacora_fecha` (`fecha_hora` ASC) VISIBLE,
  CONSTRAINT `fk_bitacora_usuario`
    FOREIGN KEY (`id_usuario`)
    REFERENCES `junta_agua_choluteca`.`usuario` (`id_usuario`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE)
ENGINE = InnoDB
AUTO_INCREMENT = 4
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_unicode_ci;


-- -----------------------------------------------------
-- Table `junta_agua_choluteca`.`categoria_egreso`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `junta_agua_choluteca`.`categoria_egreso` (
  `id_categoria` INT NOT NULL AUTO_INCREMENT,
  `nombre_categoria` VARCHAR(50) NOT NULL,
  `descripcion` VARCHAR(150) NULL DEFAULT NULL,
  PRIMARY KEY (`id_categoria`),
  UNIQUE INDEX `nombre_categoria` (`nombre_categoria` ASC) VISIBLE)
ENGINE = InnoDB
AUTO_INCREMENT = 5
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_unicode_ci;


-- -----------------------------------------------------
-- Table `junta_agua_choluteca`.`pegue`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `junta_agua_choluteca`.`pegue` (
  `id_pegue` INT NOT NULL AUTO_INCREMENT,
  `id_abonado` INT NOT NULL,
  `codigo_pegue` VARCHAR(20) NOT NULL,
  `categoria_tarifa` VARCHAR(25) NOT NULL DEFAULT 'RESIDENCIAL',
  `direccion_instalacion` VARCHAR(200) NOT NULL,
  `fecha_conexion` DATE NOT NULL,
  `estado_pegue` VARCHAR(15) NOT NULL DEFAULT 'ACTIVO',
  PRIMARY KEY (`id_pegue`),
  UNIQUE INDEX `codigo_pegue` (`codigo_pegue` ASC) VISIBLE,
  INDEX `fk_pegue_abonado` (`id_abonado` ASC) VISIBLE,
  INDEX `idx_pegue_categoria` (`categoria_tarifa` ASC, `estado_pegue` ASC) VISIBLE,
  CONSTRAINT `fk_pegue_abonado`
    FOREIGN KEY (`id_abonado`)
    REFERENCES `junta_agua_choluteca`.`abonado` (`id_abonado`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE)
ENGINE = InnoDB
AUTO_INCREMENT = 8
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_unicode_ci;


-- -----------------------------------------------------
-- Table `junta_agua_choluteca`.`orden_corte`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `junta_agua_choluteca`.`orden_corte` (
  `id_orden` INT NOT NULL AUTO_INCREMENT,
  `id_pegue` INT NOT NULL,
  `id_usuario_aprueba` INT NOT NULL,
  `id_usuario_ejecuta` INT NULL DEFAULT NULL,
  `numero_orden` VARCHAR(25) NOT NULL,
  `tipo_orden` VARCHAR(20) NOT NULL,
  `dias_atraso` INT NOT NULL,
  `saldo_mora_al_emitir` DECIMAL(10,2) NOT NULL,
  `monto_reconexion` DECIMAL(10,2) NOT NULL DEFAULT '0.00',
  `fecha_emision` DATE NOT NULL,
  `fecha_notificacion` DATE NULL DEFAULT NULL,
  `fecha_ejecucion` DATE NULL DEFAULT NULL,
  `estado_orden` VARCHAR(15) NOT NULL DEFAULT 'PENDIENTE',
  `observacion` VARCHAR(200) NULL DEFAULT NULL,
  PRIMARY KEY (`id_orden`),
  UNIQUE INDEX `numero_orden` (`numero_orden` ASC) VISIBLE,
  INDEX `fk_orden_pegue` (`id_pegue` ASC) VISIBLE,
  INDEX `fk_orden_usuario_aprueba` (`id_usuario_aprueba` ASC) VISIBLE,
  INDEX `fk_orden_usuario_ejecuta` (`id_usuario_ejecuta` ASC) VISIBLE,
  INDEX `idx_orden_estado` (`estado_orden` ASC, `tipo_orden` ASC) VISIBLE,
  CONSTRAINT `fk_orden_pegue`
    FOREIGN KEY (`id_pegue`)
    REFERENCES `junta_agua_choluteca`.`pegue` (`id_pegue`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  CONSTRAINT `fk_orden_usuario_aprueba`
    FOREIGN KEY (`id_usuario_aprueba`)
    REFERENCES `junta_agua_choluteca`.`usuario` (`id_usuario`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  CONSTRAINT `fk_orden_usuario_ejecuta`
    FOREIGN KEY (`id_usuario_ejecuta`)
    REFERENCES `junta_agua_choluteca`.`usuario` (`id_usuario`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE)
ENGINE = InnoDB
AUTO_INCREMENT = 2
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_unicode_ci;


-- -----------------------------------------------------
-- Table `junta_agua_choluteca`.`tarifa`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `junta_agua_choluteca`.`tarifa` (
  `id_tarifa` INT NOT NULL AUTO_INCREMENT,
  `categoria_tarifa` VARCHAR(25) NOT NULL,
  `nombre_tarifa` VARCHAR(60) NOT NULL,
  `cuota_fija` DECIMAL(10,2) NOT NULL,
  `recargo_mora_porcentaje` DECIMAL(5,2) NOT NULL,
  `limite_dias_corte` INT NOT NULL DEFAULT '65',
  `costo_reconexion` DECIMAL(10,2) NOT NULL,
  `fecha_inicio_vigencia` DATE NOT NULL,
  `fecha_fin_vigencia` DATE NULL DEFAULT NULL,
  `estado_tarifa` VARCHAR(15) NOT NULL DEFAULT 'VIGENTE',
  PRIMARY KEY (`id_tarifa`),
  INDEX `idx_tarifa_categoria_vigencia` (`categoria_tarifa` ASC, `estado_tarifa` ASC, `fecha_inicio_vigencia` ASC) VISIBLE)
ENGINE = InnoDB
AUTO_INCREMENT = 9
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_unicode_ci;


-- -----------------------------------------------------
-- Table `junta_agua_choluteca`.`cobro`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `junta_agua_choluteca`.`cobro` (
  `id_cobro` INT NOT NULL AUTO_INCREMENT,
  `id_pegue` INT NOT NULL,
  `id_tarifa` INT NOT NULL,
  `id_usuario_genera` INT NOT NULL,
  `id_orden_reconexion` INT NULL DEFAULT NULL,
  `numero_recibo` VARCHAR(25) NOT NULL,
  `periodo_anio` INT NOT NULL,
  `periodo_mes` INT NOT NULL,
  `fecha_emision` DATE NOT NULL,
  `fecha_vencimiento` DATE NOT NULL,
  `monto_cuota_fija` DECIMAL(10,2) NOT NULL,
  `monto_mora` DECIMAL(10,2) NOT NULL DEFAULT '0.00',
  `monto_reconexion` DECIMAL(10,2) NOT NULL DEFAULT '0.00',
  `total_cobro` DECIMAL(10,2) NOT NULL,
  `saldo_pendiente` DECIMAL(10,2) NOT NULL,
  `estado_cobro` VARCHAR(15) NOT NULL DEFAULT 'PENDIENTE',
  PRIMARY KEY (`id_cobro`),
  UNIQUE INDEX `numero_recibo` (`numero_recibo` ASC) VISIBLE,
  UNIQUE INDEX `uq_cobro_periodo` (`id_pegue` ASC, `periodo_anio` ASC, `periodo_mes` ASC) VISIBLE,
  UNIQUE INDEX `id_orden_reconexion` (`id_orden_reconexion` ASC) VISIBLE,
  INDEX `fk_cobro_tarifa` (`id_tarifa` ASC) VISIBLE,
  INDEX `fk_cobro_usuario` (`id_usuario_genera` ASC) VISIBLE,
  INDEX `idx_cobro_estado_vencimiento` (`estado_cobro` ASC, `fecha_vencimiento` ASC) VISIBLE,
  INDEX `idx_cobro_periodo` (`periodo_anio` ASC, `periodo_mes` ASC) VISIBLE,
  CONSTRAINT `fk_cobro_orden`
    FOREIGN KEY (`id_orden_reconexion`)
    REFERENCES `junta_agua_choluteca`.`orden_corte` (`id_orden`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  CONSTRAINT `fk_cobro_pegue`
    FOREIGN KEY (`id_pegue`)
    REFERENCES `junta_agua_choluteca`.`pegue` (`id_pegue`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  CONSTRAINT `fk_cobro_tarifa`
    FOREIGN KEY (`id_tarifa`)
    REFERENCES `junta_agua_choluteca`.`tarifa` (`id_tarifa`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  CONSTRAINT `fk_cobro_usuario`
    FOREIGN KEY (`id_usuario_genera`)
    REFERENCES `junta_agua_choluteca`.`usuario` (`id_usuario`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE)
ENGINE = InnoDB
AUTO_INCREMENT = 15
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_unicode_ci;


-- -----------------------------------------------------
-- Table `junta_agua_choluteca`.`empleado`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `junta_agua_choluteca`.`empleado` (
  `id_empleado` INT NOT NULL AUTO_INCREMENT,
  `identidad_dni` VARCHAR(15) NOT NULL,
  `nombres` VARCHAR(60) NOT NULL,
  `apellidos` VARCHAR(60) NOT NULL,
  `cargo` VARCHAR(40) NOT NULL,
  `telefono` VARCHAR(20) NULL DEFAULT NULL,
  `pago_mensual` DECIMAL(10,2) NOT NULL,
  `fecha_ingreso` DATE NOT NULL,
  `estado_empleado` VARCHAR(15) NOT NULL DEFAULT 'ACTIVO',
  PRIMARY KEY (`id_empleado`),
  UNIQUE INDEX `identidad_dni` (`identidad_dni` ASC) VISIBLE)
ENGINE = InnoDB
AUTO_INCREMENT = 2
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_unicode_ci;


-- -----------------------------------------------------
-- Table `junta_agua_choluteca`.`egreso`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `junta_agua_choluteca`.`egreso` (
  `id_egreso` INT NOT NULL AUTO_INCREMENT,
  `id_categoria` INT NOT NULL,
  `id_usuario_registro` INT NOT NULL,
  `id_empleado` INT NULL DEFAULT NULL,
  `fecha_egreso` DATE NOT NULL,
  `proveedor` VARCHAR(100) NULL DEFAULT NULL,
  `descripcion` VARCHAR(200) NOT NULL,
  `numero_comprobante` VARCHAR(40) NULL DEFAULT NULL,
  `monto` DECIMAL(10,2) NOT NULL,
  PRIMARY KEY (`id_egreso`),
  INDEX `fk_egreso_categoria` (`id_categoria` ASC) VISIBLE,
  INDEX `fk_egreso_usuario` (`id_usuario_registro` ASC) VISIBLE,
  INDEX `fk_egreso_empleado` (`id_empleado` ASC) VISIBLE,
  INDEX `idx_egreso_fecha` (`fecha_egreso` ASC) VISIBLE,
  CONSTRAINT `fk_egreso_categoria`
    FOREIGN KEY (`id_categoria`)
    REFERENCES `junta_agua_choluteca`.`categoria_egreso` (`id_categoria`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  CONSTRAINT `fk_egreso_empleado`
    FOREIGN KEY (`id_empleado`)
    REFERENCES `junta_agua_choluteca`.`empleado` (`id_empleado`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  CONSTRAINT `fk_egreso_usuario`
    FOREIGN KEY (`id_usuario_registro`)
    REFERENCES `junta_agua_choluteca`.`usuario` (`id_usuario`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE)
ENGINE = InnoDB
AUTO_INCREMENT = 3
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_unicode_ci;


-- -----------------------------------------------------
-- Table `junta_agua_choluteca`.`pago`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `junta_agua_choluteca`.`pago` (
  `id_pago` INT NOT NULL AUTO_INCREMENT,
  `id_cobro` INT NOT NULL,
  `id_usuario_tesorero` INT NOT NULL,
  `numero_comprobante` VARCHAR(25) NOT NULL,
  `fecha_pago` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `monto_pagado` DECIMAL(10,2) NOT NULL,
  `forma_pago` VARCHAR(20) NOT NULL,
  `observacion` VARCHAR(200) NULL DEFAULT NULL,
  PRIMARY KEY (`id_pago`),
  UNIQUE INDEX `numero_comprobante` (`numero_comprobante` ASC) VISIBLE,
  INDEX `fk_pago_cobro` (`id_cobro` ASC) VISIBLE,
  INDEX `fk_pago_usuario` (`id_usuario_tesorero` ASC) VISIBLE,
  CONSTRAINT `fk_pago_cobro`
    FOREIGN KEY (`id_cobro`)
    REFERENCES `junta_agua_choluteca`.`cobro` (`id_cobro`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  CONSTRAINT `fk_pago_usuario`
    FOREIGN KEY (`id_usuario_tesorero`)
    REFERENCES `junta_agua_choluteca`.`usuario` (`id_usuario`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE)
ENGINE = InnoDB
AUTO_INCREMENT = 4
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_unicode_ci;

USE `junta_agua_choluteca`;

DELIMITER $$
USE `junta_agua_choluteca`$$
CREATE
DEFINER=`root`@`localhost`
TRIGGER `junta_agua_choluteca`.`trg_validar_orden_corte`
BEFORE INSERT ON `junta_agua_choluteca`.`orden_corte`
FOR EACH ROW
BEGIN
  DECLARE v_limite INT DEFAULT NULL;
  DECLARE v_categoria VARCHAR(25) DEFAULT NULL;

  SELECT categoria_tarifa
    INTO v_categoria
  FROM pegue
  WHERE id_pegue = NEW.id_pegue;

  SELECT limite_dias_corte
    INTO v_limite
  FROM tarifa
  WHERE categoria_tarifa = v_categoria
    AND estado_tarifa = 'VIGENTE'
    AND fecha_inicio_vigencia <= NEW.fecha_emision
    AND (fecha_fin_vigencia IS NULL OR fecha_fin_vigencia >= NEW.fecha_emision)
  ORDER BY fecha_inicio_vigencia DESC
  LIMIT 1;

  IF v_limite IS NULL THEN
    SIGNAL SQLSTATE '45000'
      SET MESSAGE_TEXT = 'No existe una tarifa vigente para la categoría de este pegue en la fecha de emisión de la orden.';
  END IF;

  IF NEW.tipo_orden = 'CORTE' AND NEW.dias_atraso < v_limite THEN
    SIGNAL SQLSTATE '45000'
      SET MESSAGE_TEXT = 'No se puede emitir la orden de corte: no se ha alcanzado el límite de días de atraso vigente para esta categoría.';
  END IF;
END$$

USE `junta_agua_choluteca`$$
CREATE
DEFINER=`root`@`localhost`
TRIGGER `junta_agua_choluteca`.`trg_unica_tarifa_vigente_bi`
BEFORE INSERT ON `junta_agua_choluteca`.`tarifa`
FOR EACH ROW
BEGIN
  IF NEW.estado_tarifa = 'VIGENTE' THEN
    IF EXISTS (
      SELECT 1
      FROM tarifa
      WHERE categoria_tarifa = NEW.categoria_tarifa
        AND estado_tarifa = 'VIGENTE'
    ) THEN
      SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Ya existe una tarifa VIGENTE para esta categoría. Debe pasarla a INACTIVA primero.';
    END IF;
  END IF;
END$$

USE `junta_agua_choluteca`$$
CREATE
DEFINER=`root`@`localhost`
TRIGGER `junta_agua_choluteca`.`trg_unica_tarifa_vigente_bu`
BEFORE UPDATE ON `junta_agua_choluteca`.`tarifa`
FOR EACH ROW
BEGIN
  IF NEW.estado_tarifa = 'VIGENTE' THEN
    IF EXISTS (
      SELECT 1
      FROM tarifa
      WHERE categoria_tarifa = NEW.categoria_tarifa
        AND estado_tarifa = 'VIGENTE'
        AND id_tarifa <> OLD.id_tarifa
    ) THEN
      SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Ya existe otra tarifa VIGENTE para esta categoría.';
    END IF;
  END IF;
END$$

USE `junta_agua_choluteca`$$
CREATE
DEFINER=`root`@`localhost`
TRIGGER `junta_agua_choluteca`.`trg_actualizar_saldo_pago_ai`
AFTER INSERT ON `junta_agua_choluteca`.`pago`
FOR EACH ROW
BEGIN
  UPDATE cobro
  SET estado_cobro = CASE
        WHEN (saldo_pendiente - NEW.monto_pagado) = 0 THEN 'PAGADO'
        ELSE 'PARCIAL'
      END,
      saldo_pendiente = saldo_pendiente - NEW.monto_pagado
  WHERE id_cobro = NEW.id_cobro;

  INSERT INTO bitacora_auditoria
    (id_usuario, tabla_afectada, id_registro_afectado, accion, detalle_cambio)
  VALUES
    (NEW.id_usuario_tesorero, 'PAGO', NEW.id_pago, 'INSERT',
     CONCAT('Pago registrado por L ', NEW.monto_pagado,
            ' - Comprobante: ', NEW.numero_comprobante));
END$$

USE `junta_agua_choluteca`$$
CREATE
DEFINER=`root`@`localhost`
TRIGGER `junta_agua_choluteca`.`trg_bloquear_actualizacion_pago_bu`
BEFORE UPDATE ON `junta_agua_choluteca`.`pago`
FOR EACH ROW
BEGIN
  SIGNAL SQLSTATE '45000'
    SET MESSAGE_TEXT = 'Los pagos no se pueden modificar. Elimine el registro y vuelva a ingresarlo correctamente.';
END$$

USE `junta_agua_choluteca`$$
CREATE
DEFINER=`root`@`localhost`
TRIGGER `junta_agua_choluteca`.`trg_revertir_saldo_pago_ad`
AFTER DELETE ON `junta_agua_choluteca`.`pago`
FOR EACH ROW
BEGIN
  UPDATE cobro
  SET estado_cobro = CASE
        WHEN LEAST(total_cobro, saldo_pendiente + OLD.monto_pagado) = 0
          THEN 'PAGADO'
        WHEN LEAST(total_cobro, saldo_pendiente + OLD.monto_pagado) = total_cobro
             AND fecha_vencimiento < CURDATE()
          THEN 'VENCIDO'
        WHEN LEAST(total_cobro, saldo_pendiente + OLD.monto_pagado) = total_cobro
          THEN 'PENDIENTE'
        ELSE 'PARCIAL'
      END,
      saldo_pendiente = LEAST(total_cobro, saldo_pendiente + OLD.monto_pagado)
  WHERE id_cobro = OLD.id_cobro;

  INSERT INTO bitacora_auditoria
    (id_usuario, tabla_afectada, id_registro_afectado, accion, detalle_cambio)
  VALUES
    (OLD.id_usuario_tesorero, 'PAGO', OLD.id_pago, 'DELETE',
     CONCAT('Pago eliminado/anulado por L ', OLD.monto_pagado,
            ' - Comprobante: ', OLD.numero_comprobante));
END$$

USE `junta_agua_choluteca`$$
CREATE
DEFINER=`root`@`localhost`
TRIGGER `junta_agua_choluteca`.`trg_validar_pago_bi`
BEFORE INSERT ON `junta_agua_choluteca`.`pago`
FOR EACH ROW
BEGIN
  DECLARE v_saldo DECIMAL(10,2) DEFAULT NULL;
  DECLARE v_estado VARCHAR(15) DEFAULT NULL;
  DECLARE v_encontrado TINYINT DEFAULT 1;

  DECLARE CONTINUE HANDLER FOR NOT FOUND SET v_encontrado = 0;

  SELECT saldo_pendiente, estado_cobro
    INTO v_saldo, v_estado
  FROM cobro
  WHERE id_cobro = NEW.id_cobro
  FOR UPDATE;

  IF v_encontrado = 0 THEN
    SIGNAL SQLSTATE '45000'
      SET MESSAGE_TEXT = 'No existe el cobro asociado al pago.';
  END IF;

  IF v_estado IN ('PAGADO', 'ANULADO') OR v_saldo <= 0 THEN
    SIGNAL SQLSTATE '45000'
      SET MESSAGE_TEXT = 'El cobro ya se encuentra pagado o anulado.';
  END IF;

  IF NEW.monto_pagado <= 0 THEN
    SIGNAL SQLSTATE '45000'
      SET MESSAGE_TEXT = 'El monto del pago debe ser mayor que cero.';
  END IF;

  IF NEW.monto_pagado > v_saldo THEN
    SIGNAL SQLSTATE '45000'
      SET MESSAGE_TEXT = 'El monto pagado no puede ser mayor al saldo pendiente del recibo.';
  END IF;
END$$


DELIMITER ;

SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;

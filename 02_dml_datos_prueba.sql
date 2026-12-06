-- =============================================================================
-- ARCHIVO 2: 02_dml_datos_prueba.sql
-- PROYECTO FINAL: ISC-341 SISTEMAS DE INFORMACIÓN (III PAC 2026)
-- UNAH CAMPUS CHOLUTECA
-- SISTEMA DE CONTROL DE COBROS Y GESTIÓN DE AGUA
-- Datos iniciales, tarifas históricas/vigentes y pruebas de flujo
-- =============================================================================

USE junta_agua_choluteca;

-- 1. ROLES DEL SISTEMA
INSERT INTO rol (nombre_rol, descripcion) VALUES
  ('ADMINISTRADOR', 'Control total del sistema, usuarios, tarifas y bitácora'),
  ('TESORERO',      'Registro de cobros, recepción de pagos y control de egresos'),
  ('FONTANERO',     'Ejecución de órdenes de corte, reconexión y mantenimiento'),
  ('ABONADO',       'Consulta de estado de cuenta y recibos propios');

-- 2. ABONADOS (Datos realistas de Choluteca, Honduras)
INSERT INTO abonado (identidad_dni, nombres, apellidos, telefono, direccion, comunidad_barrio, estado_abonado, fecha_registro) VALUES
  ('0601-1985-00412', 'Carlos Eduardo',   'Mendoza Gómez',   '9845-1122', 'Calle Principal, 2 cuadras al sur del parque', 'Barrio El Centro',     'ACTIVO',    '2024-01-15'),
  ('0601-1978-01923', 'María Fernanda',   'Ordoñez Zelaya',  '9912-3344', 'Frente a la escuela José Cecilio del Valle',    'Barrio Los Mangos',    'ACTIVO',    '2024-02-10'),
  ('0601-1952-00189', 'José Santos',      'Aguilar Pineda',  '3340-5566', 'Contiguo a pulpería La Bendición',               'Barrio Guadalupe',     'ACTIVO',    '2024-03-05'),
  ('0601-1990-02541', 'Ana Lucía',        'Corrales Mejía',  '8877-9900', 'Salida a San Marcos de Colón, km 1',            'Colonia Las Colinas',  'CORTADO',   '2024-04-20'),
  ('0601-0000-00001', 'Centro de Salud',  'Integral Sur',    '2782-1020', 'Avenida Valle, contiguo a Cruz Roja',           'Barrio El Hospital',   'ACTIVO',    '2024-01-10');

-- 3. USUARIOS DEL SISTEMA
INSERT INTO usuario (id_rol, id_abonado, nombre_completo, nombre_usuario, clave_hash, estado_usuario) VALUES
  (1, NULL, 'Ing. Roberto Flores',     'rflores_admin', '$2y$10$EjemploHashAdminSeguridad2026',    'ACTIVO'),
  (2, NULL, 'Lic. Elena Maradiaga',    'emaradiaga_tes','$2y$10$EjemploHashTesoreroSeguridad2026', 'ACTIVO'),
  (3, NULL, 'Juan Ramón Álvarez',      'jalvarez_font', '$2y$10$EjemploHashFontaneroSeguridad2026','ACTIVO'),
  (4, 1,    'Carlos Eduardo Mendoza',  'cmendoza',      '$2y$10$EjemploHashAbonadoSeguridad2026',  'ACTIVO');

-- 4. PEGUES (Asociados a distintas categorías de tarifa)
-- Nota: Carlos Mendoza (id_abonado = 1) tiene 2 pegues: su vivienda (RESIDENCIAL) y su local (COMERCIAL).
INSERT INTO pegue (id_abonado, codigo_pegue, categoria_tarifa, direccion_instalacion, fecha_conexion, estado_pegue) VALUES
  (1, 'PEG-CHO-001', 'RESIDENCIAL',   'Barrio El Centro, Casa #14',                  '2024-01-20', 'ACTIVO'),
  (1, 'PEG-CHO-002', 'COMERCIAL',     'Barrio El Centro, Pulpería y Bodega Mendoza', '2024-06-01', 'ACTIVO'),
  (2, 'PEG-CHO-003', 'RESIDENCIAL',   'Barrio Los Mangos, Casa #08',                 '2024-02-15', 'ACTIVO'),
  (3, 'PEG-CHO-004', 'TERCERA_EDAD',  'Barrio Guadalupe, Casa #22',                  '2024-03-10', 'ACTIVO'),
  (4, 'PEG-CHO-005', 'RESIDENCIAL',   'Colonia Las Colinas, Lote #05',               '2024-04-25', 'CORTADO'),
  (5, 'PEG-CHO-006', 'INSTITUCIONAL', 'Barrio El Hospital, Edificio Principal',      '2024-01-12', 'ACTIVO');

-- 5. TARIFAS (Historial 2025 INACTIVAS + Tarifas 2026 VIGENTES simultáneas)
-- 5.1 Tarifas Históricas 2025 (Cerradas al 31/12/2025)
INSERT INTO tarifa (categoria_tarifa, nombre_tarifa, cuota_fija, recargo_mora_porcentaje, limite_dias_corte, costo_reconexion, fecha_inicio_vigencia, fecha_fin_vigencia, estado_tarifa) VALUES
  ('RESIDENCIAL',   'Tarifa Residencial 2025',   150.00, 10.00, 65, 250.00, '2025-01-01', '2025-12-31', 'INACTIVA'),
  ('COMERCIAL',     'Tarifa Comercial 2025',     300.00, 15.00, 45, 400.00, '2025-01-01', '2025-12-31', 'INACTIVA'),
  ('TERCERA_EDAD',  'Tarifa Tercera Edad 2025',  112.50,  5.00, 90, 150.00, '2025-01-01', '2025-12-31', 'INACTIVA'),
  ('INSTITUCIONAL', 'Tarifa Institucional 2025', 450.00, 10.00, 60, 500.00, '2025-01-01', '2025-12-31', 'INACTIVA');

-- 5.2 Tarifas Vigentes 2026 (Activas al mismo tiempo por categoría)
INSERT INTO tarifa (categoria_tarifa, nombre_tarifa, cuota_fija, recargo_mora_porcentaje, limite_dias_corte, costo_reconexion, fecha_inicio_vigencia, fecha_fin_vigencia, estado_tarifa) VALUES
  ('RESIDENCIAL',   'Tarifa Residencial 2026',   180.00, 10.00, 65, 300.00, '2026-01-01', NULL, 'VIGENTE'),
  ('COMERCIAL',     'Tarifa Comercial 2026',     350.00, 15.00, 45, 500.00, '2026-01-01', NULL, 'VIGENTE'),
  ('TERCERA_EDAD',  'Tarifa Tercera Edad 2026',  135.00,  5.00, 90, 200.00, '2026-01-01', NULL, 'VIGENTE'),
  ('INSTITUCIONAL', 'Tarifa Institucional 2026', 500.00, 10.00, 60, 600.00, '2026-01-01', NULL, 'VIGENTE');

-- 6. ÓRDENES DE CORTE (Pasa el trigger trg_validar_orden_corte)
-- El pegue 5 es RESIDENCIAL (límite 65 días en 2026). Con 72 días de atraso, el trigger permite la orden.
INSERT INTO orden_corte (id_pegue, id_usuario_aprueba, id_usuario_ejecuta, numero_orden, tipo_orden, dias_atraso, saldo_mora_al_emitir, monto_reconexion, fecha_emision, fecha_notificacion, fecha_ejecucion, estado_orden, observacion) VALUES
  (5, 1, 3, 'ORD-2026-0001', 'CORTE', 72, 396.00, 300.00, '2026-10-15', '2026-10-16', '2026-10-18', 'EJECUTADA', 'Corte ejecutado por falta de pago acumulada');

-- 7. COBROS (Demostración de recibo histórico 2025 vs recibos vigentes 2026)
-- Recibo 1: Diciembre 2025 con tarifa histórica id_tarifa = 1 (L 150.00), ya pagado.
INSERT INTO cobro (id_pegue, id_tarifa, id_usuario_genera, id_orden_reconexion, numero_recibo, periodo_anio, periodo_mes, fecha_emision, fecha_vencimiento, monto_cuota_fija, monto_mora, monto_reconexion, total_cobro, saldo_pendiente, estado_cobro) VALUES
  (1, 1, 2, NULL, 'REC-202512-001', 2025, 12, '2025-12-01', '2025-12-20', 150.00, 0.00, 0.00, 150.00, 150.00, 'PENDIENTE');

-- Recibos Noviembre 2026 con tarifas vigentes 2026 según cada categoría:
-- id_tarifa 5 = RESIDENCIAL (L 180.00)
-- id_tarifa 6 = COMERCIAL (L 350.00)
-- id_tarifa 7 = TERCERA_EDAD (L 135.00)
-- id_tarifa 8 = INSTITUCIONAL (L 500.00)
INSERT INTO cobro (id_pegue, id_tarifa, id_usuario_genera, id_orden_reconexion, numero_recibo, periodo_anio, periodo_mes, fecha_emision, fecha_vencimiento, monto_cuota_fija, monto_mora, monto_reconexion, total_cobro, saldo_pendiente, estado_cobro) VALUES
  (1, 5, 2, NULL, 'REC-202611-001', 2026, 11, '2026-11-01', '2026-11-20', 180.00, 0.00, 0.00, 180.00, 180.00, 'PENDIENTE'),
  (2, 6, 2, NULL, 'REC-202611-002', 2026, 11, '2026-11-01', '2026-11-20', 350.00, 0.00, 0.00, 350.00, 350.00, 'PENDIENTE'),
  (4, 7, 2, NULL, 'REC-202611-003', 2026, 11, '2026-11-01', '2026-11-20', 135.00, 0.00, 0.00, 135.00, 135.00, 'PENDIENTE'),
  (6, 8, 2, NULL, 'REC-202611-004', 2026, 11, '2026-11-01', '2026-11-20', 500.00, 0.00, 0.00, 500.00, 500.00, 'PENDIENTE');

-- 8. PAGOS (Disparan automáticamente los triggers de actualización de saldo y bitácora)
-- Pago total del recibo histórico de diciembre 2025 (id_cobro = 1 -> pasa a PAGADO, saldo 0.00)
INSERT INTO pago (id_cobro, id_usuario_tesorero, numero_comprobante, monto_pagado, forma_pago, observacion) VALUES
  (1, 2, 'COMP-2025-8890', 150.00, 'EFECTIVO', 'Cancelación recibo diciembre 2025');

-- Abono parcial al recibo comercial de noviembre 2026 (id_cobro = 3 -> pasa a PARCIAL, saldo 150.00)
INSERT INTO pago (id_cobro, id_usuario_tesorero, numero_comprobante, monto_pagado, forma_pago, observacion) VALUES
  (3, 2, 'COMP-2026-1024', 200.00, 'TRANSFERENCIA', 'Abono inicial tarifa comercial');

-- 9. CATEGORÍAS DE EGRESO, EMPLEADOS Y EGRESOS
INSERT INTO categoria_egreso (nombre_categoria, descripcion) VALUES
  ('PLANILLA_FONTANERIA', 'Pago mensual de salarios a fontaneros y personal operativo'),
  ('INSUMOS_CLORACION',   'Compra de cloro granulado, pastillas y reactivos'),
  ('ENERGIA_BOMBEO',      'Pago de factura eléctrica del pozo y estación de bombeo'),
  ('REPARACION_RED',      'Tubería PVC, pegamento, llaves de paso y accesorios');

INSERT INTO empleado (identidad_dni, nombres, apellidos, cargo, telefono, pago_mensual, fecha_ingreso, estado_empleado) VALUES
  ('0601-1982-01145', 'Juan Ramón', 'Álvarez Cruz', 'Fontanero Mayor', '9765-4321', 12500.00, '2023-05-01', 'ACTIVO');

INSERT INTO egreso (id_categoria, id_usuario_registro, id_empleado, fecha_egreso, proveedor, descripcion, numero_comprobante, monto) VALUES
  (1, 2, 1,    '2026-11-30', NULL,                      'Pago salario mensual noviembre 2026 - Fontanero', 'EGR-2026-041', 12500.00),
  (2, 2, NULL, '2026-11-12', 'Químicos del Sur S.A.',   'Compra de 2 cubetas de cloro granulado al 70%',   'FAC-001-9921',  4800.00);
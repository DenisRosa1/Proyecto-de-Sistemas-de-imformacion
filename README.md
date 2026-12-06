# Sistema de Administración de una Junta de Agua — Choluteca

Aplicación web integral para la gestión administrativa, comercial y operativa de una Junta Administradora de Agua Potable en Choluteca, Honduras. El sistema automatiza el control de abonados, acometidas, tarifas diferenciadas con historial de vigencia, facturación mensual, recaudación, órdenes de corte/reconexión, egresos y reportes de auditoría.

---

## Características Principales

* **Gestión de Abonados y Acometidas:** Registro de abonados y administración de múltiples acometidas por usuario con estados operativos (*ACTIVA*, *SUSPENDIDA*, *CORTADA*).
* **Tarifas Diferenciadas e Históricas:** Configuración de tarifas por categoría (*RESIDENCIAL*, *COMERCIAL*, *TERCERA_EDAD*, *INSTITUCIONAL*) con control automático de tarifa activa única mediante disparadores (*triggers*).
* **Facturación y Cobros:** Generación de recibos mensuales, registro de pagos totales/parciales, emisión de comprobantes y actualización automática de saldos.
* **Control de Cortes y Reconexiones:** Gestión de órdenes de corte por mora y órdenes de reconexión tras regularización de pagos.
* **Gestión de Egresos:** Registro y categorización de gastos operativos y de mantenimiento de la junta.
* **Seguridad y Auditoría:** Autenticación y autorización basada en roles (*ADMINISTRADOR*, *TESORERO*, *FONTANERO*) con cifrado de contraseñas (BCrypt) y bitácora de auditoría en base de datos.
* **Reportes:** Consultas de morosidad, recaudación por período, estado de acometidas e historial de movimientos.

---

## Tecnologías Utilizadas

| Capa | Tecnología |
| :--- | :--- |
| **Backend** | Java 17+, Spring Boot, Spring Security (BCrypt), Spring Data JPA |
| **Frontend** | HTML5, CSS3, Bootstrap 5, Thymeleaf |
| **Base de Datos** | MySQL 8.0 (Motor InnoDB, Triggers, Vistas y Restricciones de Integridad) |
| **Gestión de Dependencias** | Apache Maven |
| **Modelado de Datos** | MySQL Workbench |

---

## Estructura del Repositorio

```text
junta-agua-choluteca/
├── src/
│   └── main/
│       ├── java/                  # Controladores, entidades JPA, repositorios, servicios y seguridad
│       └── resources/
│           ├── static/            # Hojas de estilo CSS, scripts JS e imágenes
│           ├── templates/         # Vistas HTML con motor Thymeleaf
│           └── application.properties
├── ddl.sql                        # Script DDL: creación de base de datos, tablas, índices y triggers
├── 02_dml_datos_prueba.sql        # Script DML: roles, abonados, acometidas, tarifas y datos iniciales
├── junta_agua_choluteca_modelo.mwb# Modelo entidad-relación en MySQL Workbench
├── pom.xml                        # Configuración y dependencias del proyecto Maven
└── README.md                      # Documentación del proyecto
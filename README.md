## Animal Shelter Database & Management System

Relational database implementation and Java desktop application for managing an animal shelter's operations (pet profiles, adoptions, vaccinations, staff shifts, and donations).

### Database Schema (`creacionTablas.sql`)
- **Core Entities:** `Mascotas`, `Adoptantes`, `Empleados`, `Voluntarios`, `Vacunas`, `Turnos`
- **Operations & Relations:** `SolicitarAdopcion`, `Vacunar`, `DonacionesEconomicas`, `DonacionesSuministros`, `Pedir`
- Includes test dataset (`datosPruebaTablas.sql`) and clean teardown script (`Borrado.sql`).

### Application Architecture (`Proyecto/`)
- Layered Java project structured into `baseDatos` (database connectivity & DAO), `aplicacion` (domain/business logic), and `gui` (desktop interface).

### Tech Stack
- **Database:** SQL (Relational schema, foreign keys, integrity constraints)
- **Backend / UI:** Java, JDBC

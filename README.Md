# LVL Back Spring API

## Requisitos

- Java 17 o superior
- Maven 3.6+
- PostgreSQL 16
- Git

## Instalación

### 1. Clonar el repositorio

```bash
git clone <url-del-repositorio>
cd lvl-back-spring
```

### 2. Configurar la base de datos PostgreSQL

#### Opción A: Usando Docker (Recomendado)

```bash
docker-compose up -d
```

#### Opción B: PostgreSQL local

Crea la base de datos manualmente:

```sql
CREATE DATABASE lvl_mobile_db;
CREATE USER lvl_user WITH PASSWORD 'lvl_password';
GRANT ALL PRIVILEGES ON DATABASE lvl_mobile_db TO lvl_user;
```

### 3. Configurar application.properties

El archivo `src/main/resources/application.properties` ya está configurado con:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/lvl_mobile_db
spring.datasource.username=lvl_user
spring.datasource.password=lvl_password

server.port=8080

jwt.secret=your-secret-key-min-256-bits-for-hs256-algorithm-security
jwt.expiration=86400000
```

### 4. Importar estructura y datos de prueba

Ejecuta los scripts SQL en PostgreSQL en el siguiente orden:


`resources/bd-fisica.sql`
`resources/sql-datos.sql`


**CREDENCIALES DE ACCESO**

- Email: `admin@lvl.com`
- Password: `password123`

### 5. Compilar el proyecto

```bash
./mvnw clean compile
```

### 6. Iniciar el servidor

#### Modo desarrollo

```bash
./mvnw spring-boot:run
```
### 7. Prueba endPoint

Importar el archivo de `resources` llamado `insomnia` para testear rápidamente.

Está categorizado por end Point por Vista.
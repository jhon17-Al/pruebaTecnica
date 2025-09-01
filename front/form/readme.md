# Formulario de Fidelidad (MySQL + Spring Boot + HTML/CSS/JS)

Formulario de registro para el programa de fidelidad del grupo (Americanino, American Eagle, Chevignon, Esprit, Naf Naf, Rifle).  
Stack: **MySQL** (catálogos y clientes) + **Spring Boot (API REST)** + **HTML/CSS/JS** (front).

## Requisitos
- Java 17
- Maven
- Spring Boot 3.x
- MySQL 8.x (Workbench opcional)
- Live Server / servidor estático simple para el front

## Base de datos
1. Crea la base `fidelidad` (o usa `prueba` si prefieres).
2. Ejecuta el script `seeds.sql` (ver carpeta `/sql` o copia del README).
3. Tablas esperadas:
   - `pais`, `departamento`, `ciudad`, `marca`, `tipo_id`, `cliente`

## Configuración (backend)
Archivo `src/main/resources/application.properties`:
```properties
spring.application.name=clientePruebaTecnica
spring.datasource.url=jdbc:mysql://localhost:1234/fidelidad?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# CORS si sirves el front con Live Server (puerto 5500)
# spring.web.cors.allowed-origins=http://127.0.0.1:5500,http://localhost:5500

# Galactic Tournament - Sistema de Gestion de Especies y Combates

## Descripcion del Sistema

Galactic Tournament es un backend RESTful desarrollado en **Java con Spring Boot** que permite gestionar especies y combates. 
El sistema incluye funcionalidades de registro de especies, sistema de combates con reglas específicas, 
ranking de victorias y modalidad de combates aleatorios.

### Caracteristicas Principales

- ✅ **Gestion de Especies**: Registrar, listar y consultar especies con nombre, nivel de poder y habilidad especial
- ✅ **Sistema de Combates**: Combates 1v1 con reglas definidas (gana el de mayor poder o desempate por orden alfabetico)
- ✅ **Ranking Dinamico**: Clasificacion de especies ordenada por cantidad de victorias
- ✅ **Torneos Aleatorios**: Generación de combates aleatorios entre especies
- ✅ **Base de Datos H2**: Base de datos en memoria con persistencia y consola web integrada
- ✅ **Documentación API**: Swagger/OpenAPI integrado para explorar los endpoints

## Tecnologias Utilizadas

| Tecnologia        | Version | Proposito                   |
|-------------------|---------|-----------------------------|
| Java              | 21      | Lenguaje principal          |
| Spring Boot       | 4.0.5   | Framework principal         |
| Spring Data JPA   | -       | ORM y persistencia          |
| H2 Database       | -       | Base de datos en memoria    |
| Lombok            | -       | Reducción de codigo         |
| ModelMapper       | 3.2.0   | Mapeo de objetos DTO-Entity |
| SpringDoc OpenAPI | 3.0.2   | Documentación de API        |

## Requisitos del Sistema

### Requisitos Minimos

- **JDK 21 o superior** (recomendado Java 21)
- **Gradle 8.x** (incluido Gradle Wrapper)
- **Puerto 8080 disponible** (configurable)
- **Navegador web** (para consola H2 y Swagger)
- **Curl o Postman** (para pruebas de API)

### Verificar requisitos

```bash
# Verificar version de Java
java -version

# Verificar Gradle (opcional, se puede usar el wrapper)
./gradlew --version

```

## Instalacion

### Clonar Repositorio

```bash
# Clonar repositorio
git clone https://github.com/AxlGermanDM/ms-galactic-tournament.git

# Dirigirse a la carpeta clonada
cd ms-galactic-tournament

```

## Ejecucion

### Usando Gradle Wrapper

```bash

# Linux/Mac
./gradlew bootRun

# Windows
gradlew.bat bootRun

```

### Compilar y ejecutar JAR

```bash

# Compilar
./gradlew clean build -x test

# Ejecutar JAR
java -jar build/libs/ms-galactic-tournament-0.0.1-SNAPSHOT.jar

```

### Desde IDE (IntelliJ IDEA, Eclipse, VS Code)

- Importar como proyecto Gradle
- Ejecutar la clase **GalacticTournamentApplication.java**

### Desde Docker

- Se tiene dos archivos .yml uno para pruebas locales (docker-compose.yml) y otro para pruebas sin codigo (docker-compose.prod.yml)

### Desde Docker localmente

- Construir la imagen 

```bash

# Compilar
docker build -t galactic-tournament-backend:1.0 .

```

- Ejecutar la imagen local

```bash

# Ejecutar 
docker run -d -p 8080:8080 --name galactic-tournament-backend galactic-tournament-backend:1.0

```

### Desde Dockerhub

- Para este caso solo se necesita ejecutar la imagen 
- Ejecutar 

```bash

# Ejecutar 
docker-compose -f docker-compose.prod.yml up -d

```

## Acceso a la Consola H2

- Iniciar la aplicacion
- Abrir navegador en: http://localhost:8080/h2-console
- Cambiar el valor de jdbc:h2:mem:store por jdbc:h2:mem:especiesdb
- Hacer clic en "Connect"

## Documentación API con Swagger

- Swagger UI: http://localhost:8080/swagger-ui/index.html#

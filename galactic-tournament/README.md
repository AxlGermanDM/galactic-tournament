# 🎮 Galactic Tournament - Frontend

## 📋 Descripcion del Sistema

Galactic Tournament Frontend es una aplicacion web desarrollada en **Angular** que proporciona una interfaz de usuario intuitiva y atractiva 
para gestionar el sistema de combates entre especies espaciales. 
Permite registrar especies, realizar combates 1 vs 1, generar torneos aleatorios y visualizar rankings en tiempo real.

### Caracteristicas Principales

- ✅ **Gestion de Especies**: Registro y listado de especies con nombre, nivel de poder y habilidades
- ✅ **Combates Manuales**: Selección de dos especies para combatir con reglas definidas
- ✅ **Combates Aleatorios**: Generación automatica de combates aleatorios
- ✅ **Ranking en Vivo**: Clasificacion actualizada de especies por victorias
- ✅ **Interfaz Responsive**: Diseño adaptable a dispositivos moviles y desktop
- ✅ **Feedback Visual**: Mensajes de exito/error y animaciones de carga

## 🚀 Tecnologias Utilizadas

| Tecnología | Versión | Propósito |
|------------|---------|------------|
| Angular | 21+     | Framework principal |
| TypeScript | 5.9+    | Lenguaje de programación |
| HTML5/CSS3 | -       | Estructura y estilos |
| RxJS | 7.8+    | Programación reactiva |

## 📦 Requisitos del Sistema

### Requisitos Minimos

- **Node.js** 22.16 o superior
- **npm** 10.9 o superior
- **Angular CLI** 21.2.7 o superior
- **Backend corriendo** en `http://localhost:8080`

### Verificar requisitos

```bash
# Verificar Node.js
node --version

# Verificar npm
npm --version

# Verificar Angular CLI
ng version
```

## Instalacion

### Clonar Repositorio

```bash
# Clonar repositorio
git clone https://github.com/AxlGermanDM/galactic-tournament.git

# Dirigirse a la carpeta clonada
cd galactic-tournament

# Instalar dependencias
npm install

```

### Ejecucion 

```bash
# Ejecutar el comando
ng serve

# Para cambiar el puerto 
ng serve --port 4200 -o

```

### Desde IDE (Webstorm, VS Code)

- Importar como proyecto
- Ejecutar en la terminal el comando 

```bash
# Ejecutar el comando
ng serve

# Para cambiar el puerto 
ng serve --port 4200 -o

```

### Desde Docker

- Se tiene dos archivos .yml uno para pruebas locales (docker-compose.yml) y otro para pruebas sin codigo (docker-compose.prod.yml)

### Desde Docker localmente

- Construir la imagen

```bash

# Compilar
 docker build --no-cache -t galactic-tournament-frontend:1.0 .  

```

- Ejecutar la imagen local

```bash

# Ejecutar 
docker run -d -p 80:80 --name galactic-tournament-frontend galactic-tournament-frontend:1.0

```

### Desde Dockerhub

- Para este caso solo se necesita ejecutar la imagen
- Ejecutar

```bash

# Ejecutar 
docker-compose -f docker-compose.prod.yml up -d

```

- La aplicación estará disponible en: http://localhost:4200 en caso ser local sin docker

- La aplicación estará disponible en: http://localhost:80 en caso de usar docker

## Uso de la Aplicacion

### Registrar una Especie
- Navega a la seccion "Registrar"

Completa los campos:

- Nombre: Ej. "Charizard"
- Nivel de Poder: Numero entre 1 y 100
- Habilidad Especial: Ej. "Llamarada"

Haz clic en "Registrar"

### Ver Lista de Especies

- Navega a "Especies" para ver todas las especies registradas

Puedes ver estadisticas como nivel de poder y victorias

### Realizar Combate Manual

Ve a "Combates 1vs1"

- Selecciona la primera especie
- Selecciona la segunda especie
- Haz clic en "Iniciar Combate"
- Visualiza el resultado y el ganador

### Simular torneo

Ve a "Simular Torneo"

- Cambia el valor si lo deseas del numero de combates
- Selecciona el check en caso de permitir repeticion de especies
- Haz clic en "Simular Torneo"

### Ver Ranking

Navega a "Ranking" para ver la clasificacion de especies



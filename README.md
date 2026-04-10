# Bookit

## Descripción
Aplicación web fullstack desarrollada con Angular, Spring Boot y PostgreSQL.  
El proyecto está dockerizado utilizando Docker Compose para facilitar el despliegue y ejecución.

## Imágenes en Docker Hub

Backend: nicocaro20/bookit-backend:latest
Frontend: nicocaro20/bookit-frontend:latest
Base de datos: postgres:15

## Instrucciones para ejecutar la aplicación

1. Clonar el repositorio o ubicarse en la carpeta del proyecto:

cd bookit

2. Ejecutar el siguiente comando:

docker compose up -d --build

3. Verificar que los contenedores esten corriendo:

docker ps

# URLS

URL del frontend: http://localhost
URL del backend: http://localhost:8080/api/test
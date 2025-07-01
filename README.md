# Intrucciones

Para instalar y ejecutar correctamente el backend del proyecto, es necesario cumplir con los siguientes requisitos y seguir los pasos indicados:

## Requisitos previos:

- PostgreSQL versión 16.4-2.
- pgAdmin 4 versión 8.11 o cualquier otro gestor de bases de datos compatible con PostgreSQL.
- Script de base de datos: El script de la base de datos llamado “Ucuddit” (Usuario simulado).
- IntelliJ IDEA: Versión 2024.4.2 (para editar y ejecutar el backend).
- Git, para clonar el repositorio que contiene el código fuente del proyecto.

## Pasos para la instalación:

Clonar el código fuente del proyecto utilizando Git con `git clone <URL-del-repositorio>`
  
### Configuración y ejecución del backend:

- En postgres tener la base de datos creada con el nombre "Ucuddit" y agregar manualmente en postgresql el usuario simulado con un script.
- Ejecuta el backend en el archivo llamado `“DemoApplication”` en `“\demo\demo\src\main\java\com\example\demo\”` y déjalo funcionando en segundo plano para que el [frontend](https://github.com/AgustinG130/FrontendWebDemoMVC) pueda utilizarlo o para pruebas http.

## Arquitectura:

### Backend:

- El backend de mi sistema utiliza una arquitectura basada en API REST desarrollada con Spring Boot, lo que garantiza eficiencia, flexibilidad y escalabilidad en la comunicación cliente-servidor.
- El diseño incluye componentes como Repository (acceso a la base de datos), Service (lógica de negocio), Controller (exposición de endpoints), Service Interfaces (definición de contratos de servicio), DTO (intercambio de datos) y Mapping (transformación entre entidades y DTOs). Esta estructura asegura separación de responsabilidades, mantenibilidad y consistencia.

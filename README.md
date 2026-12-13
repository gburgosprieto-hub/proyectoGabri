# API de Concesionarios y Coches

Autor: Gonzalo Burgos Prieto
2 DAW - Desarrollo Web en Entorno Servidor - Proyecto 1EVA


## Tema

El proyecto consiste en una API REST hecha con Spring Boot para gestionar concesionarios y coches
El recurso principal es el concesionario (Dealership) y el recurso secundario es el coche (Car). Cada coche pertenece a un concesionario mediante su "dealershipId"

Los datos se guardan en memoria, sin utilizar una base de datos.


## Como arrancarla

Es necesario tener Java 25 instalado
En Windows se arranca con ".\mvnw.cmd spring-boot:run"
En Linux o Mac se arranca con "./mvnw spring-boot:run"
La API se ejecuta en http://localhost:8080
Al arrancar la aplicacion se cargan automaticamente 5 concesionarios y 8 coches de ejemplo. Al reiniciar la aplicacion los datos vuelven a su estado inicial


## Endpoints

| Metodo | Ruta | Que hace | Respuestas |
|---|---|---|---|
| GET | /api/v1/dealerships | Listar todos los concesionarios | 200 |
| GET | /api/v1/dealerships/{id} | Buscar un concesionario por su id | 200, 404 |
| POST | /api/v1/dealerships | Crear un concesionario | 201, 409 |
| PUT | /api/v1/dealerships/{id} | Modificar un concesionario | 200, 404, 409 |
| DELETE | /api/v1/dealerships/{id} | Eliminar un concesionario | 204, 404, 409 |
| GET | /api/v1/dealerships/{id}/cars | Listar los coches de un concesionario | 200, 404 |
| GET | /api/v1/cars | Listar y filtrar coches | 200 |
| GET | /api/v1/cars/{id} | Buscar un coche por su id | 200, 404 |
| POST | /api/v1/cars | Crear un coche | 201, 400, 404 |
| DELETE | /api/v1/cars/{id} | Eliminar un coche | 204, 404 |
| PATCH | /api/v1/dealerships/{id} | Activar o desactivar un concesionario | 200, 400, 404 |
| PUT | /api/v1/cars/{id} | Modificar un coche | 200, 400, 404 |
| GET | /api/v1/dealerships/{id}/stats | Mostrar las estadisticas de un concesionario | 200, 404 |
| GET | /api/v1/cars?fuelType=PETROL | Filtrar coches por combustible | 200 |
| GET | /api/v1/cars?dealershipId=1 | Filtrar coches por concesionario | 200 |
| GET | /api/v1/cars?fuelType=PETROL&dealershipId=1 | Filtrar coches por combustible y concesionario | 200 |

Los filtros fuelType y dealershipId son opcionales y se pueden utilizar por separado o juntos.

Ejemplos de filtros:

- /api/v1/cars?fuelType=PETROL
- /api/v1/cars?dealershipId=1
- /api/v1/cars?fuelType=PETROL&dealershipId=1

Las peticiones POST devuelven el codigo 201 y la cabecera Location con la ruta del recurso creado.


## Reglas de negocio

- 200 cuando la respuesta es correcta
- 409 cuando intenta haber dos concesionarios con el mismo nombre
- 409 cuando se intenta eliminar un concesionario que todavia tenga coches
- 404 cuando se intenta consultar, modificar o eliminar un algo que no existe
- 404 cuando se intenta crear o modificar un coche si el concesionario al que pertenece no existe
- 400 cuando el precio de un coche es menor o igual que cero
- 400 si al intentar cambiar el estado de un concesionario mediante PATCH no se indica el campo active


## Ampliaciones hechas

He realizado las cuatro ampliaciones opcionales

- PATCH para activar o desactivar un concesionario sin modificar el resto de sus datos.
- PUT para modificar los datos de un coche.
- Dos filtros opcionales combinados, por tipo de combustible y por concesionario.
- Endpoint de estadisticas utilizando Streams para contar el total de coches de un concesionario y cuantos tiene de cada tipo de combustible.


## Bruno

En la carpeta bruno he metido las 36 peticiones usadas para comprobar el funcionamiento de la API (estan ordenadas por funcionamiento y resultado esperado), las peticiones incluyen los endpoints obligatorios, los casos de error y las cuatro ampliaciones


## Decisiones

He elegido este tema porque me gustan los coches y me parecia una buena forma de aplicar lo aprendido durante las clases.

He decidido hacer las 4 ampliaciones aunque sean mas de las necesarias porque tampoco me han parecido muy complicadas y asi si alguna no esta del todo correcta pueden puntuar las otras

Lo que mas me ha costado han sido 2 cosas, la primera tener que empezar desde un proyecto ya hecho porque me cuesta mas que si es uno creado directamente por mi, y la segunda ha sido mi gestion del tiempo, ya que se me echado el tiempo encima y como te he dicho te estoy haciendo esto a ultima hora

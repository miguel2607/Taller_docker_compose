# API de Jugadores de Fútbol - Ejercicio Docker

Aplicación Spring Boot para gestionar jugadores de fútbol con MongoDB.

## Estructura del Proyecto

```
ejercicio_pruebas_docker/
├── src/
│   ├── main/
│   │   ├── java/com/futbol/
│   │   │   ├── JugadoresApiApplication.java
│   │   │   ├── controller/
│   │   │   │   └── JugadorController.java
│   │   │   ├── model/
│   │   │   │   └── Jugador.java
│   │   │   ├── repository/
│   │   │   │   └── JugadorRepository.java
│   │   │   └── service/
│   │   │       └── JugadorService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       ├── java/com/futbol/controller/
│       │   └── JugadorControllerTest.java
│       └── resources/
│           └── application-test.properties
├── pom.xml
└── README.md
```

## Endpoints de la API

- `POST /api/jugadores` - Crear un nuevo jugador
- `GET /api/jugadores` - Listar todos los jugadores
- `GET /api/jugadores/{id}` - Obtener un jugador por ID
- `DELETE /api/jugadores/{id}` - Eliminar un jugador

## Ejemplo de Jugador

```json
{
  "nombre": "Lionel Messi",
  "posicion": "Delantero",
  "edad": 36,
  "equipo": "Inter Miami",
  "numero": 10,
  "nacionalidad": "Argentina"
}
```

## Instrucciones para Ejecutar

### 1. Construir y levantar los servicios

```bash
docker compose up -d --build
```

### 2. Verificar que los servicios están corriendo

```bash
docker compose ps
```

### 3. Probar la API

Crear un jugador:
```bash
curl -X POST http://localhost:8080/api/jugadores \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Lionel Messi","posicion":"Delantero","edad":36,"equipo":"Inter Miami","numero":10,"nacionalidad":"Argentina"}'
```

Listar jugadores:
```bash
curl http://localhost:8080/api/jugadores
```

### 4. Ejecutar pruebas dentro del contenedor

Usando run con el servicio de pruebas (contenedor temporal):
```bash
docker compose run --rm test
```

O construir y ejecutar directamente con Docker:
```bash
docker build -f Dockerfile.test -t jugadores-test .
docker run --rm --network ejercicio_pruebas_docker_jugadores-network -e MONGODB_URI=mongodb://admin:admin123@mongodb:27017/jugadores_futbol?authSource=admin jugadores-test
```

### 5. Ver logs

```bash
docker compose logs -f app
```

### 6. Detener los servicios

```bash
docker compose down
```

### 7. Detener y eliminar volúmenes

```bash
docker compose down -v
```

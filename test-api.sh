#!/bin/bash

# Script para probar la API de Jugadores

echo "=== Probando API de Jugadores de Fútbol ==="
echo ""

echo "1. Creando jugador: Lionel Messi"
curl -X POST http://localhost:8080/api/jugadores \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Lionel Messi","posicion":"Delantero","edad":36,"equipo":"Inter Miami","numero":10,"nacionalidad":"Argentina"}'
echo ""
echo ""

echo "2. Creando jugador: Cristiano Ronaldo"
curl -X POST http://localhost:8080/api/jugadores \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Cristiano Ronaldo","posicion":"Delantero","edad":38,"equipo":"Al Nassr","numero":7,"nacionalidad":"Portugal"}'
echo ""
echo ""

echo "3. Listando todos los jugadores"
curl http://localhost:8080/api/jugadores
echo ""
echo ""

echo "=== Pruebas completadas ==="

#!/bin/bash

echo "🚀 Starting desafio project..."

# nos localizamos en la carpeta del script
cd "$(dirname "$0")"

docker compose -f docker-compose.yml down -v
docker compose -f docker-compose.yml up --build -d

echo ""
echo "✅ Services running:"
echo "🌐 API: http://localhost:4080"
echo "📘 Swagger: http://localhost:4080/swagger-ui.html"
echo "🗄️ PostgreSQL: localhost:5433"
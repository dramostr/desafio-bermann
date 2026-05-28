#!/bin/bash

echo "🛑 Stopping desafio project..."

docker compose -f docker-compose.yml down

echo "✅ Services stopped."
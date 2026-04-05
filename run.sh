#!/bin/bash
set -e

cd "$(dirname "$0")"

echo "Building and starting StudyHub..."
docker compose up --build -d

echo ""
echo "Waiting for services to be ready..."
sleep 5

echo ""
echo "  StudyHub is running"
echo ""
echo "  Frontend:        http://localhost:3000"
echo "  Swagger UI:      http://localhost:8090/swagger-ui.html"
echo "  PostgreSQL:      localhost:5432 (postgres/postgres)"
echo ""
echo "  Default admin:   admin@admin.com / admin"
echo ""
echo "  Logs:                         docker compose logs -f"
echo "  Stop and remove images:       ./stop.sh"

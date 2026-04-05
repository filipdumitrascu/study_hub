#!/bin/bash
set -e

cd "$(dirname "$0")"

echo "Stopping StudyHub containers..."
docker compose down

echo ""
echo "Removing StudyHub images..."
docker rmi study_hub-backend:latest study_hub-frontend:latest postgres:16-alpine 2>/dev/null || true

echo ""
echo "Done. To also remove the database volume, run:"
echo "  docker compose down -v"


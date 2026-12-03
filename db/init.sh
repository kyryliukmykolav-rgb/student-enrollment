#!/bin/sh
set -e
cd "$(dirname "$0")/.."
docker compose up -d --wait db
docker compose exec -T db psql -U postgres -d enrollment -v ON_ERROR_STOP=1 < db/init.sql
echo "Базу даних створено і заповнено тестовими даними."

#!/bin/sh
set -e
for db in catalog inventory cart orders payments; do
  psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname postgres -c "CREATE DATABASE $db;"
done

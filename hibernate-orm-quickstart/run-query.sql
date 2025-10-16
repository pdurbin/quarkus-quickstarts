#!/bin/sh
docker exec -it $(docker ps --format "{{.Names}}" --filter ancestor=postgres:17) psql -U quarkus -c "$(cat query.sql)"

#!/bin/sh

# docker exec -it $(docker ps --format "{{.Names}}" --filter ancestor=postgres:17) psql -U quarkus -c 'table dataset'

#java -jar /tmp/schemaspy-app.jar -t pgsql -host localhost -db dvndb -u postgres -p secret -s public -dp /tmp/postgresql-42.7.5.jar -o /tmp/latest


#java -jar /tmp/schemaspy-app.jar -t pgsql -host $(docker ps --format "{{.Names}}" --filter ancestor=postgres:17) -db quarkus -u quarkus -s public -dp /tmp/postgresql-42.7.8.jar -o /tmp/latest


#:52539->5432/tcp
PORT=$(docker ps | grep postgres | cut -d: -f3 | cut -d'-' -f1)
java -jar /tmp/schemaspy-app.jar -t pgsql -host localhost -db quarkus -u quarkus -p quarkus -s public -dp /tmp/postgresql-42.7.8.jar -o /tmp/latest -debug -port $PORT

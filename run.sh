#!/bin/bash

echo "Iniciando Build Local..."

# Função para compilar um serviço
build_service() {
    service_name=$1
    echo "--------------------------------------------------"
    echo "Compilando $service_name..."
    cd $service_name
    rm -rf target
    # Pula testes para ser rápido e evitar erros de ambiente
    mvn clean package -DskipTests
    cd ..
    echo "$service_name compilado com sucesso!"
}

# Compila todos os serviços
build_service "user-service"
build_service "book-service"
build_service "order-service"
build_service "reporting-service"

echo "--------------------------------------------------"
echo "Subindo Containers com Docker Compose..."
docker compose down -v --remove-orphans
docker compose up --build
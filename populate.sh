#!/bin/bash

BASE_URL="http://localhost"

echo "Iniciando população do banco de dados..."
echo "--------------------------------------------------"

# --- 1. CRIANDO USUÁRIOS ---
echo "Criando Usuários..."

curl -s -X POST "$BASE_URL/users" \
     -H "Content-Type: application/json" \
     -d '{"name": "Alice Wonderland", "email": "alice@example.com", "password": "123"}'
echo -e "\nUser Alice criado."

curl -s -X POST "$BASE_URL/users" \
     -H "Content-Type: application/json" \
     -d '{"name": "Bob Builder", "email": "bob@example.com", "password": "123"}'
echo -e "\nUser Bob criado."

curl -s -X POST "$BASE_URL/users" \
     -H "Content-Type: application/json" \
     -d '{"name": "Charlie Brown", "email": "charlie@example.com", "password": "123"}'
echo -e "\nUser Charlie criado."

echo "--------------------------------------------------"
sleep 1

# --- 2. CRIANDO LIVROS (Antigos Produtos) ---
echo "Criando Livros..."

# Livro 1
curl -s -X POST "$BASE_URL/books" \
     -H "Content-Type: application/json" \
     -d '{"name": "Arquitetura Limpa", "description": "O guia do artesão para estrutura e design de software", "price": 95.00}'
echo -e "\nLivro Arquitetura Limpa criado."

# Livro 2
curl -s -X POST "$BASE_URL/books" \
     -H "Content-Type: application/json" \
     -d '{"name": "O Senhor dos Anéis", "description": "A Sociedade do Anel - Capa Dura", "price": 60.50}'
echo -e "\nLivro Senhor dos Anéis criado."

# Livro 3
curl -s -X POST "$BASE_URL/books" \
     -H "Content-Type: application/json" \
     -d '{"name": "Harry Potter", "description": "E a Pedra Filosofal - Edição Ilustrada", "price": 120.00}'
echo -e "\nLivro Harry Potter criado."

echo "--------------------------------------------------"
sleep 1

# --- 3. CRIANDO PEDIDOS ---
echo "Criando Pedidos..."

# Alice (ID 1) compra Arquitetura Limpa (ID 1)
curl -s -X POST "$BASE_URL/orders" \
     -H "Content-Type: application/json" \
     -d '{"userId": 1, "bookId": 1, "quantity": 1}'
echo -e "\nPedido 1 (Alice -> Arq. Limpa) criado."

# Bob (ID 2) compra Senhor dos Anéis (ID 2)
curl -s -X POST "$BASE_URL/orders" \
     -H "Content-Type: application/json" \
     -d '{"userId": 2, "bookId": 2, "quantity": 5}'
echo -e "\nPedido 2 (Bob -> Sr. dos Anéis) criado."

# Charlie (ID 3) compra Harry Potter (ID 3)
curl -s -X POST "$BASE_URL/orders" \
     -H "Content-Type: application/json" \
     -d '{"userId": 3, "bookId": 3, "quantity": 2}'
echo -e "\nPedido 3 (Charlie -> Harry Potter) criado."

echo -e "\n\nProcesso finalizado!"
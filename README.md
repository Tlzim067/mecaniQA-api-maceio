# MecaniQA API - Equipe Maceio (OAT 4)

API REST em Spring Boot migrada de JDBC puro para Spring Data JPA/Hibernate com MySQL.

## Pre-requisitos
- Java 21
- Um MySQL rodando em localhost:3306. A forma recomendada e subir o MySQL via Docker (veja abaixo), mas um MySQL instalado localmente tambem funciona.
- Usuario root. A senha e lida da variavel de ambiente DB_PASSWORD.
- O banco mecaniqa e criado automaticamente (createDatabaseIfNotExist=true).

## Recomendado: MySQL via Docker
docker run --name mecaniqa-mysql -e MYSQL_ROOT_PASSWORD=1234 -e MYSQL_DATABASE=mecaniqa -p 3306:3306 -d mysql:8.0

## Como rodar
1. Definir a senha do MySQL (a mesma usada no passo acima, se usou Docker):

   $env:DB_PASSWORD="1234"

2. Iniciar a aplicacao:

   .\gradlew.bat bootRun

3. As tabelas sao criadas automaticamente pelo Hibernate.

## Testes
.\gradlew.bat test (usa H2 em memoria, nao precisa de MySQL)

## Arquitetura
Controller -> Service (@Transactional, DTOs) -> Repository (JpaRepository)
Excecoes tratadas em GlobalExceptionHandler (@RestControllerAdvice).

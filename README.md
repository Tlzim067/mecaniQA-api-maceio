# MecaniQA API - Equipe Maceio (OAT 4)

API REST em Spring Boot migrada de JDBC puro para Spring Data JPA/Hibernate com MySQL.

## Como rodar
1. Subir o MySQL:
   docker run --name mecaniqa-mysql -e MYSQL_ROOT_PASSWORD=1234 -e MYSQL_DATABASE=mecaniqa -p 3306:3306 -d mysql:8.0
2. Definir a senha e iniciar:
   $env:DB_PASSWORD="1234"
   .\gradlew.bat bootRun
3. As tabelas sao criadas automaticamente pelo Hibernate.

## Testes
.\gradlew.bat test (usa H2 em memoria, nao precisa de MySQL)

## Arquitetura
Controller -> Service (@Transactional, DTOs) -> Repository (JpaRepository)
Excecoes tratadas em GlobalExceptionHandler (@RestControllerAdvice).

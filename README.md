# Test Task 01

## Описание
Простой REST API для финансового продукта.  
Есть пользователи, у каждого пользователя есть баланс. Баланс можно менять через транзакции.  
Реализованы методы для работы с пользователями и транзакциями.

## Технологии
- Java 17
- Spring Boot
- PostgreSQL
- Docker, Docker Compose

---

## Как запустить

### Вариант 1. Через Dockerfile
1. Клонировать проект:
   ```bash
   git clone <repo-url>
   cd test_task01


2. Собрать Docker образ:
    ```bash
    docker build -t test-task01 .

3. Запустить контейнер:
    ```bash
   docker run -p 8080:8080 test-task01

4. Приложение будет доступно по адресу:
    ```bash
    http://localhost:8080
   
5. sqL комманды в папке resources, а mock в data.sql

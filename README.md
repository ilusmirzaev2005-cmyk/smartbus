# Умный автобус — Проект по ИВТ

## Описание
Система управления умным автобусом с REST API, JWT-авторизацией и управлением режимами.

## Технологии
- Java 17
- Spring Boot 3
- PostgreSQL
- JWT + Cookies
- Swagger

## Запуск

1. Создайте БД `smartbus_db` в PostgreSQL
2. Запустите приложение: `mvn spring-boot:run`
3. Документация: http://localhost:8080/swagger-ui/index.html


## Учётные данные по умолчанию
- Логин: `admin`
- Пароль: `admin123`

## Эндпоинты
- `POST /api/auth/login` — вход
- `GET /api/cabin/status?busId=1` — статус салона
- `PUT /api/mode/settings` — настройка режима
# PassForge Vault

Веб-приложение для хранения и генерации паролей на Java + Spring Boot.

Проект позволяет хранить записи с логинами и паролями, распределять их по категориям и тегам, генерировать безопасные пароли по выбранным правилам и вести историю изменений.

## Актуальность

Пользователи часто используют слабые или повторяющиеся пароли для разных сервисов. Это повышает риск взлома аккаунтов. Приложение PassForge Vault помогает создавать сложные пароли и хранить данные в одном структурированном хранилище.

Проект подходит для учебной лабораторной работы, потому что содержит несколько связанных сущностей, CRUD API, генерацию данных, SQL-базу, веб-интерфейс и бизнес-логику проверки сложности пароля.

## Функциональность

- хранение записей с паролями;
- генерация случайного пароля;
- настройка длины и набора символов;
- оценка сложности пароля;
- категории для записей;
- теги для записей;
- история изменения паролей;
- журнал действий;
- веб-интерфейс;
- REST API;
- SQL-база данных через Spring Data JPA.

## Технологии

- Java 25;
- Spring Boot 4;
- Spring Web;
- Spring Data JPA;
- PostgreSQL;
- H2 для локального профиля;
- Maven;
- HTML, CSS, JavaScript;
- Spring Boot Actuator.

## Сущности

| Сущность | Назначение |
|---|---|
| `UserAccount` | Пользователь системы |
| `Vault` | Хранилище паролей пользователя |
| `PasswordEntry` | Запись с логином и паролем |
| `Category` | Категория записи |
| `Tag` | Тег записи |
| `PasswordHistory` | История изменения пароля |
| `PasswordGenerationPolicy` | Политика генерации пароля |
| `AuditLog` | Журнал действий |

## Связи Между Сущностями

```mermaid
erDiagram
    USER_ACCOUNT ||--o{ VAULT : owns
    USER_ACCOUNT ||--o{ AUDIT_LOG : creates
    VAULT ||--o{ PASSWORD_ENTRY : contains
    CATEGORY ||--o{ PASSWORD_ENTRY : groups
    PASSWORD_ENTRY ||--o{ PASSWORD_HISTORY : has
    PASSWORD_ENTRY }o--o{ TAG : marked_by

    USER_ACCOUNT {
        Long id
        String username
        String email
        String masterPasswordHash
        String role
        Instant createdAt
    }

    VAULT {
        Long id
        String name
        Instant createdAt
    }

    PASSWORD_ENTRY {
        Long id
        String title
        String websiteUrl
        String login
        String encryptedPassword
        PasswordStrength strength
        Instant createdAt
        Instant updatedAt
    }

    CATEGORY {
        Long id
        String name
        String color
    }

    TAG {
        Long id
        String name
    }

    PASSWORD_HISTORY {
        Long id
        String encryptedOldPassword
        Instant changedAt
    }

    PASSWORD_GENERATION_POLICY {
        Long id
        String name
        Integer lengthValue
        Boolean useUppercase
        Boolean useLowercase
        Boolean useDigits
        Boolean useSymbols
    }

    AUDIT_LOG {
        Long id
        String action
        Instant createdAt
    }
```

## REST API

| Метод | URL | Описание |
|---|---|---|
| `GET` | `/api/entries` | Получить все записи |
| `GET` | `/api/entries/{id}` | Получить запись по ID |
| `POST` | `/api/entries` | Создать запись |
| `PUT` | `/api/entries/{id}` | Обновить запись |
| `DELETE` | `/api/entries/{id}` | Удалить запись |
| `POST` | `/api/generator` | Сгенерировать пароль |
| `GET` | `/api/categories` | Получить категории |
| `POST` | `/api/categories` | Создать категорию |
| `GET` | `/api/tags` | Получить теги |
| `POST` | `/api/tags` | Создать тег |
| `GET` | `/api/vaults` | Получить хранилища |
| `POST` | `/api/vaults` | Создать хранилище |
| `GET` | `/api/policies` | Получить политики генерации |
| `POST` | `/api/policies` | Создать политику |
| `GET` | `/api/entries/{entryId}/history` | Получить историю изменения пароля |
| `GET` | `/api/audit` | Получить журнал действий |
| `GET` | `/actuator/health` | Проверить состояние приложения |

## Пример Генерации Пароля

```http
POST /api/generator
Content-Type: application/json

{
  "length": 18,
  "uppercase": true,
  "lowercase": true,
  "digits": true,
  "symbols": true
}
```

Пример ответа:

```json
{
  "password": "T8!qR2#vLm91@pAzK",
  "strength": "STRONG"
}
```

## Запуск

Открыть папку `password-vault-generator` в IntelliJ IDEA как Maven-проект.

Запустить класс:

```text
src/main/java/ru/student/passwordvault/PasswordVaultApplication.java
```

После запуска открыть сайт:

```text
http://localhost:8082
```

Проверка состояния:

```text
http://localhost:8082/actuator/health
```

## База Данных

По умолчанию используется PostgreSQL:

```text
database: password_vault
user: postgres
password: 123
port: 5432
```

Если PostgreSQL не нужен, можно включить профиль `local`:

```text
local
```

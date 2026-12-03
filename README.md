# Облік студентів (Spring Boot + PostgreSQL)

## Запуск
1. Запустити Docker Desktop.
2. У папці проєкту: `sh db/init.sh` — піднімає PostgreSQL 16 у Docker (база `enrollment`, користувач/пароль `postgres`)
   і виконує `db/init.sql`: створює таблиці та додає тестові дані. Повторний запуск скидає базу до початкового стану.
3. Відкрити папку в IntelliJ IDEA (Open → вибрати папку, Gradle імпортується сам) і запустити `EnrollmentApplication`,
   або в терміналі: `./gradlew bootRun`.
4. Відкрити http://localhost:8080

Зупинити базу: `docker compose down` (дані зберігаються у volume `pgdata`).

## Структура
- `model/` — сутності JPA: `Student`, `Subject`, `Teacher`.
- `repository/` — інтерфейси Spring Data JPA (`JpaRepository`).
- `controller/` — контролери Spring MVC для трьох сторінок.
- `templates/` — сторінки Thymeleaf (список + форма для кожної сутності).
- `db/init.sql` — створення таблиць і тестові дані (3 викладачі, 5 предметів, 4 студенти); `db/init.sh` — запускає його.

## Зв'язки в БД
- `teachers` 1 — N `subjects` (`subjects.teacher_id`): викладач читає кілька предметів.
- `students` N — M `subjects` через таблицю `enrollments (student_id, subject_id)`: хто на що зарахований.
- Таблиці створює `db/init.sql`; Hibernate лише перевіряє, що сутності їм відповідають (`spring.jpa.hibernate.ddl-auto=validate`).

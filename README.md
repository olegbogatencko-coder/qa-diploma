# Дипломный проект: Автоматизация тестирования сервиса покупки туров

![QA Diploma Tests](https://github.com/olegbogatencko-coder/qa-diploma/actions/workflows/qa.yml/badge.svg)

## Описание
Данный проект содержит автоматизированные тесты для веб-сервиса "Путешествие дня", который позволяет купить тур с помощью дебетовой карты или в кредит. Приложение взаимодействует с эмулятором банковских сервисов и сохраняет данные в СУБД MySQL.

## Стек технологий
* **Java 17**
* **Gradle**
* **Selenide** (UI-тесты)
* **JUnit 5**
* **JDBC** (для проверки БД)
* **Allure** (для отчетов)
* **Docker & Docker-compose** (для развертывания окружения)

## Настройка переменных окружения
Для гибкого подключения к СУБД креды вынесены в переменные окружения. По умолчанию используются значения для локального запуска, но вы можете переопределить их:
- `DB_URL` — JDBC URL базы данных (по умолчанию: `jdbc:mysql://localhost:3306/app`)
- `DB_USER` — имя пользователя (по умолчанию: `app`)
- `DB_PASS` — пароль (по умолчанию: `pass`)

**Пример переопределения в Windows (PowerShell):**
```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/my_db"
$env:DB_USER="root"
$env:DB_PASS="secret"
```

**Пример переопределения в Linux/macOS:**
```bash
export DB_URL="jdbc:mysql://localhost:3306/my_db"
export DB_USER="root"
export DB_PASS="secret"
```
В коде эти переменные считываются через `System.getenv()` в классе `DatabaseHelper.java`.

## Запуск проекта

### 1. Подготовка окружения
Убедитесь, что у вас установлены:
* Docker Desktop
* Java (JDK 17)

### 2. Запуск контейнеров
В корне проекта выполните:
```bash
docker compose up -d
```

### 3. Запуск тестов
После того как контейнеры поднялись, выполните:
```bash
./gradlew test
```

## Найденные баги
В процессе тестирования обнаружено **8 багов**. Все они задокументированы в разделе [Issues](https://github.com/olegbogatencko-coder/qa-diploma/issues).

### Критичные (отображение уведомлений)
- [#1](https://github.com/olegbogatencko-coder/qa-diploma/issues/1) — при отказе в оплате по карте отображается уведомление об успешной оплате
- [#2](https://github.com/olegbogatencko-coder/qa-diploma/issues/2) — при отказе в кредите отображается уведомление об успешном завершении операции
- [#3](https://github.com/olegbogatencko-coder/qa-diploma/issues/3) — при успешной оплате отображается ошибка «Банк отказал»

### Валидация (пустые поля)
- [#4](https://github.com/olegbogatencko-coder/qa-diploma/issues/4) — пустое поле "Номер карты" показывает «Неверный формат»
- [#5](https://github.com/olegbogatencko-coder/qa-diploma/issues/5) — пустое поле "Месяц" показывает «Неверный формат»
- [#6](https://github.com/olegbogatencko-coder/qa-diploma/issues/6) — пустое поле "Год" показывает «Неверный формат»

### Валидация (граничные значения)
- [#7](https://github.com/olegbogatencko-coder/qa-diploma/issues/7) — месяц 13 показывает «Неверно указан срок действия карты»
- [#8](https://github.com/olegbogatencko-coder/qa-diploma/issues/8) — поле "Владелец" принимает цифры без ошибки

## Allure Report
![Allure Report](docs/images/allure-report.png)

## Документация
- [Report.md](Report.md) — отчёт о проведённом тестировании
- [Summary.md](Summary.md) — отчёт об автоматизации
- [Plan.md](Plan.md) — план тестирования

## Примечание
Issue #3 (некорректное сообщение при успешной оплате) является нестабильным (flaky) — при последнем прогоне CI он не воспроизвёлся, поэтому позитивные тесты прошли. Остальные 7 Issues воспроизводятся стабильно. Общее число найденных багов — 8.

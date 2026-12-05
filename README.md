# Java Autotests Portfolio 🚀

[![Java CI with Gradle](https://github.com/vagap85/java-autotests-portfolio/actions/workflows/ci.yml/badge.svg)](https://github.com/vagap85/java-autotests-portfolio/actions/workflows/ci.yml)

Учебно-демонстрационный проект автотестов на Java. Покрывает **API** и **UI** тестирование, использует современный стек и показывает паттерны проектирования, принятые в промышленной разработке.

## 🛠 Стек технологий

| Категория | Технология |
|-----------|------------|
| Язык | Java 21 (LTS) |
| Сборка | Gradle (Kotlin DSL / Groovy) |
| Тест-фреймворк | JUnit 5 |
| API-тесты | RestAssured 5.4 |
| UI-тесты | Selenide 7.x (под капотом Selenium 4) |
| Проверки | AssertJ, Hamcrest |
| Отчётность | Allure Report |
| CI/CD | GitHub Actions |
| Модели | Lombok |
| JSON-парсинг | Jackson |

## 📂 Структура проекта
app/src/test/java/
├── api/
│ ├── models/ # POJO для JSON (Lombok)
│ │ ├── Booking.java
│ │ ├── BookingDates.java
│ │ └── BookingResponse.java
│ └── BookingTest.java # API-тесты
├── ui/
│ ├── pages/ # Page Object
│ │ ├── LoginPage.java
│ │ └── InventoryPage.java
│ └── LoginTest.java # UI-тесты


## ✅ Что покрыто тестами

### API (restful-booker.herokuapp.com)
- ✅ Создание бронирования (POST) с проверкой возвращённых данных
- ✅ Обновление без авторизации — ожидаем `403 Forbidden` (негативный кейс)
- ✅ Полный CRUD-цикл: получение токена → создание → чтение → удаление → проверка, что записи больше нет

### UI (saucedemo.com)
- ✅ Успешный логин стандартным пользователем
- ✅ Добавление товара в корзину с проверкой счётчика

## 🚀 Как запустить локально

### Требования
- JDK 21+
- Gradle (или используйте wrapper `./gradlew`)

### Запуск всех тестов
```bash
./gradlew test
Запуск только API-тестов
bash
./gradlew test --tests "api.*"
Запуск только UI-тестов
bash
./gradlew test --tests "ui.*"
Примечание: UI-тесты запускаются в headless-режиме автоматически при запуске на CI. Локально по умолчанию открывается браузер Chrome.

📊 Отчёты
Проект использует Allure для наглядной отчётности.

Сгенерировать и открыть отчёт локально
bash
./gradlew allureServe
Отчёт откроется в браузере. В нём отображаются:

Разбивка по Epic / Feature / Story

Время выполнения каждого шага

История запусков

Скачать отчёт из CI
После успешного прохождения пайплайна в GitHub Actions отчёт доступен в разделе Artifacts (файл allure-report).

⚙️ CI/CD
При каждом push в main и при создании Pull Request запускается GitHub Actions:

Установка JDK 21

Прогон всех тестов

Генерация Allure-отчёта

Загрузка отчёта как артефакта сборки

💡 Использованные практики
Page Object — разделение логики страниц и тестов

Lombok — меньше boilerplate в моделях

Fluent assertions (AssertJ) — читаемые проверки

RestAssured Specifications — переиспользуемые настройки запросов

Allure annotations — структурированная отчётность

Негативные сценарии — проверка обработки ошибок, а не только happy path

📌 Что можно улучшить (Roadmap)
□ Параметризация авторизационных тестов (@ParameterizedTest)
□ Вынос URL и кредов в config.properties через библиотеку Owner
□ Генерация тестовых данных (JavaFaker)
□ Скриншоты при падении UI-тестов в Allure
□ Запуск UI-тестов в параллели
👤 Автор
QA Евгений Агапов
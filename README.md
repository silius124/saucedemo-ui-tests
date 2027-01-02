# Тестовый фреймворк для UI сервиса [Sauce Demo](https://www.saucedemo.com)

## Стек
- JUnit 5+
- AssertJ
- Selenide
- Java
- Maven


## Как запустить
- Установленный Chrome 
- Java 21+
- Интернет
- Ввести команду `mvn clean test`

## Структура проекта
```
saucedemo-ui-tests/
|-- pom.xml
|-- README.md
|-- src/test/
    |-- java/io/github/silius124/swaglabs
    |   |-- pages/
    |   |    |-- InventoryPage.java
    |   |    |-- LoginPage.java
    |   |-- LoginTest.java
    |-- resources
```

## Что покрыто
- вход(позитивные и негативные сценарии)

# ShipIt

Учебный проект «Служба доставки» на Java. Выполнен по техническому заданию модуля 6
курса «Java Core»: полиморфизм, дженерики и unit-тесты.

Автор: Ckomopox80.

## Что реализовано

- абстрактный класс `Parcel` с общими полями и методами посылки;
- три типа посылок: `StandardParcel`, `FragileParcel`, `PerishableParcel`;
- интерфейс `Trackable` и отслеживание хрупких посылок;
- класс `ParcelBox<T extends Parcel>` с ограничением по суммарному весу;
- консольное приложение `DeliveryApp`;
- unit-тесты на JUnit 5 для стоимости доставки, срока хранения и коробки.

## Структура

```
src/ru/yandex/practicum/delivery/
├── Parcel.java
├── StandardParcel.java
├── FragileParcel.java
├── PerishableParcel.java
├── Trackable.java
├── ParcelBox.java
└── DeliveryApp.java

test/ru/yandex/practicum/delivery/
├── DeliveryCostTest.java
├── PerishableParcelTest.java
└── ParcelBoxTest.java

lib/
└── junit-platform-console-standalone-1.11.4.jar
```

## Запуск приложения

Из корня проекта:

```bash
javac -encoding UTF-8 -d out src/ru/yandex/practicum/delivery/*.java
java -cp out ru.yandex.practicum.delivery.DeliveryApp
```

В меню доступны добавление посылки, отправка, расчёт общей стоимости,
обновление статуса отслеживаемых посылок и просмотр содержимого коробок.
Максимальный вес каждой коробки — 10.

## Запуск тестов

```bash
javac -encoding UTF-8 -cp "lib/*" -d out src/ru/yandex/practicum/delivery/*.java test/ru/yandex/practicum/delivery/*.java
java -jar lib/junit-platform-console-standalone-1.11.4.jar --class-path out --scan-class-path
```

Проект также открывается в IntelliJ IDEA: папку `test` нужно отметить как Test Sources Root,
а `lib` — как библиотеку.
